package com.feitu.broadcast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.mapper.BroadcastRoomMapper;
import com.feitu.broadcast.mapper.BroadcastSerialMapper;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.IBroadcastSerialRequestLogService;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.broadcast.service.*;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import com.feitu.common.utils.lock.KeyLock;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.And;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.broadcast.enums.NobleEnum.HD;
import static com.feitu.common.constant.BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.*;
import static com.feitu.common.enums.ZegoErrorEnum.ZIM_660300002;

/**
 * 麦序
 *
 * @author LJ
 * @date 2023-10-19
 */

@Service
@Slf4j
public class BroadcastSerialServiceImpl implements IBroadcastSerialService {
    @Autowired
    private BroadcastSerialMapper broadcastSerialMapper;
    @Autowired
    private IBroadcastSerialRequestService iBroadcastSerialRequestService;
    @Autowired
    private IBroadcastRoomService iBroadcastRoomService;
    @Autowired
    private IBroadcastSerialRequestLogService broadcastSerialRequestLogService;
    @Autowired
    private FeituStreamServiceImpl feituStreamService;
    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private RoomRest roomRest;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private IBroadcastRoleArrangeService broadcastRoleArrangeService;
    @Autowired
    private BroadcastRoomMapper broadcastRoomMapper;


    private final KeyLock<String> keyLock = new KeyLock<String>();
    private static Long temp_us = null;

//    private final ReentrantLock lock = new ReentrantLock();
//    private final ReentrantLock lock1 = new ReentrantLock();

    @Override
    public List<BroadcastSerial> findByRoomId(Long roomId, Long debutLogId) {
        List<BroadcastSerial> byRoomId = broadcastSerialMapper.findByRoomId(roomId, debutLogId);
        //判断redis中有没有魅力值
        if (!redisUtils.hasKey(GIFT_REDIS_BILLBOARD + debutLogId.toString()))
            return byRoomId;
        byRoomId.stream().forEach(l -> {
            if (Objects.nonNull(l.getUserId())) {
                Object hget = redisUtils.hget(GIFT_REDIS_BILLBOARD + debutLogId, l.getUserId().toString());
                if (hget != null && hget instanceof BigDecimal) {
                    BigDecimal ancharGift = (BigDecimal) hget;
                    l.setCharmSum(ConversionTypeUtiles.conversion(ancharGift));
                } else {
                    BigDecimal ancharGift = new BigDecimal(0);
                    l.setCharmSum(ConversionTypeUtiles.conversion(ancharGift));
                }
            }

        });
        return byRoomId;
    }

    @Override
    public int addAll(Long roomId) {
        List<BroadcastSerial> bs = broadcastSerialMapper.selectList(
                new LambdaQueryWrapper<BroadcastSerial>()
                        .eq(BroadcastSerial::getRoomId, roomId)
        );
        if (bs == null || bs.size() == ZERO) broadcastSerialMapper.addAll(roomId);
        return 1;
    }

