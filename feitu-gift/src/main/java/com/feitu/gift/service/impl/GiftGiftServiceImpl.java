package com.feitu.gift.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.GiftDTO;
import com.feitu.common.domain.MessageDTO;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.lock.KeyLock;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.gift.domain.*;
import com.feitu.gift.domain.dto.*;
import com.feitu.gift.domain.form.BoxGiftFrom;
import com.feitu.gift.domain.form.ContributeForm;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.form.HallGuildForm;
import com.feitu.gift.mapper.GiftGiftMapper;
import com.feitu.gift.rabbitmq.GiftCustomSender;
import com.feitu.gift.service.IGiftAnchorProportionService;
import com.feitu.gift.service.IGiftBackpackService;
import com.feitu.gift.service.IGiftGiftService;
import com.feitu.money.service.OrderService;
import com.feitu.system.mapper.SysUserInformationMapper;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 礼物Service业务层处理
 *
 * @author feitu
 * @date 2023-11-11
 */
@Service
public class GiftGiftServiceImpl extends ServiceImpl<GiftGiftMapper, GiftGift> implements IGiftGiftService {
    @Autowired
    private GiftGiftMapper giftGiftMapper;

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private OrderService orderService;

    @Autowired
    private IGiftAnchorProportionService giftAnchorProportionService;

    @Autowired
    private GiftCustomSender customSender;
    @Autowired
    private IGiftBackpackService giftBackpackService;

    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    private final KeyLock<String> keyLock = new KeyLock<String>();


//    private ReentrantLock keyLock = new ReentrantLock(true);

    /**
     * 查询礼物
     *
     * @param id 礼物主键
     * @return 礼物
     */
    @Override
    public GiftGift selectGiftGiftById(Long id) {
        return giftGiftMapper.selectGiftGiftById(id);
    }

    /**
     * 查询礼物列表
     *
     * @param giftGift 礼物
     * @return 礼物
     */
    @Override
    public List<GiftGift> selectGiftGiftList(GiftGift giftGift) {
        return giftGiftMapper.selectGiftGiftList(giftGift);
    }

    /**
     * 新增礼物
     *
     * @param giftGift 礼物
     * @return 结果
     */
    @Override
    public int insertGiftGift(GiftGift giftGift) {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        giftGift.setOperId(user.getUserId());
        giftGift.setOperPerson(user.getNickName());
        giftGift.setDelFlag(0);
        int i = giftGiftMapper.insertGiftGift(giftGift);
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return i;
    }

    /**
     * 修改礼物
     *
     * @param giftGift 礼物
     * @return 结果
     */
    @Override
    public int updateGiftGift(GiftGift giftGift) {
        giftGift.setUpdateTime(DateUtils.getNowDate());
        SysUser user = SecurityUtils.getLoginUser().getUser();
        giftGift.setOperId(user.getUserId());
        giftGift.setOperPerson(user.getNickName());
        giftGift.setDelFlag(0);
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return giftGiftMapper.updateGiftGift(giftGift);
    }

    /**
     * 批量删除礼物
     *
     * @param ids 需要删除的礼物主键
     * @return 结果
     */
    @Override
    public int deleteGiftGiftByIds(Long delFlag, Long[] ids) {
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return giftGiftMapper.deleteGiftGiftByIds(delFlag, ids);
    }



