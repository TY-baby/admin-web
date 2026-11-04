package com.feitu.broadcast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.broadcast.domain.*;
import com.feitu.broadcast.domain.count.PeopleInRoom;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.enums.CRUDEnum;
import com.feitu.broadcast.enums.ErrorEnum;
import com.feitu.broadcast.enums.RoleEnum;
import com.feitu.broadcast.enums.SpecialEnum;
import com.feitu.broadcast.mapper.BroadcastCardUsingLogMapper;
import com.feitu.broadcast.mapper.BroadcastRoomMapper;
import com.feitu.broadcast.mapper.BroadcastSerialMapper;
import com.feitu.broadcast.mapper.BroadcastSerialRequestMapper;
import com.feitu.broadcast.producer.EsMQSend;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.*;
import com.feitu.broadcast.utils.DateTimeUtiles;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.constant.NumberConstant;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.RoomNumberUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import com.feitu.common.utils.cache.CacheUtils;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysUserService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.elasticsearch.common.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.broadcast.constant.CacheConstant.ROOM_LINK;
import static com.feitu.broadcast.constant.CacheConstant.ROOM_LIST;
import static com.feitu.broadcast.constant.DefaultImgeConstant.HEAD_IMG;
import static com.feitu.common.constant.BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD;
import static com.feitu.common.constant.ESconstant.BROADCAST_ROOM;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.*;
import static com.feitu.common.constant.UrlConstants.SERVER_AGREEMENT;
import static com.feitu.common.constant.UrlConstants.SERVER_URL;