    @Override
    @Transactional
    public Map<String, String> updateStatus(BroadcastSerial broadcastSerial) {
        HashMap<String, String> map = new HashMap<>();
        Long roomId = broadcastSerial.getRoomId();
        Long userId = broadcastSerial.getUserId();
        String key = String.format("0_%s", roomId);
        keyLock.lock(key);
//        lock.lock();
        long begin = System.currentTimeMillis();
        try {
            BroadcastSerial br = broadcastSerialMapper.checkMaishang(userId); // 用户是否在麦上
            try {
                QueryWrapper<BroadcastSerial> wrapper = new QueryWrapper<>();
                wrapper.eq("room_id", roomId);
                QueryWrapper<BroadcastRoom> roomWrapper = new QueryWrapper<>();
                roomWrapper.eq("room_id", roomId);
                List<BroadcastSerial> broadcastSerials = broadcastSerialMapper.selectList(wrapper); // 查房间麦序列表
                BroadcastRoom broadcastRoom = broadcastRoomMapper.selectOne(roomWrapper); // 查房间的厅主
                //判断是否有在麦上  其他房间
                if (br != null && TWO_STRING.equals(broadcastSerial.getSerialStatus()) && !br.getRoomId().equals(roomId)) {
                    // 判断其他房间麦序表中有没有人
//                     String result = roomRest.describeSimpleStreamList(br.getRoomId());
                    List<Long> userIds = feituStreamService.roomUserStream(br.getRoomId());
                    if (userIds.contains(userId)) {
//                        throw new BaseException(String.format(SERIAL_MESS_2,br.getRoomId()));
                        //删除流
                        roomRest.deleteStream(br.getRoomId(), userId);
                        BroadcastSerial bs = new BroadcastSerial();
                        bs.setRoomId(br.getRoomId());
                        bs.setUserId(userId);
                        bs.setDebutLogId(br.getDebutLogId());
                        bs.setSerialStatus(ZERO_STRING);
                        bs.setSerialId(br.getSerialId());
                        bs.setMikeStatus(ZERO_STRING);
                        //刷新麦序表
                        this.aside(bs);
                    }
                }
                //判断锁麦操作还是上麦操作
                if (TWO_STRING.equals(broadcastSerial.getSerialStatus())) {
                    // 判断权限
                    List<BroadcastRoleArrange> zcr = broadcastRoleArrangeService.findByRoleId("zcr", roomId);
                    List<BroadcastRoleArrange> zcrs = zcr.stream().filter(z -> z.getUserId().equals(userId)).collect(Collectors.toList());
                    if (zcrs.size() < 1 && broadcastSerial.getSerialValue().equals(ONE_STRING)){
                        if(!broadcastSerial.getUserId().equals(broadcastRoom.getCreateBy())){
                            throw new TransactionalExcepion(SERIAL_MESS_8);
                        }
                    }
                    broadcastSerial.setMikeStatus(ONE_STRING);
                    BroadcastSerial one = broadcastSerialMapper.findOne(broadcastSerial);
                    if (one == null) throw new TransactionalExcepion(SERIAL_MESS_6);
                    log.info("上麦防重 临时用户变量：{}", temp_us);
                    if (temp_us != null && temp_us.equals(userId)) {
                        throw new TransactionalExcepion(SERIAL_MESS_6);
                    }
                    BroadcastSerial two =broadcastSerialMapper.findSerialStatus(broadcastSerial.getRoomId(),broadcastSerial.getSerialValue());
                    if(Objects.nonNull(two) && two.getSerialStatus().equals(ONE_STRING)){
                        throw new TransactionalExcepion(SERIAL_MESS_10);
                    }

                    if (broadcastSerials.get(Integer.parseInt(broadcastSerial.getSerialValue()) - 1).getUserId() != null){
                        throw new TransactionalExcepion(SERIAL_MESS_9);
                    }


                    temp_us = userId;
                    broadcastSerial.setSerialId(one.getSerialId());
                    //将用户加入麦序表
                    List<Long> collect = broadcastSerials.stream().map(b -> b.getUserId()).collect(Collectors.toList());
//                    if(br!=null) map.put("serialValue",br.getSerialValue());
                    broadcastSerial.setSerialId(one.getSerialId());
                    String mikeStatus = null;
                    if (br != null){
                        map.put("serialValue", br.getSerialValue());
                        mikeStatus = br.getMikeStatus();
                        if(br.getRoomId().intValue() !=roomId.intValue()){
                            throw new TransactionalExcepion("您已在:"+br.getRoomId().toString()+"房内上麦，请下麦后再试！");
                        }
                    }
                    System.out.println(collect.contains(userId));
                    System.out.println(Objects.isNull(br));
                    if (Objects.isNull(br))
                        //创建房间用户流
                        roomRest.roomAddStream(roomId, userId);
                    Integer i = null;
                    if(broadcastSerials.get(Integer.parseInt(broadcastSerial.getSerialValue()) -1).getUserId()!=null)
                        throw new TransactionalExcepion("麦位已有人");
                    if (collect.contains(userId)) {
                        broadcastSerial.setSerialStatus(ZERO_STRING);
                        broadcastSerial.setMikeStatus(ZERO_STRING);
                        broadcastSerial.setRoomId(roomId);
                        broadcastSerial.setUserId(userId);
                        i = broadcastSerialMapper.updateSerial(broadcastSerial); //用户在麦上，先干掉
                    }
                    for (BroadcastSerial serial : broadcastSerials) {
                        if (broadcastSerial.getSerialValue().equals(serial.getSerialValue()) && serial.getUserId() == null) {
                            broadcastSerial.setSerialId(serial.getSerialId());
                            broadcastSerial.setMikeStatus(ZERO_STRING);
                            if(StringUtils.isNotEmpty(mikeStatus)){
                                broadcastSerial.setMikeStatus(mikeStatus);
                            }
                            broadcastSerial.setSerialStatus(TWO_STRING);
                            i = broadcastSerialMapper.updateByRoomIdAndUserId(broadcastSerial);
                            map.put("serialValueNew",serial.getSerialValue());
//                            map.put("serialValueNew", serial.getSerialValue());
                            break;
                        }
                    }
                    if (i == ZERO) throw new TransactionalExcepion(SERIAL_MESS_6);
                } else {
                    int i = broadcastSerialMapper.lockAndUnlockBySerialId(broadcastSerial);
                }
            } catch (TransactionalExcepion transactionalExcepion) {
                transactionalExcepion.printStackTrace();
                throw new BaseException(transactionalExcepion.getMessage());
            }
            return map;
        } finally {
//            lock.unlock();
            temp_us = null;
//            temp_us = null;
            keyLock.unlock(key);
            log.info("上麦耗时：{}--房间号：{}", System.currentTimeMillis() - begin, key);
        }
    }
//    @Override
//    @Transactional
//    public String updateStatus(BroadcastSerial broadcastSerial) {
//        Long roomId = broadcastSerial.getRoomId();
//        Long userId = broadcastSerial.getUserId();
//        String key = String.format("0_%s", roomId);
//        keyLock.lock(key);
////        lock.lock();
//        long begin = System.currentTimeMillis();
//        try {
//            BroadcastSerial br = broadcastSerialMapper.checkMaishang(userId);
//            BroadcastSerial result = null;
//            String serialValue = STRING_200;
//            try {
//                //判断是否有在麦上
//                if (br != null && TWO_STRING.equals(broadcastSerial.getSerialStatus()) && br.getRoomId() != roomId) {
//                    //判断其他房间麦序表中有没有人
////                     String result = roomRest.describeSimpleStreamList(br.getRoomId());
//                    List<Long> userIds = feituStreamService.roomUserStream(br.getRoomId());
//                    if (userIds.contains(userId)) {
////                        throw new BaseException(String.format(SERIAL_MESS_2,br.getRoomId()));
//                        //删除流
//                        roomRest.deleteStream(br.getRoomId(), userId);
//                        BroadcastSerial bs = new BroadcastSerial();
//                        bs.setRoomId(br.getRoomId());
//                        bs.setUserId(userId);
//                        bs.setDebutLogId(br.getDebutLogId());
//                        bs.setSerialStatus(ZERO_STRING);
//                        bs.setSerialId(br.getSerialId());
//                        bs.setMikeStatus(ZERO_STRING);
//                        //刷新麦序表
//                        this.aside(bs);
//                    }
//                }
//                //判断锁麦操作还是上麦操作
//                if (TWO_STRING.equals(broadcastSerial.getSerialStatus())) {
//                    broadcastSerial.setMikeStatus(ONE_STRING);
//                    BroadcastSerial one = broadcastSerialMapper.findOne(broadcastSerial);
//                    if (one == null) throw new TransactionalExcepion(SERIAL_MESS_6);
//                    log.info("上麦防重 临时用户变量：{}", temp_us);
//                    if (temp_us != null && temp_us.equals(userId)) {
//                        throw new TransactionalExcepion(SERIAL_MESS_6);
//                    }
//                    temp_us = userId;
//                    broadcastSerial.setSerialId(one.getSerialId());
//                    //将用户加入麦序表
//                    Integer i = broadcastSerialMapper.updateByRoomIdAndUserId(broadcastSerial);
//                    if (i == ZERO) throw new TransactionalExcepion(SERIAL_MESS_6);
//                    //返回麦序
//                    result = broadcastSerialMapper.selectOne(
//                            new LambdaQueryWrapper<BroadcastSerial>()
//                                    .eq(BroadcastSerial::getRoomId, roomId)
//                                    .eq(BroadcastSerial::getUserId, userId)
//                    );
//                    if (result == null) throw new TransactionalExcepion(SERIAL_MESS_5);
//                    // String result = roomRest.describeSimpleStreamList(roomId);
//                    List<Long> userIds = feituStreamService.roomUserStream(roomId);
//
//                    //即构中无流
//                    if (userIds.contains(userId))
//                        //创建房间用户流
//                        roomRest.roomAddStream(roomId, userId);
//
//                    //移除申请表中的数据加入日志表
//                    Long aLong = redisUtils.hdel(String.format(SERIAL_REQUEST, roomId), userId.toString());
//                    BroadcastSerialRequest broadcastSerialRequest = MyBeanUtils.entityListToVO(broadcastSerial, BroadcastSerialRequest.class);
//                    //插入同意时间
//                    broadcastSerialRequest.setConcurTime(LocalDateTime.now());
//                    //插入麦序id
//                    broadcastSerialRequest.setSerialId(broadcastSerial.getSerialId());
//                    // Long aLong = iBroadcastSerialRequestService.removeByUserId(broadcastSerialRequest);
//                    if (aLong == 0)
//                        throw new TransactionalExcepion(String.format(SERIAL_MESS_0, broadcastSerial.getUserName()));
//                    serialValue = result.getSerialValue();
//                } else {
//                    int i = broadcastSerialMapper.lockAndUnlockBySerialId(broadcastSerial);
//                }
//            } catch (TransactionalExcepion transactionalExcepion) {
//                transactionalExcepion.printStackTrace();
//            }
//            return serialValue;
//        } finally {
////            lock.unlock();
//            temp_us = null;
//            keyLock.unlock(key);
//            log.info("上麦耗时：{}--房间号：{}", System.currentTimeMillis() - begin, key);
//        }
//    }