    /**
     * 用户送礼
     *
     * @param giftDTO
     * @return
     */
    @Override
    @Transactional
    public List<GiftGiftForm> addGiftToAchor(GiftDTO giftDTO) {
        giftDTO.setUserId(SecurityUtils.getUserId()); // 用户id
        GiftGift giftGift = giftGiftMapper.selectGiftGiftById(giftDTO.getGiftId());
        Date nowDate = DateUtils.getNowDate();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(nowDate);
        // 判断数量，不等于1就进行计算 (礼物数量相对应的价格)
        keyLock.lock("GIFT" + giftDTO.getRoomId().toString());
        HashOperations hashOperations = redisTemplate.opsForHash();
        try {
            List<Long> userIds = giftGiftMapper.selectWhite(); // 查找白名单
            if (!userIds.contains(giftDTO.getUserId())) {
                MiaoYuAssert.isNull(giftDTO.getAnchorIds().stream().filter(id -> id.equals(giftDTO.getUserId())).collect(Collectors.toList()), ResponseCode.RESPONSE_CODE_40038);
            }
            List<GiftAnchorProportion> giftAnchorProportions = giftAnchorProportionService.selectGiftAnchorProportionList(new GiftAnchorProportion());// 所有的抽成比例
            List<GiftGiftForm> list = new ArrayList<>();
            BigDecimal giftMultiply = giftGift.getGiftDiamond().multiply(BigDecimal.valueOf(giftDTO.getNumber())); // 单个主播的礼物 礼物价值*礼物数量
            HallGuildForm hallGuildForm = giftGiftMapper.selectHallGuild(giftDTO.getRoomId()); // 厅主和公会主
            if (!giftDTO.getGiftKindId().equals(99L)) {
                BigDecimal multiply = giftMultiply.multiply(BigDecimal.valueOf(giftDTO.getAnchorIds().size())); // 单个主播的礼物价值*主播人数 = 用户消费
                // 判断用户账户内余额是否充足
                BigDecimal coin = orderService.findCoin(giftDTO.getUserId());
                BigDecimal bigDecimal = orderService.userDiamondQuery(giftDTO.getUserId());
                if (giftDTO.getPayMethod().equals(1L) && bigDecimal.intValue() < multiply.intValue() && coin.intValue() >= multiply.intValue()) {
                    MiaoYuAssert.isBoolean(true
                            , ResponseCode.RESPONSE_CODE_40042);
                }
                if (bigDecimal.intValue() < multiply.intValue() && coin.intValue() < multiply.intValue()) {
                    MiaoYuAssert.insufficient(-1, ResponseCode.RESPONSE_CODE_40033);
                }
                // 计算分成
                BigDecimal anchorProportion = null; // 主播抽成
                BigDecimal guildProportion = null; // 公会抽成
                BigDecimal hallProportion = null; // 厅主抽成
                // 计算抽成
                BigDecimal anchorSubtract = null;//主播
                BigDecimal guildSubtract = null; // 公会
                BigDecimal hallSubtract = null; //厅主
//            循环主播列表

                // @TODO giftMultiply 已经计算过礼物数量 用户消费的
                for (Long anchorId : giftDTO.getAnchorIds()) {
                    anchorProportion = giftAnchorProportions.get(0).getProportionPercentage();
                    hallProportion = giftAnchorProportions.get(2).getProportionPercentage(); // 厅主
                    guildProportion = giftAnchorProportions.get(3).getProportionPercentage(); // 公会主
                    Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId(); // 订单号
                    Long guild = giftGiftMapper.getBroadcastMemberGuild(anchorId); // 主播公会,,
                    if (giftDTO.getRoomType().equals(BaseConstans.BaseGift.GIFT_ROOM_TYPE)) {
                        // 个播
                        anchorSubtract = giftMultiply.multiply(anchorProportion); //主播得到
                        toOne(giftDTO.getPayMethod(), giftDTO.getUserId(), giftMultiply, anchorId, giftDTO.getFamilyId(), giftDTO.getRoomId(), anchorSubtract, format, snowFlakeId, 0L, giftMultiply);
//                        MiaoYuAssert.insufficient(zero,ResponseCode.RESPONSE_CODE_40029);
                    } else {
                        //厅播
                        hallSubtract = giftMultiply.multiply(hallProportion);
                        guildSubtract = giftMultiply.multiply(guildProportion);
                        if (Objects.nonNull(guild)) {
                            // 有公会的 提成是65% 每个主播都是65%
                            anchorProportion = giftAnchorProportions.get(1).getProportionPercentage(); // 主播提成%
                        }
                        anchorSubtract = giftMultiply.multiply(anchorProportion);
                        toMoney(giftDTO.getPayMethod(), giftDTO.getUserId(), giftMultiply, anchorId, guild, anchorSubtract, hallGuildForm.getHallId(), hallGuildForm.getHallGuildId(), hallSubtract, hallGuildForm.getGuildHeadId(), hallGuildForm.getGuildHeadGuildId(), guildSubtract, giftDTO.getRoomId(), snowFlakeId, giftMultiply);
                    }
                    // 处理
                    GiftGiftForm giftGiftForm = new GiftGiftForm();
                    giftGiftForm.setGiftName(giftGift.getGiftName());
                    giftGiftForm.setGiftPicture(giftGift.getGiftPicture());
                    giftGiftForm.setGiftNumber(giftDTO.getNumber());
                    giftGiftForm.setGiftKindId(giftDTO.getGiftKindId());
                    SysUserInformation anchorUser = sysUserInformationMapper.selectById(anchorId);
                    giftGiftForm.setAnchorUser(anchorUser);
                    list.add(giftGiftForm);
                    Object obj = hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), anchorId.toString());
                    BigDecimal add = null;
                    // 将数据放入redis给前端麦序上展示
                    if (obj != null && obj instanceof BigDecimal) {
                        BigDecimal anchorGift = (BigDecimal) obj;
                        add = anchorGift.add(giftMultiply);
                    } else {
                        BigDecimal anchorGift = new BigDecimal(0);
                        add = anchorGift.add(giftMultiply);
                    }
                    redisTemplate.opsForHash().put(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), anchorId.toString(), add);
                    sendMessage(giftDTO, giftMultiply, hallGuildForm, giftGift, anchorId, snowFlakeId, anchorSubtract, giftDTO.getUserId()); // 发送消息
//                    sysUserInformationService.increaseCharmValue(anchorId,giftMultiply.longValue()); // 魅力值
                }
//                sysUserInformationService.increaseWealthValue(giftDTO.getUserId(),multiply.longValue());//增加财富值
            } else { // 用户背包内礼物是否足够
                // 计算数量
                Long backNumber = giftDTO.getNumber() * giftDTO.getAnchorIds().size();
                List<GiftGiftForm> giftGiftForms = giftBackpackService.selectUserBack(giftDTO.getUserId());
                List<GiftGiftForm> collect = giftGiftForms.stream().filter(b -> b.getGiftId().equals(giftDTO.getGiftId())).collect(Collectors.toList());
                Optional<GiftGiftForm> first = giftGiftForms.stream().filter(b -> b.getGiftId().equals(giftDTO.getGiftId())).findFirst();
//                System.out.println(giftGiftFormStream);
                MiaoYuAssert.isNotNull(collect, ResponseCode.RESPONSE_CODE_40036);
                if (first.get().getGiftNumber() < backNumber) {
                    MiaoYuAssert.isZero(BaseConstans.CONSTANT_ZERO, ResponseCode.RESPONSE_CODE_40045);
                }
                if (giftDTO.getGiftKindId().intValue() == 99) {
                    giftGift.setGiftKindId(99L);
                }
                BigDecimal anchorProportion = null; // 主播抽成
                BigDecimal guildProportion = null; // 公会抽成
                BigDecimal hallProportion = null; // 厅主抽成
                // 计算抽成
                BigDecimal anchorSubtract = null;//主播
                BigDecimal guildSubtract = null; // 公会
                BigDecimal hallSubtract = null; //厅主
                anchorProportion = giftAnchorProportions.get(0).getProportionPercentage();
                hallProportion = giftAnchorProportions.get(2).getProportionPercentage(); // 厅主
                guildProportion = giftAnchorProportions.get(3).getProportionPercentage(); // 公会主
                for (Long anchorId : giftDTO.getAnchorIds()) {
                    Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId(); // 订单号
                    Long guild = giftGiftMapper.getBroadcastMemberGuild(anchorId); // 主播公会
                    if (giftDTO.getRoomType().equals(BaseConstans.BaseGift.GIFT_ROOM_TYPE)) { // 个播
                        anchorSubtract = giftMultiply.multiply(anchorProportion); //主播得到
                        toOne(giftDTO.getPayMethod(), giftDTO.getUserId(), new BigDecimal(0), anchorId, giftDTO.getFamilyId(), giftDTO.getRoomId(), anchorSubtract, format, snowFlakeId, 0L, giftMultiply);
                    } else { // 厅播
                        hallSubtract = giftMultiply.multiply(hallProportion);
                        guildSubtract = giftMultiply.multiply(guildProportion);
                        if (guild != null) {
                            // 有公会的 提成是65% 每个主播都是65%
                            anchorProportion = giftAnchorProportions.get(1).getProportionPercentage(); // 主播提成%
                        }
                        anchorSubtract = giftMultiply.multiply(anchorProportion);
                        toMoney(giftDTO.getPayMethod(), giftDTO.getUserId(), new BigDecimal(0), anchorId, guild, anchorSubtract, hallGuildForm.getHallId(), hallGuildForm.getHallGuildId(), hallSubtract, hallGuildForm.getGuildHeadId(), hallGuildForm.getGuildHeadGuildId(), guildSubtract, giftDTO.getRoomId(), snowFlakeId, giftMultiply);
                    }

                    GiftGiftForm giftGiftForm = new GiftGiftForm();
                    giftGiftForm.setGiftName(giftGift.getGiftName());
                    giftGiftForm.setGiftPicture(giftGift.getGiftPicture());
                    giftGiftForm.setGiftNumber(giftDTO.getNumber());
                    giftGiftForm.setGiftKindId(giftDTO.getGiftKindId());
                    SysUserInformation anchorUser = sysUserInformationMapper.selectById(anchorId);
                    giftGiftForm.setAnchorUser(anchorUser);
                    list.add(giftGiftForm);
                    Object obj = hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), anchorId.toString());
                    BigDecimal add = null;
                    // 将数据放入redis给前端麦序上展示
                    if (obj != null && obj instanceof BigDecimal) {
                        BigDecimal anchorGift = (BigDecimal) obj;
                        add = anchorGift.add(giftMultiply);
                    } else {
                        BigDecimal anchorGift = new BigDecimal(0);
                        add = anchorGift.add(giftMultiply);
                    }
                    redisTemplate.opsForHash().put(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), anchorId.toString(), add);
                    sendMessage(giftDTO, giftMultiply, hallGuildForm, giftGift, anchorId, snowFlakeId, anchorSubtract, giftDTO.getUserId());