/**
 * 房间（直播间）Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
@Slf4j
public class BroadcastRoomServiceImpl extends ServiceImpl<BroadcastRoomMapper, BroadcastRoom> implements IBroadcastRoomService {
    @Autowired
    private BroadcastRoomMapper broadcastRoomMapper;
    @Autowired
    private BroadcastSerialMapper broadcastSerialMapper;
    @Autowired
    private IBroadcastSerialService iBroadcastSerialService;
    @Autowired
    private IBroadcastDebutLogService iBroadcastDebutLogService;
    @Autowired
    private IBroadcastMemberService iBroadcastMemberService;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private IBroadcastSerialRequestService iBroadcastSerialRequestService;
    @Autowired
    private BroadcastSerialRequestMapper broadcastSerialRequestMapper;
    @Autowired
    private CacheUtils cacheUtils;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;
    @Autowired
    private RoomNumberUtils roomNumberUtils;
    @Autowired
    private FeituSysUserAppService feituSysUserAppService;
    @Autowired
    private BroadcastCardUsingLogMapper broadcastCardUsingLogMapper;

    /**
     * 查询房间（直播间）
     *
     * @param roomId 房间（直播间）主键
     * @return 房间（直播间）
     */
    @Override
    public BroadcastRoom selectBroadcastRoomByRoomId(Long roomId) {

        return broadcastRoomMapper.selectById(roomId);
    }

    /**
     * 获取在线的直播间
     */
    @Override
    public List<BroadcastRoom> getActiveRoom(Long guild) {
//        return broadcastRoomMapper.getActiveRoom(guild);
        return null;
    }

    /**
     * 房间详情（直播间）
     *
     * @param roomId 房间（直播间）主键
     * @return 房间（直播间）
     */
    public BroadcastRoomVo findRoomInfo(Long roomId, Long guildId) {
        BroadcastRoomDto broadcastRoomDto = new BroadcastRoomDto(roomId, guildId);
        BroadcastRoomVo roomInfo = broadcastRoomMapper.findRoomInfo(broadcastRoomDto);
        if (roomInfo == null) {
            cacheUtils.clears(ROOM_LINK);
            //房间不存在
            throw new BaseException(SPECIAL_MESS_4);
        }
        //添加累计人数统计
        roomNumberUtils.add(roomId, SecurityUtils.getUserId());
        return pubPro(roomInfo);
    }

    /**
     * 查看是否有房间（现在版）
     */
    public BroadcastRoomVo checkRoomNow() {
        BroadcastRoomVo broadcastRoomVo = null;
        //查看用户房间上场直播是否正常结束
        broadcastRoomVo = iBroadcastDebutLogService.findByUserId(SecurityUtils.getUserId());
        Long debutLogId = ZERO_LONG;
        if (broadcastRoomVo != null) {
            debutLogId = broadcastRoomVo.getDebutLogId();
            //初始访客累计数 收礼统计   存在不初始化，不存在则初始化
//            if (!redisUtils.hasKey(String.format(ROOM_COUNT, debutLogId))) redisUtils.hset(String.format(ROOM_COUNT, debutLogId), VISITOR_NUMBER, ZERO_DECIMAL,ROOM_COUNT_TIME);
            if (!redisUtils.hasKey(String.format(ROOM_COUNT, debutLogId)))
                redisUtils.hset(String.format(ROOM_COUNT, debutLogId), GIFT_NUMBER, ZERO_DECIMAL, ROOM_COUNT_TIME);
            return broadcastRoomVo;
        }
        //查看用户上次使用的厅播还是个播
        broadcastRoomVo = iBroadcastDebutLogService.findNowInfo(SecurityUtils.getUserId());
        return broadcastRoomVo;
    }

    /**
     * 查看是否有房间（旧版）
     */
    public BroadcastRoomVo checkRoom() {
        //

        //查看是否有直播厅
        BroadcastMember byId = iBroadcastMemberService.judgeByUserId(SecurityUtils.getUserId());
        if (byId != null && byId.getRoomId() != null) {
            Long roomId = byId.getRoomId();
            BroadcastRoomVo broadcastRoomVo = checkEnd(roomId);
            if (broadcastRoomVo != null) return broadcastRoomVo;
        }

        //查看是否有个播厅
        BroadcastRoom broadcastRoom = broadcastRoomMapper.selectOne(
                new LambdaQueryWrapper<BroadcastRoom>()
                        .eq(BroadcastRoom::getCreateBy, SecurityUtils.getUserId())
                        .eq(BroadcastRoom::getRoomType, ZERO_STRING)
        );
        if (broadcastRoom != null) {
            Long roomId = broadcastRoom.getRoomId();
            BroadcastRoomVo broadcastRoomVo = checkEnd(roomId);
            if (broadcastRoomVo != null) return broadcastRoomVo;
        }
        return null;
    }

    public BroadcastRoomVo checkEnd(Long roomId) {
        BroadcastRoomVo broadcastRoomVo = null;


        BroadcastRoom rm = broadcastRoomMapper.selectById(roomId);
        //根据房间号获取房间信息
        if (rm != null)
            broadcastRoomVo = MyBeanUtils.entityListToVO(broadcastRoomMapper.selectById(roomId), BroadcastRoomVo.class);
        else return broadcastRoomVo;
        //查看房间是否正常结束
        BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(roomId);
        Long debutLogId = ZERO_LONG;
        if (byRoomId != null) {
            debutLogId = byRoomId.getDebutLogId();
            //初始访客累计数 收礼统计   存在不初始化，不存在则初始化
//            if (!redisUtils.hasKey(String.format(ROOM_COUNT, debutLogId))) redisUtils.hset(String.format(ROOM_COUNT, debutLogId), VISITOR_NUMBER, ZERO_DECIMAL);
            if (!redisUtils.hasKey(String.format(ROOM_COUNT, debutLogId)))
                redisUtils.hset(String.format(ROOM_COUNT, debutLogId), GIFT_NUMBER, ZERO_DECIMAL, ROOM_COUNT_TIME);
        }
        broadcastRoomVo.setDebutLogId(debutLogId);
        return broadcastRoomVo;
    }

    /**
     * 根据房间类型获取房间详情
     */
    public BroadcastRoomVo findByRoomType(String roomType) {
        BroadcastRoom broadcastRoom = null;
        //查看个播
        if (ZERO_STRING.equals(roomType))
            broadcastRoom = broadcastRoomMapper.selectOne(new LambdaQueryWrapper<BroadcastRoom>()
                    .eq(BroadcastRoom::getRoomType, roomType)
                    .eq(BroadcastRoom::getCreateBy, SecurityUtils.getUserId()));
        //查看直播间
        if (ZERO_STRING.equals(roomType)) {
            BroadcastMember byId = iBroadcastMemberService.judgeByUserId(SecurityUtils.getUserId());
            if (byId == null) return null;
            broadcastRoom = broadcastRoomMapper.selectById(byId.getRoomId());
        }
        return MyBeanUtils.entityListToVO(broadcastRoom, BroadcastRoomVo.class);
    }

    @Override
    public BroadcastRoom saveRoomOne(Long roomId, BroadcastSpecial bs) {

        LambdaQueryWrapper<BroadcastRoom> lambd = new LambdaQueryWrapper<>();
        lambd.eq(BroadcastRoom::getRoomId, roomId);
        BroadcastRoom br = broadcastRoomMapper.selectOne(lambd);
        if (br == null) throw new BaseException(String.format(SPECIAL_MESS_1, roomId));
        if (!bs.getSpecialType().equals(br.getRoomType()))
            throw new BaseException(String.format(SPECIAL_MESS_0, br.getRoomId(), SpecialEnum.getName(br.getRoomType()), bs.getSpecialValue(), SpecialEnum.getName(bs.getSpecialType())));
        BroadcastRoom broadcastRoom = broadcastRoomMapper.checkBind(roomId);
        if (broadcastRoom != null)
            throw new BaseException(String.format(SPECIAL_MESS_2, roomId, broadcastRoom.getSpecialValue()));
        return br;
    }


    /**
     * 查询房间（直播间）列表
     *
     * @param broadcastRoomDto 房间（直播间）
     * @return 房间（直播间）
     */
    @Override
    public List<BroadcastRoomVo> selectBroadcastRoomList(BroadcastRoomDto broadcastRoomDto) {
        return broadcastRoomMapper.selectBroadcastRoomList(broadcastRoomDto);
    }

    /**
     * 新增房间（直播间）
     *
     * @param broadcastRoomDto 房间（直播间）（旧版）
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public Long insertBroadcastRoom(BroadcastRoomDto broadcastRoomDto) {
        BroadcastDebutLog broadcastDebutLog = new BroadcastDebutLog();
        BroadcastMember byId = null;
        BroadcastRoom broadcastRoom = null;
        //判断是否在麦上
        List<BroadcastSerialRequest> list = broadcastSerialRequestMapper.checkExist(new BroadcastSerialRequest());
        if (list != null) list.stream().forEach(l -> {
//            if (l.getRequestId() != null) throw new BaseException(String.format(ROOM_MESS_7, l.getRoomId()));
            if (l.getSerialId() != null) throw new BaseException(String.format(REQUES_MESS_2, l.getRoomId()));
        });
        //判断是否加入公会
        if (ONE_STRING.equals(broadcastRoomDto.getRoomType()))
            byId = iBroadcastMemberService.judgeByUserId(SecurityUtils.getUserId());
        if (ONE_STRING.equals(broadcastRoomDto.getRoomType()) && byId == null)
            throw new BaseException(ROOM_MESS_2);
        //  判断是否有个播房间
        if (ZERO_STRING.equals(broadcastRoomDto.getRoomType()))
            broadcastRoom = broadcastRoomMapper.selectOne(
                    new LambdaQueryWrapper<BroadcastRoom>()
                            .eq(BroadcastRoom::getCreateBy, SecurityUtils.getUserId())
                            .eq(BroadcastRoom::getRoomType, ZERO_STRING)
            );
        Long userId = SecurityUtils.getUserId();
        try {
            if (byId != null && byId.getRoomId() != null) {
                //判断上场开播是否正确结束(旧)
                //            BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(byId.getRoomId());
                //查看房间是否正常结束(新)
                BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByUserIdDebutLogLive(userId);
                if (byRoomId != null) return byRoomId.getRoomId();
                broadcastDebutLog.setRoomId(byId.getRoomId());
            } else if (broadcastRoom != null) {
                //写入个播厅信息
                //判断上场开播是否正确结束(旧)
                //            BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(byId.getRoomId());
                //查看房间是否正常结束(新)
                BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByUserIdDebutLog(userId);
                broadcastRoomDto.setRoomId(broadcastRoom.getRoomId());
                if (byRoomId != null) return byRoomId.getRoomId();
                broadcastRoomMapper.updateById(MyBeanUtils.entityListToVO(broadcastRoomDto, BroadcastRoom.class));
                broadcastDebutLog.setRoomId(broadcastRoom.getRoomId());
            } else {
                //新建房间
                broadcastRoom = MyBeanUtils.entityListToVO(broadcastRoomDto, BroadcastRoom.class);
                broadcastRoom.setRoomId(Long.valueOf(UUID.NormalID()));
                broadcastRoom.setCreateBy(SecurityUtils.getUserId());
                //只能公会会长能够创建直播厅的逻辑
                //BroadcastGuild byUserId = iBroadcastGuildService.findByUserId(SecurityUtils.getUserId());
                //if (byUserId != null) {
                //broadcastRoom.setRoomType(NumberConstant.ONE_STRING);
                //broadcastRoom.setGuildId(byUserId.getGuildId());
                //        }
                broadcastRoom.setRoomType(NumberConstant.ZERO_STRING);
                //公会所有成员都可以创建房间
                if (ONE_STRING.equals(broadcastRoomDto.getRoomType())) {
                    if (byId == null) throw new BaseException(String.format(ROOM_MESS_0, SecurityUtils.getUserId()));
                    broadcastRoom.setRoomType(NumberConstant.ONE_STRING);
                    broadcastRoom.setGuildId(byId.getGuildId());
                }
                ResultUtiles.resultNumber(broadcastRoomMapper.insert(broadcastRoom), INSERT);
                //厅播创建麦序
                if (ONE_STRING.equals(broadcastRoom.getRoomType())) {
                    byId.setRoomId(broadcastRoom.getRoomId());
                    iBroadcastMemberService.updateById(byId);
                    ResultUtiles.resultNumber(iBroadcastSerialService.addAll(broadcastRoom.getRoomId()), INSERT);
                }
                broadcastDebutLog.setRoomId(broadcastRoom.getRoomId());
            }

            broadcastDebutLog.setNoticeStatus(broadcastRoomDto.getNoticeStatus());
            ResultUtiles.resultNumber(iBroadcastDebutLogService.save(broadcastDebutLog), INSERT);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
//        redisUtils.hset(String.format(ROOM_COUNT,broadcastDebutLog.getDebutLogId()), VISITOR_NUMBER, ZERO_DECIMAL,ROOM_COUNT_TIME);
        redisUtils.hset(String.format(ROOM_COUNT, broadcastDebutLog.getDebutLogId()), GIFT_NUMBER, ZERO_DECIMAL, ROOM_COUNT_TIME);
        return broadcastDebutLog.getRoomId();
    }

    /**
     * 新增房间（直播间）
     *
     * @param broadcastRoomDto 房间（直播间）（现在版）
     * @return 结果
     */

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public Map<String, Object> insertBroadcastRoomNow(BroadcastRoomDto broadcastRoomDto) {
        Map<String, Object> map = new HashMap<>();
        map.put("code", 500);
        map.put("roomId", 0);
        BroadcastDebutLog broadcastDebutLog = new BroadcastDebutLog();
        broadcastDebutLog.setNoticeStatus(broadcastRoomDto.getNoticeStatus());
        Long roomId = 0l;
        //厅播数据
        BroadcastMember many = null;
        //个播数据
        BroadcastRoom single = null;
        Long userId = SecurityUtils.getUserId();
        try {
            //直播厅
            if (ONE_STRING.equals(broadcastRoomDto.getRoomType())) {
                //判断用户是否加入公会
                many = iBroadcastMemberService.judgeByUserId(SecurityUtils.getUserId());

                if (many != null) {
                    if (many.getRoomId() != null) {
                        //判断是否审核通过
                        BroadcastRoom broadcastRoom = broadcastRoomMapper.selectById(many.getRoomId());
                        if (!ONE_STRING.equals(broadcastRoom.getRoomInspect())) {
                            map.put("code", ZERO_STRING.equals(broadcastRoom.getRoomInspect()) ? ErrorEnum.MESS_203.getCode() : ErrorEnum.MESS_201.getCode());
                            map.put("roomId", many.getRoomId());
                            return map;
                        }
                        //判断是否被禁播
                        if (ONE_STRING.equals(broadcastRoom.getRoomStatus())) {
                            map.put("code", ErrorEnum.MESS_202.getCode());
                            map.put("roomId", many.getRoomId());
                            return map;
                        }
                        //查看房间是否正常结束(新)
                        BroadcastDebutLog last = iBroadcastDebutLogService.findByUserIdDebutLogLive(userId);
                        broadcastRoomDto.setRoomId(many.getRoomId());
                        broadcastRoomDto.setRoomInspect(broadcastRoom.getRoomInspect());
                        if (last != null) {
                            map.put("code", ErrorEnum.MESS_200.getCode());
                            map.put("roomId", last.getRoomId());
                            return map;
                        }
                        //修改房间信息
//                        broadcastRoomMapper.updateByIdDTO(broadcastRoomDto);
                        broadcastRoomMapper.updateById(MyBeanUtils.entityListToVO(broadcastRoomDto, BroadcastRoom.class));
                        broadcastDebutLog.setRoomId(many.getRoomId());
                        broadcastDebutLog.setGuildId(many.getGuildId());
                        //添加开播记录
                        insertDebutLog(broadcastDebutLog);
                        //发送异步消息向es中插入数据
                        new EsMQSend().sendMsg(BROADCAST_ROOM, broadcastDebutLog.getRoomId(), CRUDEnum.UPDATE);
                        map.put("code", ErrorEnum.MESS_200.getCode());
                        map.put("roomId", broadcastDebutLog.getRoomId());
                        return map;
                    } else {
                        //新增房间
                        broadcastRoomDto.setGuildId(many.getGuildId());
                        roomId = insertRoom(broadcastRoomDto);
                        many.setRoomId(roomId);
                        iBroadcastMemberService.updateById(many);
                        map.put("code", ErrorEnum.MESS_203.getCode());
                        map.put("roomId", roomId);
                        return map;
                    }
                } else {
                    throw new BaseException(String.format(ROOM_MESS_0, SecurityUtils.getUserId()));
                }
            }
            // 个播厅
            if (ZERO_STRING.equals(broadcastRoomDto.getRoomType())) {
                single = broadcastRoomMapper.selectOne(
                        new LambdaQueryWrapper<BroadcastRoom>()
                                .eq(BroadcastRoom::getCreateBy, SecurityUtils.getUserId())
                                .eq(BroadcastRoom::getRoomType, ZERO_STRING)
                );
                if (single != null) {
                    //判断房间审核是否通过
                    if (TWO_STRING.equals(single.getRoomInspect()))
                        throw new BaseException(String.format(ROOM_MESS_5, SecurityUtils.getUserId()));
                    //查看房间是否正常结束(新)
                    BroadcastDebutLog last = iBroadcastDebutLogService.findByUserIdDebutLog(userId);
                    broadcastRoomDto.setRoomId(single.getRoomId());
                    if (last != null) {
                        map.put("code", ErrorEnum.MESS_200.getCode());
                        map.put("roomId", last.getRoomId());
                        return map;
                    }
                    //修改房间信息
//                    broadcastRoomMapper.updateByIdDTO(broadcastRoomDto);
                    broadcastRoomMapper.updateById(MyBeanUtils.entityListToVO(broadcastRoomDto, BroadcastRoom.class));
                    broadcastDebutLog.setRoomId(single.getRoomId());
                    //添加开播记录
                    insertDebutLog(broadcastDebutLog);
                    //发送异步消息向es中插入数据
                    new EsMQSend().sendMsg(BROADCAST_ROOM, broadcastDebutLog.getRoomId(), CRUDEnum.UPDATE);
                    map.put("code", ErrorEnum.MESS_200.getCode());
                    map.put("roomId", broadcastDebutLog.getRoomId());
                    return map;
                }
                //新增房间
                roomId = insertRoom(broadcastRoomDto);
                //添加开播记录
                broadcastDebutLog.setRoomId(roomId);
                insertDebutLog(broadcastDebutLog);
            }
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        //发送异步消息向es中插入数据
        new EsMQSend().sendMsg(BROADCAST_ROOM, broadcastDebutLog.getRoomId(), CRUDEnum.INSERTE);
        map.put("code", ErrorEnum.MESS_200.getCode());
        map.put("roomId", roomId);
        return map;
    }

    public int insertDebutLog(BroadcastDebutLog broadcastDebutLog) throws TransactionalExcepion {
        int i = ResultUtiles.resultNumber(iBroadcastDebutLogService.save(broadcastDebutLog), INSERT);
        redisUtils.hset(String.format(ROOM_COUNT, broadcastDebutLog.getDebutLogId()), GIFT_NUMBER, ZERO_DECIMAL, ROOM_COUNT_TIME);
        return i;
    }

    public Long insertRoom(BroadcastRoomDto broadcastRoomDto) throws TransactionalExcepion {
        //新建房间
        BroadcastRoom broadcastRoom = MyBeanUtils.entityListToVO(broadcastRoomDto, BroadcastRoom.class);
        broadcastRoom.setRoomId(Long.valueOf(UUID.NormalID()));
        broadcastRoom.setCreateBy(SecurityUtils.getUserId());
        broadcastRoom.setOccupantId(SecurityUtils.getUserId());
        broadcastRoom.setRoomInspect(ZERO_STRING);
        broadcastRoom.setUpdateTime(null);
        //只能公会会长能够创建直播厅的逻辑
        //BroadcastGuild byUserId = iBroadcastGuildService.findByUserId(SecurityUtils.getUserId());
        //if (byUserId != null) {
        //broadcastRoom.setRoomType(NumberConstant.ONE_STRING);
        //broadcastRoom.setGuildId(byUserId.getGuildId());
        //        }
        broadcastRoom.setRoomType(NumberConstant.ZERO_STRING);
        //公会所有成员都可以创建房间
        if (ONE_STRING.equals(broadcastRoomDto.getRoomType())) {
            broadcastRoom.setRoomType(NumberConstant.ONE_STRING);
        }

        if (Strings.isEmpty(broadcastRoom.getRoomBackground())) {
            YamlPropertiesFactoryBean yamlFactory = new YamlPropertiesFactoryBean();
            yamlFactory.setResources(new ClassPathResource("application.yml"));
            Properties properties = yamlFactory.getObject();
            broadcastRoom.setRoomBackground(properties.getProperty("def_bkgd"));

        }
        ResultUtiles.resultNumber(broadcastRoomMapper.insert(broadcastRoom), INSERT);
        return broadcastRoom.getRoomId();
    }

    /**
     * 修改房间（直播间）
     *
     * @param broadcastRoom 房间（直播间）
     * @return 结果
     */
    @Override
    public int updateBroadcastRoom(BroadcastRoom broadcastRoom) {
        return broadcastRoomMapper.updateById(broadcastRoom);
    }

    /**
     * 审核
     */
    @Transactional
    public int roomExamine(BroadcastRoom broadcastRoom) {
        int i = 0;
        try {
            if (ONE_STRING.equals(broadcastRoom.getRoomType()) && ONE_STRING.equals(broadcastRoom.getRoomInspect())) {
                iBroadcastSerialService.addAll(broadcastRoom.getRoomId());
            }
            i = broadcastRoomMapper.updateById(broadcastRoom);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    ;

    /**
     * 修改状态
     */
    @Transactional(rollbackFor = RuntimeException.class)
    public int changeStatus(BroadcastRoom broadcastRoom) {
        broadcastRoom.setRoomStatus(broadcastRoom.getRoomStatus().equals(NumberConstant.ZERO_STRING) ? ONE_STRING : NumberConstant.ZERO_STRING);
        if (ONE_STRING.equals(broadcastRoom.getRoomStatus())) {
            //判断房间是否在直播
            BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(broadcastRoom.getRoomId());
            if (byRoomId != null) {
                //关闭房间
                iBroadcastDebutLogService.updateEndTime(byRoomId);
                cacheUtils.clears(ROOM_LINK);
            }

        }
        //修改房间使用状态
        return broadcastRoomMapper.update(broadcastRoom,
                new LambdaQueryWrapper<BroadcastRoom>()
                        .eq(BroadcastRoom::getRoomId, broadcastRoom.getRoomId())
        );

    }

    /**
     * 批量删除房间（直播间）
     *
     * @param roomIds 需要删除的房间（直播间）主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomByRoomIds(Long[] roomIds, Long guildId) {
        return broadcastRoomMapper.deleteBroadcastRoomByRoomIds(roomIds, guildId);
    }

    /**
     * 删除房间（直播间）信息
     *
     * @param roomId 房间（直播间）主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomByRoomId(Long roomId) {
        return broadcastRoomMapper.deleteBroadcastRoomByRoomId(roomId);
    }

    /**
     * 多条件查询正在直播的房间
     *
     * @param broadcastRoom 房间（直播间）
     * @return 房间（直播间）集合
     */
    public List<BroadcastRoomVo> findByList(BroadcastRoomDto broadcastRoom) {
        List<BroadcastRoomVo> list = broadcastRoomMapper.findByList(broadcastRoom);
        list.stream().forEach(l -> {
            //获取当前房间人数
            List<Integer> arr = null;
            try {
//                arr = roomRest.describeUserNum(l.getRoomId());
            } catch (Exception e) {
                log.info("获取当前房间人数失败");
            }
            int hget = ZERO;
            if (arr != null && arr.size() != ZERO)
                hget = arr.get(ZERO);
            l.setDebutActivePop(hget);
            //获取礼物数
            Object gift = redisUtils.hget(String.format(ROOM_COUNT, l.getDebutLogId()), GIFT_NUMBER);
            if (gift == null) gift = ZERO;
            l.setGifts(ConversionTypeUtiles.getBigDecimal(gift).intValue());
            //给封面链接添加访问地址协议
            if (l.getRoomCover().contains(SERVER_AGREEMENT)) return;
            StringBuffer sb = new StringBuffer(SERVER_URL);
            sb.append(l.getRoomCover());
            l.setRoomCover(sb.toString());
        });
//        List<BroadcastCardUsingLog> broadcastCardUsingLogs = broadcastCardUsingLogMapper.getUseList();
        List<BroadcastRoomVo> collect = list.stream().sorted((o1, o2) -> {
            //0 保持 1向后移动 -1表示向前移动
            if (ONE_STRING.equals(o1.getRoomActive()) && ONE_STRING.equals(broadcastRoom.getRoomActive())) return ZERO;
            //人气=（人数*2+礼物流水）
            int one = Math.addExact(Math.multiplyExact(o1.getDebutActivePop(), TWO), o1.getGifts());
            int two = Math.addExact(Math.multiplyExact(o2.getDebutActivePop(), TWO), o2.getGifts());
            return two - one;
        }).map(b -> {
            b.setDebutActivePop(Math.addExact(Math.multiplyExact(b.getDebutActivePop(), TWO), b.getGifts()));
            return b;
        }).collect(Collectors.toList());
        return collect;
    }

    @Override
    public int updateRoomNotice(BroadcastRoomDto broadcastRoomDto) {
        //验证用户是否属于该房间的房主或管理
        Long userid = broadcastRoomMapper.checkRole(broadcastRoomDto.getRoomId(), SecurityUtils.getUserId(), RoleEnum.getName(2l));
        if (userid == null || userid.longValue() == 0) throw new BaseException(ROOM_MESS_6);
        BroadcastRoom br = new BroadcastRoom();
        br.setRoomId(broadcastRoomDto.getRoomId());
        br.setRoomNotice(broadcastRoomDto.getRoomNotice());
        return broadcastRoomMapper.updateById(br);
    }

    /**
     * 查询总收礼数和当前直播开始多长时间
     *
     * @param roomId
     * @return
     */
    public Map<String, Object> findByTotalAndTime(Long roomId) {
        return broadcastRoomMapper.findByTotalAndTime(roomId);
    }

    /**
     * 修改热门状态
     *
     * @return
     */
    public int changeState(Long roomId, String roomActive) {
        return broadcastRoomMapper.changeState(roomId, roomActive);
    }

    @Data
    public class Contribution {
        private Long id;
        private Long debutLogId;
        private Long userId;
        private String userNickName;
        private String userAvatar;
        private BigDecimal contributeSum; // 贡献值
    }

    /**
     * 当前人数
     */
    public int flow(PeopleInRoom peopleInRoom) {
        int number = peopleInRoom.getNumber();
//        BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByDebutLogId(peopleInRoom.getDebutLogId());
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        Long debutLogId = peopleInRoom.getDebutLogId();
        BroadcastRoomVo broadcastRoomVo = getBroadcastRoomVo(sysUserInformation);
        if (number == ONE) {
            redisUtils.hiset(String.format(ROOM_COUNT, debutLogId), VISITOR_NUMBER, number);
            redisUtils.hset(String.format(ROOM_NUMBER, debutLogId), String.format(ROOM_PEOPLE_INFO, broadcastRoomVo.getUserId()), broadcastRoomVo);
        } else {
            redisTemplate.opsForHash().delete(String.format(ROOM_NUMBER, debutLogId), String.format(ROOM_PEOPLE_INFO, broadcastRoomVo.getUserId()));
        }
        redisUtils.hiset(String.format(ROOM_COUNT, debutLogId), String.format(REAL_NUMBER, peopleInRoom.getSex()), number);

        return 1;
    }

    private static BroadcastRoomVo getBroadcastRoomVo(SysUserInformation sysUserInformation) {
        BroadcastRoomVo broadcastRoomVo = new BroadcastRoomVo();
        broadcastRoomVo.setUserId(sysUserInformation.getId());
        broadcastRoomVo.setAvatar(sysUserInformation.getAvatar());
        broadcastRoomVo.setUserName(sysUserInformation.getNickName());
        broadcastRoomVo.setWealthGrade(sysUserInformation.getWealthGrade().toString());
        broadcastRoomVo.setCharmGrade(sysUserInformation.getCharmGrade().toString());
        broadcastRoomVo.setContributionSum(new BigDecimal(0));
        return broadcastRoomVo;
    }

    /**
     * 修改房间使用人
     */
    public int updeteByOccupant(Long roomId, Long userId) {

        return broadcastRoomMapper.updateById(new BroadcastRoom(roomId, userId));
    }

    /**
     * 访客退房清理申请表、麦序表
     */
    public String checkOut(BroadcastSerialRequest broadcastSerialRequest) {
        //清空申请表
        iBroadcastSerialRequestService.removeByUserId(broadcastSerialRequest);
        //清空麦序表
        iBroadcastSerialService.updateByUserIdAndRoomId(broadcastSerialRequest);
        //清空将用户从zim中移除
        return roomRest.kickoutRoomUser(broadcastSerialRequest.getRoomId(), broadcastSerialRequest.getUserId());
    }

    /**
     * 根据用户id查看用户是否在直播（开房或麦上的主播）
     */
    public List<BroadcastRoomVo> getLiveStatus(Long[] userIds) {
        return broadcastRoomMapper.getLiveStatus(userIds);
    }

    /**
     * 获取房间用户列表
     */
    public List<BroadcastRoomVo> getUsersByRoomId(Long roomId) {
        BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(roomId);
        Set<ZSetOperations.TypedTuple<String>> set = redisTemplate.opsForZSet().reverseRangeWithScores(GIFT_REDIS_BILLBOARD + byRoomId.getDebutLogId().toString() + ":" + byRoomId.getDebutLogId().toString(), 0, -1);
        List<ZSetOperations.TypedTuple<String>> lastThree = new ArrayList<>();// 财富前3
        if (set != null && set.size() > 0) {
            for (int i = 0; i < 3 && i < set.size(); i++) {
                lastThree.add(set.toArray(new ZSetOperations.TypedTuple[0])[i]);
            }
        }
        HashOperations hashOperations = redisTemplate.opsForHash();
        List<BroadcastRoomVo> userInfo = hashOperations.values(String.format(ROOM_NUMBER, byRoomId.getDebutLogId()));
        lastThree.forEach(l -> {
            userInfo.stream().forEach(u -> {
                String value =l.getValue().toString();
                if (value.equals(u.getUserId().toString())) {
                    u.setContributionSum(new BigDecimal(l.getScore()));
                }
            });
        });
        Comparator<BroadcastRoomVo> contributionSumComparator = (p1, p2) -> Integer.compare(p2.getContributionSum().intValue(), p1.getContributionSum().intValue());
        Comparator<BroadcastRoomVo> wealthGradeComparator = (p2, p1) -> p1.getWealthGrade().compareTo(p2.getWealthGrade());

        List<BroadcastRoomVo> collect = userInfo.stream().filter(u -> u.getContributionSum().intValue() > 0).collect(Collectors.toList());
        List<BroadcastRoomVo> collect1 = userInfo.stream().filter(u -> u.getContributionSum().intValue() == 0).collect(Collectors.toList());
        Collections.sort(collect, contributionSumComparator);
        Collections.sort(collect1, wealthGradeComparator);
        collect.addAll(collect1);
        return collect;
    }

    /**
     * 获取有多少使用热门卡的房间
     */
    public int countByActive() {
        return broadcastRoomMapper.countByActive();
    }

    /**
     * 根据标签随机返回一个房间
     */
    public BroadcastRoomVo randomRoomByLabel(Long labelId) {
        BroadcastRoomDto broadcastRoomDto = new BroadcastRoomDto();
        broadcastRoomDto.setLabelId(labelId);
        BroadcastRoomVo roomInfo = broadcastRoomMapper.findRoomInfo(broadcastRoomDto);
        return pubPro(roomInfo);
    }

    /**
     * 根据房主性别随机返回一个房间
     */
    public BroadcastRoomVo randomRoomBySex(int sex) {
        BroadcastRoomDto broadcastRoomDto = new BroadcastRoomDto();
        broadcastRoomDto.setSex(sex);
        broadcastRoomDto.setRoomType(ONE_STRING);
        BroadcastRoomVo roomInfo = broadcastRoomMapper.findRoomInfo(broadcastRoomDto);
        return pubPro(roomInfo);
    }

    ;

    public BroadcastRoomVo pubPro(BroadcastRoomVo roomInfo) {
        if (roomInfo != null) {
            if (StringUtils.isEmpty(roomInfo.getAvatar()))
                roomInfo.setAvatar(HEAD_IMG);
            Long debutLogId = roomInfo.getDebutLogId();
            List<BroadcastSerial> byRoomId = roomInfo.getList();
            //判断redis中有没有魅力值
            if (redisUtils.hasKey(GIFT_REDIS_BILLBOARD + debutLogId.toString())) {
                Object charm = redisUtils.hget(GIFT_REDIS_BILLBOARD + debutLogId.toString(), roomInfo.getUserId().toString());
                if (Objects.nonNull(charm)) {
                    byRoomId.stream().forEach(l -> {
                        if (charm != null && charm instanceof BigDecimal) {
                            BigDecimal ancharGift = (BigDecimal) charm;
                            l.setCharmSum(ConversionTypeUtiles.conversion(ancharGift));
                        }
                    });
                }

                //向麦序上放魅力值
                roomInfo.getList().forEach(l -> {
                    if (Objects.nonNull(l.getUserId())) {
                        Object h = redisUtils.hget(GIFT_REDIS_BILLBOARD + debutLogId, l.getUserId().toString());
                        if (h != null && h instanceof BigDecimal) {
                            BigDecimal ancharGift = (BigDecimal) h;
                            l.setCharmSum(ConversionTypeUtiles.conversion(ancharGift));
                        } else {
                            BigDecimal ancharGift = new BigDecimal(0);
                            l.setCharmSum(ConversionTypeUtiles.conversion(ancharGift));
                        }
                        //判断状态为2 没有用户的情况
                        if (TWO_STRING.equals(l.getSerialStatus()) && l.getUserId() == null)
                            l.setSerialStatus(ZERO_STRING);

                    }else{
                        l.setCharmSum(ZERO_STRING);
                        l.setAvatar(null);
                        l.setUserName(null);
                    }
                });
            }
        }
        return roomInfo;
    }


    /**
     * 从即枸获取在线人数
     */
    public int getRealNumberZego(BroadcastRoomVo roomInfo) {
        //获取访问累计数
//            Object hget = redisUtils.hget(String.format(ROOM_COUNT,  roomInfo.getDebutLogId()), VISITOR_NUMBER);
//            if (hget == null) hget = ZERO;
        List<Integer> list = null;
        try {
            //获取当前房间人数
            list = roomRest.describeUserNum(roomInfo.getRoomId());
        } catch (Exception e) {
            log.info("获取当前房间人数失败");
        }
        int hget = ZERO;
        if (list != null && list.size() != ZERO)
            hget = list.get(ZERO);
        //获取礼物数
        Object gift = redisUtils.hget(String.format(ROOM_COUNT, roomInfo.getDebutLogId()), GIFT_NUMBER);
        if (gift == null) gift = ZERO;
        roomInfo.setGifts(ConversionTypeUtiles.getBigDecimal(gift).intValue());
        //人气=（人数*2+礼物流水）
        int one = Math.addExact(Math.multiplyExact(hget, TWO), roomInfo.getGifts());
        return one;
    }

    /**
     * 获取房间人数在线人数
     */
    public Map<String, Long> getRealNumber() {
        String format = new SimpleDateFormat("yyyy-MM-dd").format(DateUtils.getNowDate());
//        Map<String, String> entries = redisTemplate.opsForHash().entries(BaseConstans.ON_LINE + format);
//        int size = entries.size();
//        Set<ZSetOperations.TypedTuple<String>> range = redisTemplate.opsForZSet().reverseRangeWithScores(BaseConstans.ON_LINE + format, 0, -1);
//        Long girlNumber = 0l;
//        Long boyNumber = 0l;
        Long boyNumber = (Long) redisTemplate.opsForHash().get(BaseConstans.ON_LINE + format, "boy");
        Long girlNumber = (Long) redisTemplate.opsForHash().get(BaseConstans.ON_LINE + format, "girl");
        Map<String, Long> map = new HashMap<>();
        map.put("girlNumber", girlNumber);
        map.put("boyNumber", boyNumber);
        map.put("allNumber", girlNumber + boyNumber);
        return map;
    }


    /**
     * 根据roomId从cache中拿去房间标题
     */
    public String getRoomTitle(Long roomId) {
        String title = "";
        Object o = cacheUtils.get(ROOM_LIST);
        if (o instanceof List) {
            List<BroadcastRoomVo> list = (List<BroadcastRoomVo>) o;
            for (BroadcastRoomVo br : list) {
                if (br.getRoomId().equals(roomId)) {
                    title = br.getRoomTitle();
                    break;
                }
            }
        }
        return title;
    }

    @Override
    public boolean titleUser() {
        SysUserApp sysUserApp = new SysUserApp();
        sysUserApp.setStatus("1");
        List<SysUserApp> sysUserApps = feituSysUserAppService.selectUserList(sysUserApp);
        HashOperations hashOperations = redisTemplate.opsForHash();
        // String.format(ROOM_NUMBER, debutLogId)
        Set keys = hashOperations.keys(ROOM_NUMBER);
        Iterator iterator = keys.iterator();
        while (iterator.hasNext()){
            String next =(String) iterator.next();
            System.out.println(next);
        }
//        for (SysUserApp userApp : sysUserApps) {
//
//        }
        return false;
    }

}