    /**
     * 根据用户Id和房间id初始化麦序状态
     * broadcastSerialRequest
     *
     * @return
     */
    public int updateByUserIdAndRoomId(BroadcastSerialRequest broadcastSerialRequest) {
        return broadcastSerialMapper.updateByUserIdAndRoomId(broadcastSerialRequest);
    }

    /**
     * 根据用户Id查看用户是否有麦序
     * broadcastSerialRequest
     *
     * @return
     */
    public BroadcastSerial checkSerialIdByUserId(Long userId) {
        return broadcastSerialMapper.selectOne(
                new LambdaQueryWrapper<BroadcastSerial>()
                        .eq(BroadcastSerial::getUserId, userId)
        );
    }

    @Override
    @Transactional
    public int downMike(BroadcastSerial broadcastSerial) {
//        lock1.lock();
        Long roomId = broadcastSerial.getRoomId();
        Long userId = broadcastSerial.getUserId();
        String key = String.format("1_%s", roomId);
        long begin = System.currentTimeMillis();
        keyLock.lock(key);
        try {
            broadcastSerial.setMikeStatus(ZERO_STRING);
            this.aside(broadcastSerial);
            //判断是否有流
            List<Long> userIds = feituStreamService.roomUserStream(roomId);
            if (userIds.contains(userId)) {
                //删除流
                log.info("下麦删除流roomid：{}-userid：{}-czr:{}", roomId, userId, SecurityUtils.getUserId());
                roomRest.deleteStream(roomId, userId);
            }
            return 1;
        } finally {
//            lock1.unlock();
            keyLock.unlock(key);
            log.info("下麦耗时：{}-房间号：{}", System.currentTimeMillis() - begin, key);
        }
    }