//                    sysUserInformationService.increaseCharmValue(anchorId,giftMultiply.longValue()); // 魅力值
                }
                giftBackpackService.updateUserBack(first.get().getId(), backNumber);
            }
            if (giftGift.getGiftDiamond().compareTo(new BigDecimal(BaseConstans.GIFT_THIRTY_THOUSAND)) >= 0) {
                MessageInfo messageInfo = new MessageInfo();
                messageInfo.setImg(giftGift.getGiftLittlePicture());
                messageInfo.setUserName(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNickName());
                messageInfo.setType(BaseConstans.CONSTANT_ZERO);
                messageInfo.setRoomId(giftDTO.getRoomId().toString());
                messageInfo.setGiftName(giftGift.getGiftName());
                messageInfo.setNumber(giftDTO.getAnchorIds().size());
                String roomName = giftGiftMapper.selectRoomInfo(giftDTO.getRoomId());
                messageInfo.setRoomName(roomName);
                MessageBody messageBody = new MessageBody();
                messageBody.setMessage(JSON.toJSONString(messageInfo));
                RequestParamVO requestParamVO = new RequestParamVO();
                requestParamVO.setFromUserId(giftDTO.getUserId().toString());
                requestParamVO.setMessageType(1L);
                requestParamVO.setMessageBody(messageBody);
                Map<String, Object> map = new HashMap<>();
                map.put("FromUserId", requestParamVO.getFromUserId());
                map.put("MessageType", requestParamVO.getMessageType());
                map.put("MessageBody", requestParamVO.getMessageBody());
                customSender.sendZEGOMessage(map);
            }
            // 保存用户送礼日志和主播收礼日志
            System.out.println("返回礼物数据飘窗");
            return list;
        } catch (BusinessException e) {
            throw new BusinessException(e.getCode(), e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            throw new BusinessException(500, e.getMessage());
        } finally {
            keyLock.unlock("GIFT" + giftDTO.getRoomId().toString());
        }

////        Long number = giftDTO.getNumber() * giftDTO.getAnchorIds().size();
//        List<GiftGiftForm> list = new ArrayList<>();
//
//        try {
//            if (giftDTO.getGiftKindId().intValue() == 99) {
//                giftGift.setGiftKindId(99L);
//            }
//            MiaoYuAssert.isNotNull(giftGift, ResponseCode.RESPONSE_CODE_400);
//            // 日期
//
//            List<GiftGiftForm> collect = null;
//            if (giftDTO.getGiftKindId().intValue() == 99) {// 查询用户背包中的礼物是否存在，并且判断数量是否足够
//                List<GiftGiftForm> giftGiftForms = giftBackpackService.selectUserBack(giftDTO.getUserId());
//                collect = giftGiftForms.stream().filter(b -> b.getId().equals(giftDTO.getGiftId())).collect(Collectors.toList());
//                MiaoYuAssert.isNotNull(collect, ResponseCode.RESPONSE_CODE_40036);
//            }
//            int zero = 0;
//            String str = (String) redisTemplate.opsForValue().get("app_login_userid:" + giftDTO.getUserId());
//            LoginUser o = (LoginUser) redisTemplate.opsForValue().get(str);
//            SysUserInformation sysUserInformation = o.getSysUserApp().getSysUserInformation();
////            HashOperations hashOperations = redisTemplate.opsForHash();
//            CountDownLatch latch = new CountDownLatch(giftDTO.getAnchorIds().size());
//            for (int i = 0; i < giftDTO.getAnchorIds().size(); i++) {
//                // 异步扣款
//                new Thread(new GiftThread(latch, i, giftDTO, giftGift, orderService, sysUserInformation, boxPrice, format, zero, sysUserInformationMapper, hashOperations, collect)).start();
//                GiftGiftForm giftGiftForm = new GiftGiftForm();
//                giftGiftForm.setGiftName(giftGift.getGiftName());
//                giftGiftForm.setGiftPicture(giftGift.getGiftPicture());
//                giftGiftForm.setGiftNumber(giftDTO.getNumber());
//                giftGiftForm.setGiftKindId(giftDTO.getGiftKindId());
//                Long id = giftDTO.getAnchorIds().get(i);
//                SysUserInformation anchorUser = sysUserInformationMapper.selectById(id);
//                giftGiftForm.setAnchorUser(anchorUser);
//                list.add(giftGiftForm);
//                // 麦上魅力值
//                Object obj = hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), id.toString());
//                BigDecimal add = null;
//                // 将数据放入redis给前端麦序上展示
//                if (obj != null && obj instanceof BigDecimal) {
//                    BigDecimal anchorGift = (BigDecimal) obj;
//                    add = anchorGift.add(giftMultiply);
//                } else {
//                    BigDecimal anchorGift = new BigDecimal(0);
//                    add = anchorGift.add(giftMultiply);
//                }
//                redisTemplate.opsForHash().put(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), id.toString(), add);
//            }
//            if (giftGift.getGiftDiamond().compareTo(new BigDecimal(BaseConstans.GIFT_THIRTY_THOUSAND)) >= 0) {
//                MessageInfo messageInfo = new MessageInfo();
//                messageInfo.setImg(giftGift.getGiftLittlePicture());
//                messageInfo.setUserName(sysUserInformation.getNickName());
//                messageInfo.setType(BaseConstans.CONSTANT_ZERO);
//                messageInfo.setRoomId(giftDTO.getRoomId().toString());
//                messageInfo.setGiftName(giftGift.getGiftName());
//                messageInfo.setNumber(giftDTO.getAnchorIds().size());
//                String roomName = giftGiftMapper.selectRoomInfo(giftDTO.getRoomId());
//                messageInfo.setRoomName(roomName);
//                MessageBody messageBody = new MessageBody();
//                messageBody.setMessage(JSON.toJSONString(messageInfo));
//                RequestParamVO requestParamVO = new RequestParamVO();
//                requestParamVO.setFromUserId(giftDTO.getUserId().toString());
//                requestParamVO.setMessageType(1L);
//                requestParamVO.setMessageBody(messageBody);
//                Map<String, Object> map = new HashMap<>();
//                map.put("FromUserId", requestParamVO.getFromUserId());
//                map.put("MessageType", requestParamVO.getMessageType());
//                map.put("MessageBody", requestParamVO.getMessageBody());
//                customSender.sendZEGOMessage(map);
//            }
//            // 保存用户送礼日志和主播收礼日志
//            System.out.println("返回礼物数据飘窗");
//            return list;
//        } catch (BusinessException e) {
//            e.printStackTrace();
//            throw new BusinessException(e.getCode(), e.getMessage());
//        } finally {
//            keyLock.unlock("GIFT" + giftDTO.getRoomId().toString());
//        }
    }


    @Override
    @Transactional
    public void sendMessage(GiftDTO giftDTO,
                            BigDecimal giftMultiply,
                            HallGuildForm hallGuildForm,
                            GiftGift giftGift,
                            Long id,
                            Long snowFlakeId,
                            BigDecimal anchorSubtract,
                            Long userId) {
        giftDTO.setFamilyId(hallGuildForm.getHallGuildId());
        giftDTO.setGiftKindId(giftGift.getGiftKindId());
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setGiftDTO(giftDTO);
        messageDTO.setAnchorId(id);
        messageDTO.setSnowFlakeId(snowFlakeId);
        messageDTO.setGiftId(giftGift.getId());
        messageDTO.setUserId(userId);
        messageDTO.setAnchorObtain(anchorSubtract);
        messageDTO.setGiftMultiply(giftMultiply);  // GiftDiamond礼物总值
        // 发送消息
        try {
            customSender.sendMes(messageDTO);
//            AsyncGiftManager.me().execute(AsyncGiftFactory.giftAsynchronous(messageDTO));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int insertGiftBox(GiftGift giftGift) {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        giftGift = giftGiftMapper.selectGiftGiftById(giftGift.getId());
        giftGift.setOperId(user.getUserId());
        giftGift.setOperPerson(user.getNickName());
        giftGift.setDelFlag(0);
        giftGift.setGiftParentId(giftGift.getId());
        giftGift.setId(null);
        giftGift.setGiftKindId(98L);
        int i = giftGiftMapper.insertGiftGift(giftGift);
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return i;
    }



    @Override
    public List<GiftGift> selectAcceptAll(Long userId) {
//        List<GiftGiftForm> giftGiftForms = giftGiftMapper.selectAcceptThree(userId);
        QueryWrapper<GiftGift> giftGiftFormQueryWrapper = new QueryWrapper<>();
        giftGiftFormQueryWrapper.orderByDesc("gift_diamond").last("LIMIT 3");
        List<GiftGift> giftGifts = giftGiftMapper.selectList(giftGiftFormQueryWrapper);
        List<GiftGiftForm> giftUser = giftGiftMapper.selectUserGift(userId);
        if (ObjectUtil.isNotEmpty(giftUser)) {
            for (GiftGift giftGiftForm : giftGifts) {
                for (GiftGiftForm giftForm : giftUser) {
                    if (giftForm.getGiftId().equals(giftGiftForm.getId())) {
                        giftGiftForm.setStatus(1);
                    } else {
                        giftGiftForm.setStatus(0);
                    }
                }
            }
        } else {
            for (GiftGift giftGiftForm : giftGifts) {
                giftGiftForm.setStatus(0);
            }
        }
        return giftGifts;
    }

    @Override
    public Map<String, Integer> getGiftGiftNumber(Long userId) {
        Integer giftGiftNumber = giftGiftMapper.getGiftGiftNumber();
        Integer giftAnchorGift = giftGiftMapper.getAnchorGift(userId);
        Map<String, Integer> stringIntegerHashMap = new HashMap<>();
        stringIntegerHashMap.put("giftGiftNumber", giftGiftNumber);
        stringIntegerHashMap.put("giftAnchorGift", giftAnchorGift);
        return stringIntegerHashMap;
    }


    /**
     * 其他送礼
     *
     * @param giveGift
     * @return
     */
    @Override
    public int giveUserGift(GiveGift giveGift) {
        if (Objects.isNull(giveGift.getUserId())) {
            giveGift.setUserId(SecurityUtils.getUserId());
        }
        MiaoYuAssert.isBoolean(giveGift.getAcceptUserId().equals(giveGift.getUserId()), ResponseCode.RESPONSE_CODE_40038);
        List<GiftGiftForm> collect = null;
        if (giveGift.getGiftKindId().equals(99L)) {        // 查询用户背包中的礼物是否存在，并且判断数量是否足够
            List<GiftGiftForm> giftGiftForms = giftBackpackService.selectUserBack(giveGift.getUserId());
            collect = giftGiftForms.stream().filter(b -> b.getId().equals(giveGift.getGiftId())).collect(Collectors.toList());
            MiaoYuAssert.isNotNull(collect, ResponseCode.RESPONSE_CODE_40036);
        }

        GiftGift giftGift = giftGiftMapper.selectGiftGiftById(giveGift.getGiftId());
        MiaoYuAssert.isNotNull(giftGift, ResponseCode.RESPONSE_CODE_400);
        BigDecimal giftMultiply = giftGift.getGiftDiamond();
        // 日期
        Date nowDate = DateUtils.getNowDate();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(nowDate);
        Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId(); // 订单号
        BigDecimal anchorProportion = null; // 主播抽成
        BigDecimal platformProportion = null; // 平台抽成
        // 计算抽成
        BigDecimal anchorSubtract = null;//主播
        BigDecimal platformSubtract = null; // 平台

        List<GiftAnchorProportion> giftAnchorProportions = giftAnchorProportionService.selectGiftAnchorProportionList(new GiftAnchorProportion());// 所有的抽成比例
        int zero = 0;
        Long guild = giftGiftMapper.getBroadcastMemberGuild(giveGift.getAcceptUserId());
        anchorProportion = giftAnchorProportions.get(0).getProportionPercentage();
        platformProportion = giftAnchorProportions.get(5).getProportionPercentage();

        anchorSubtract = giftMultiply.multiply(anchorProportion); //收礼人收到的得到
        platformSubtract = giftMultiply.multiply(platformProportion); // 平台

        // 判断数量，不等于1就进行计算 (礼物数量相对应的价格)
        if (!giveGift.getNumber().equals(1L)) {
            giftMultiply = giftMultiply.multiply(BigDecimal.valueOf(giveGift.getNumber())); // 用户消费的(对单个主播)
            anchorSubtract = anchorSubtract.multiply(BigDecimal.valueOf(giveGift.getNumber()));// 收礼人收到的
            platformSubtract = platformSubtract.multiply(BigDecimal.valueOf(giveGift.getNumber()));// 平台收到的
        }
        zero = orderService.userToAnchor(giveGift.getUserId(), giftMultiply, giveGift.getAcceptUserId(), guild, null, anchorSubtract, format, snowFlakeId, 0L);
//        zero = giftGift.getGiftKindId().equals(98L) ?
//                orderService.userToAnchor(giveGift.getUserId(), boxPrice, giveGift.getAcceptUserId(), guild, null, anchorSubtract, format, snowFlakeId, 0L) :
//                orderService.userToAnchor(giveGift.getUserId(), giftMultiply, giveGift.getAcceptUserId(), guild,null, anchorSubtract, format, snowFlakeId, 0L);
        MiaoYuAssert.insufficient(zero, ResponseCode.RESPONSE_CODE_40029);
        GiftDTO giftDTO = new GiftDTO();
        giftDTO.setGiftKindId(giftGift.getGiftKindId());
        giftDTO.setGiftId(giftGift.getId());
        giftDTO.setNumber(giveGift.getNumber());
        giftDTO.setState(2L); // 私信送礼
        MessageDTO messageDTO = new MessageDTO();
        messageDTO.setAnchorId(giveGift.getAcceptUserId());
        messageDTO.setGiftDTO(giftDTO);
        messageDTO.setSnowFlakeId(snowFlakeId);
        messageDTO.setUser(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation());
        messageDTO.setUserId(giveGift.getUserId());
        messageDTO.setAnchorObtain(anchorSubtract);
//        if (boxPrice != null) {
//            messageDTO.setGiftMultiply(boxPrice);
//        } else {
//            messageDTO.setGiftMultiply(giftMultiply); // GiftMultiply用户消费的
//        }
//        messageDTO.setGiftUserPrice(boxPrice);
        messageDTO.setGiftMultiply(giftMultiply); // GiftMultiply用户消费的
        messageDTO.setGiftDiamond(giftMultiply);  // GiftDiamond礼物总值
        messageDTO.setGiftGiftForms(collect);
        messageDTO.setPayMethod(giveGift.getPayMethod());
        // 发送消息
        try {
            customSender.sendMsg(messageDTO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        return zero;
    }


    private int boxTuCoin(
            Long payMethod,
            Long userId,
            BigDecimal consume,
            Long anchorid,
            Long familyid,
            Long liveRoomId,
            BigDecimal receive,
            String time,
            Long orderid,
            Long type
            , BigDecimal value
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToAnchorBoxInRoom(userId, consume, anchorid, familyid, liveRoomId, receive, time, orderid, value);
        } else {
            zero = orderService.userToAnchorBoxInRoom(userId, consume, anchorid, familyid, liveRoomId, receive, time, orderid, type, value);
            if (zero < 0) {
                zero = orderService.userCoinToAnchorBoxInRoom(userId, consume, anchorid, familyid, liveRoomId, receive, time, orderid, value);
            }
        }
        return zero;
    }


    private int toOne(Long payMethod,
                      Long userId,
                      BigDecimal giftMultiply,
                      Long id,
                      Long anchorGuildId,
                      Long roomId,
                      BigDecimal anchorSubtract,
                      String format,
                      Long snowFlakeId,
                      Long type,
                      BigDecimal charmNumber
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToAnchor(userId, giftMultiply, id, anchorGuildId, roomId, anchorSubtract, format, snowFlakeId, charmNumber);
        } else {
            zero = orderService.userToAnchor(userId, giftMultiply, id, anchorGuildId, roomId, anchorSubtract, format, snowFlakeId, 0L, charmNumber);
            if (zero < 0) {
                zero = orderService.userCoinToAnchor(userId, giftMultiply, id, anchorGuildId, roomId, anchorSubtract, format, snowFlakeId, charmNumber);
            }
        }
        return zero;
    }


    private int toMoney(Long payMethod,
                        Long userId,
                        BigDecimal giftMultiply,
                        Long id,
                        Long anchorGuildId,
                        BigDecimal anchorSubtract,
                        Long hallId,
                        Long hallGuildId,
                        BigDecimal hallSubtract,
                        Long guildHeadId,
                        Long guildHeadGuildId,
                        BigDecimal guildSubtract,
                        Long roomId,
                        Long snowFlakeId,
                        BigDecimal charmNumber
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToMany(
                    userId,
                    giftMultiply,

                    id,
                    anchorGuildId,
                    anchorSubtract,

                    hallId,
                    hallGuildId,
                    hallSubtract,

                    guildHeadId,
                    guildHeadGuildId,
                    guildSubtract,

                    roomId,
                    snowFlakeId,
                    charmNumber);
        } else {
            zero = orderService.userToMany(
                    userId,
                    giftMultiply,

                    id,
                    anchorGuildId,
                    anchorSubtract,

                    hallId,
                    hallGuildId,
                    hallSubtract,

                    guildHeadId,
                    guildHeadGuildId,
                    guildSubtract,

                    roomId,
                    snowFlakeId,
                    charmNumber);
            if (zero < 0) {
                zero = orderService.userCoinToMany(
                        userId,
                        giftMultiply,

                        id,
                        anchorGuildId,
                        anchorSubtract,

                        hallId,
                        hallGuildId,
                        hallSubtract,

                        guildHeadId,
                        guildHeadGuildId,
                        guildSubtract,

                        roomId,
                        snowFlakeId,
                        charmNumber);
            }
        }
        return zero;
    }

    private int boxTuCoinThree(
            Long payMethod,
            Long userid, //用户id
            BigDecimal userConsume, //用户消费

            Long anchorId, //主播
            Long anchorGuildId, //主播公会
            BigDecimal anchorReceive, //主播所得

            Long masterId, //厅主
            Long masterGuildId, //厅主公会
            BigDecimal masterReceive, //厅主所得

            Long leaderId, //公会长
            Long leaderGuildId, //公会
            BigDecimal leaderReceive, //工会长所得

            Long liveRoomId, //直播间id
            Long orderid //外部业务订单号
            , BigDecimal value
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToManyBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, leaderId, leaderGuildId, leaderReceive, liveRoomId, orderid, value);
        } else {
            zero = orderService.userToManyBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, leaderId, leaderGuildId, leaderReceive, liveRoomId, orderid, value);
            if (zero < 0) {
                zero = orderService.userCoinToManyBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, leaderId, leaderGuildId, leaderReceive, liveRoomId, orderid, value);
            }
        }
        return zero;
    }


    private int userToTwo(Long payMethod,
                          Long userId,
                          BigDecimal giftMultiply,

                          Long id,
                          Long anchorGuildId,
                          BigDecimal anchorSubtract,

                          Long hallId,
                          Long hallGuildId,
                          BigDecimal hallSubtract,

                          Long roomId,
                          Long snowFlakeId,

                          BigDecimal charmNumber
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToTwo(
                    userId,
                    giftMultiply,

                    id,
                    anchorGuildId,
                    anchorSubtract,

                    hallId,
                    hallGuildId,
                    hallSubtract,

                    roomId,
                    snowFlakeId,
                    charmNumber);
        } else {
            zero = orderService.userToTwo(
                    userId,
                    giftMultiply,

                    id,
                    anchorGuildId,
                    anchorSubtract,

                    hallId,
                    hallGuildId,
                    hallSubtract,

                    roomId,
                    snowFlakeId,
                    charmNumber);
            if (zero < 0) {
                zero = orderService.userCoinToTwo(
                        userId,
                        giftMultiply,

                        id,
                        anchorGuildId,
                        anchorSubtract,

                        hallId,
                        hallGuildId,
                        hallSubtract,


                        roomId,
                        snowFlakeId,
                        charmNumber);
            }
        }
        return zero;
    }

    private int boxTuCoinTwo(
            Long payMethod,
            Long userid, //用户id
            BigDecimal userConsume, //用户消费

            Long anchorId, //主播
            Long anchorGuildId, //主播公会
            BigDecimal anchorReceive, //主播所得

            Long masterId, //厅主
            Long masterGuildId, //厅主公会
            BigDecimal masterReceive, //厅主所得

            Long liveRoomId, //直播间id
            Long orderid //外部业务订单号
            , BigDecimal value
    ) {
        int zero;
        if (payMethod.intValue() == BaseConstans.CONSTANT_ZERO) {
            zero = orderService.userCoinToTwoBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, liveRoomId, orderid, value);
        } else {
            zero = orderService.userToTwoBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, liveRoomId, orderid, value);
            if (zero < 0) {
                zero = orderService.userCoinToTwoBoxInRoom(userid, userConsume, anchorId, anchorGuildId, anchorReceive, masterId, masterGuildId, masterReceive, liveRoomId, orderid, value);
            }
        }
        return zero;
    }

    @Override
    public List<GiftGift> getGiftList() {
        GiftGift giftGift = new GiftGift();
        giftGift.setGiftKindId(1L);
        List<GiftGift> giftGifts = giftGiftMapper.selectGiftGiftList(giftGift);
        return giftGifts;
    }

    @Override
    public List<GiftForm> getIncome() {
        Long userId = SecurityUtils.getUserId();
        List<GiftForm> list = giftGiftMapper.selectIcome(userId);
        list.stream().forEach(l -> {
            l.setAnchorNickName(giftGiftMapper.findAnchorName(l.getUserId()));
        });
        return list;
    }

    @Override
    public List<GiftForm> getExpenditure() {
        Long userId = SecurityUtils.getUserId();
        List<GiftForm> list = giftGiftMapper.selectExpenditure(userId);
        list.stream().forEach(l -> {
            l.setAnchorNickName(giftGiftMapper.findAnchorName(l.getAnchorId()));
        });
        return list;
    }

    @Override
    public List<ContributeForm> getContributionList(Long deButLogId) {
        HashOperations hashOperations = redisTemplate.opsForHash();
        List<ContributeForm> contributionList;
        contributionList = (List<ContributeForm>) hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + deButLogId.toString(), BaseConstans.BaseGift.GIFT_REDIS_CONTRIBUTION);
        if (Objects.isNull(contributionList)) {
            contributionList = new ArrayList<>();
        }
        return contributionList;
    }

    @Override
    public List<ContributeForm> getCharmList(Long deButLogId) {
        HashOperations hashOperations = redisTemplate.opsForHash();
        List<ContributeForm> contributionList;
        contributionList = (List<ContributeForm>) hashOperations.get(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + deButLogId.toString(), BaseConstans.BaseGift.GIFT_REDIS_CHARM);
        if (Objects.isNull(contributionList)) {
            contributionList = new ArrayList<>();
        }
        return contributionList;
    }


    @Override
    public Map<String, Object> giftWall(Long userId) {
        Map<String, Object> map = new HashMap<>();
//        map.put("total", 0L);
        // 礼物列表
        List<GiftGift> giftGifts = giftGiftMapper.selectGiftList();
        giftGifts.stream().forEach(g -> {
            GiftGiftForm giftGiftForm = new GiftGiftForm();
            giftGiftForm.setId(g.getId());
            giftGiftForm.setGiftName(g.getGiftName());
            giftGiftForm.setGiftGrayPicture(g.getGiftGrayPicture());
            giftGiftForm.setGiftLittlePicture(g.getGiftLittlePicture());
            giftGiftForm.setGiftNumber(0L);
            map.put(g.getId().toString(), giftGiftForm);
        });
        // 收到的礼物列表
        List<GiftGiftForm> list = giftGiftMapper.selectAcceptAll(userId);
        list.stream().forEach(l -> {
            GiftGiftForm giftGiftForm = null;
            giftGiftForm = (GiftGiftForm) map.get(l.getId().toString());
            if (l.getGiftKindId().equals(98L)) {
                GiftGift giftGift1 = giftGiftMapper.selectGiftGiftById(l.getId());
                if (giftGift1.getGiftParentId().intValue() != BaseConstans.CONSTANT_ZERO) {
                    giftGiftForm = (GiftGiftForm) map.get(giftGift1.getGiftParentId().toString());
                }
            }
//            Long o = (Long) map.get("total");
//            map.put("total", o + l.getGiftNumber());
            if (Objects.nonNull(giftGiftForm)) {
                giftGiftForm.setGiftNumber(giftGiftForm.getGiftNumber() + l.getGiftNumber());
                map.put(giftGiftForm.getId().toString(), giftGiftForm);
            }
        });
        return map;
    }

    @Override
    public TemporaryList selectChram(Long id, Long debutLogId) {
        return giftGiftMapper.selectChram(id, debutLogId);
    }

    @Override
    public List<GiftGiftForm> boxGive(BoxGiftFrom boxGiftFrom) {
        // 用户扣款 主播增加
//        return addGiftToAchor(new GiftDTO(null, boxGiftFrom.getRoomId(), boxGiftFrom.getAnchorIds(), boxGiftFrom.getGiftId(), 98L, boxGiftFrom.getDebutLogId(), 1L, boxGiftFrom.getPayMethod(), boxGiftFrom.getUserId(), boxGiftFrom.getRoomType(), boxGiftFrom.getState()), boxGiftFrom.getBoxPrice(), boxGiftFrom.getGiftPrice(), boxGiftFrom.getBoxName());
        return null;
    }

    @Override
    public int cleanUpCharm(GiftDTO giftDTO) {
        keyLock.lock("GIFT" + giftDTO.getRoomId());
//        keyLock.lock();
        try {
            // 取出redis的值
//        Boolean delete = redisTemplate.delete(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + debutLogId.toString());
//        MiaoYuAssert.isBoolean(!delete,ResponseCode.RESPONSE_CODE_500);
            Long delete = 0L;
            if (giftDTO.getAnchorIds().size() > 1) {
                Boolean delete1 = redisTemplate.delete(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString());
                if (delete1) return 1;
            } else {
                for (Long l : giftDTO.getAnchorIds()) {
                    delete = redisTemplate.opsForHash().delete(BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD + giftDTO.getDebutLogId().toString(), l.toString());
                }
            }
            // 清空redis
            return delete.intValue();
        } finally {
            keyLock.unlock("GIFT" + giftDTO.getRoomId());
//            keyLock.unlock();
        }
    }


    /**
     * 获取用户收入记录
     *
     * @return
     */

    @Override
    public List<OverLiveDTO> statistics(Long deButLogId) {
        List<OverLiveDTO> overLiveDTOS = giftGiftMapper.selectStatistics(deButLogId);
        overLiveDTOS.stream().forEach(o -> {
            OverLiveDTO overLiveDTO = giftGiftMapper.selectUserName(o.getUserId());
            o.setUserName(overLiveDTO.getUserName());
            o.setUserAvatar(overLiveDTO.getUserAvatar());
        });
        return giftGiftMapper.selectStatistics(deButLogId);
    }


    @Data
    public class MessageInfo {
        private String userName;
        private String roomId;
        private String roomName;
        private String img;
        private Integer type; // 0 礼物
        private String giftName;
        private Integer number;
    }

}