    /**
     * 踢人
     */
    @Transactional
    public String kickoutUser(BroadcastSerial broadcastSerial) {
        //判断用户是否有防踢功能
        SysUserInformation byId = sysUserInformationService.getById(broadcastSerial.getUserId());
        if (HD.getCode().equals(byId.getNobleId()))
            throw new BaseException(MUTED_MESS_1);
        broadcastSerial.setSerialStatus(ZERO_STRING);
        //获取麦序id
        BroadcastSerial br = broadcastSerialMapper.selectOne(
                new LambdaQueryWrapper<BroadcastSerial>()
                        .eq(BroadcastSerial::getUserId, broadcastSerial.getUserId())
                        .eq(BroadcastSerial::getRoomId, broadcastSerial.getRoomId())
        );
        roomRest.deleteStream(broadcastSerial.getRoomId(), broadcastSerial.getUserId());
        String code = roomRest.Kick(broadcastSerial.getRoomId(), broadcastSerial.getUserId());
        if (ZERO_STRING.equals(code) || ZIM_660300002.getCode().equals(code)) {
            if (br == null) return ZERO_STRING;
            broadcastSerial.setSerialId(br.getSerialId());
            broadcastSerial.setMikeStatus(ZERO_STRING);
            this.aside(broadcastSerial);
        } else {
            throw new BaseException(SERIAL_MESS_3);
        }
        return Objects.isNull(br.getSerialValue()) ? ZERO_STRING : br.getSerialValue();
    }

    public int aside(BroadcastSerial broadcastSerial) {
        // TODO向日志表写入下麦时间逻辑
        if (ZERO_STRING.equals(broadcastSerial.getSerialStatus())) {
            log.info("清空魅力值开播ID:{}---用户ID：{}", broadcastSerial.getDebutLogId(), broadcastSerial.getUserId());
            //清空魅力值
//            redisUtils.hdel(GIFT_REDIS_BILLBOARD + broadcastSerial.getDebutLogId().toString(), broadcastSerial.getUserId().toString());
            broadcastSerialRequestLogService.downMike(broadcastSerial);
        }
        broadcastSerial.setUserId(null);
        return broadcastSerialMapper.updateBySerialId(broadcastSerial);
    }

    //根据麦序id 修改麦克风状态
    public int updateMikeStatus(BroadcastSerial broadcastSerial) {
//        roomRest
        return broadcastSerialMapper.updateMikeStatus(broadcastSerial);
    }

}
