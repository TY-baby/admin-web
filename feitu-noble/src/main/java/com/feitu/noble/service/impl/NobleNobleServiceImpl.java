package com.feitu.noble.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.common.utils.zego.message.RequestParamVO;
import com.feitu.money.service.OrderService;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.NobleNoble;
import com.feitu.noble.domain.NoblePurchase;
import com.feitu.noble.domain.form.Attire;
import com.feitu.noble.mapper.NobleNobleMapper;
import com.feitu.noble.rabbitmq.NobleCustomSender;
import com.feitu.noble.service.INobleMyPurchaseService;
import com.feitu.noble.service.INobleNobleService;
import com.feitu.noble.service.INoblePurchaseService;
import com.feitu.system.service.SysUserInformationService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 贵族Service业务层处理
 *
 * @author feitu
 * @date 2023-11-03
 */
@Service
public class NobleNobleServiceImpl extends ServiceImpl<NobleNobleMapper, NobleNoble> implements INobleNobleService {
    @Autowired
    private NobleNobleMapper nobleNobleMapper;
    @Autowired
    private OrderService orderService;
    @Autowired
    private SysUserInformationService sysUserInformationService;
    @Autowired
    private NobleCustomSender nobleCustomSender;
    @Autowired
    private INobleMyPurchaseService nobleMyPurchaseService;
    @Autowired
    private INoblePurchaseService noblePurchaseService;

//    @Autowired
//    private IAttireShopService attireShopService;
//    @Autowired
//    private IAttireMyattireService attireMyattireService;

    /**
     * 查询贵族
     *
     * @param nobleId 贵族主键
     * @return 贵族
     */
    @Override
    public NobleNoble selectNobleNobleByNobleId(Long nobleId) {
        return nobleNobleMapper.selectNobleNobleByNobleId(nobleId);
    }

    /**
     * 查询贵族列表
     *
     * @param nobleNoble 贵族
     * @return 贵族
     */
    @Override
    public List<NobleNoble> selectNobleNobleList(NobleNoble nobleNoble) {
        return nobleNobleMapper.selectNobleNobleList(nobleNoble);
    }

    /**
     * 新增贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    @Override
    public int insertNobleNoble(NobleNoble nobleNoble) {
        return nobleNobleMapper.insertNobleNoble(nobleNoble);
    }

    /**
     * 修改贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    @Override
    @Transactional
    public int updateNobleNoble(NobleNoble nobleNoble) {
        NobleNoble nobleNoble1 = nobleNobleMapper.selectNobleNobleByNobleId(nobleNoble.getNobleId());
        String[] split = nobleNoble1.getNobleAttireShopId().split(",");
        List<String> list = new ArrayList<>();
        list.add(nobleNoble.getNobleBubble());
        list.add(nobleNoble.getNobleMount());
        list.add(nobleNoble.getNobleHead());
        list.add(nobleNoble.getSoundWave());
//        //优化
//        List<AttireShop> updateShops = new ArrayList<>();
//        for (int i = 0; i < split.length; i++) {
//            AttireShop attireShop = new AttireShop();
//            attireShop.setId(Long.parseLong(split[i]));
//            attireShop.setShopImg(list.get(i));
//            attireShop.setUpdatedTime(new Date());
//            updateShops.add(attireShop);
//        }
//        attireShopService.updateBatchById(updateShops);
        for (int i = 0; i < split.length; i++) {
            nobleNobleMapper.updateAttire(Long.parseLong(split[i]), list.get(i));
        }
        return nobleNobleMapper.updateNobleNoble(nobleNoble);
    }

    /**
     * 批量删除贵族
     *
     * @param nobleIds 需要删除的贵族主键
     * @return 结果
     */
    @Override
    public int deleteNobleNobleByNobleIds(Long[] nobleIds) {
        return nobleNobleMapper.deleteNobleNobleByNobleIds(nobleIds);
    }

    /**
     * 删除贵族信息
     *
     * @param nobleId 贵族主键
     * @return 结果
     */
    @Override
    public int deleteNobleNobleByNobleId(Long nobleId) {
        return nobleNobleMapper.deleteNobleNobleByNobleId(nobleId);
    }

    /**
     * 购买贵族(app)
     *
     * @return
     */
    @Override
    @Transactional
    public int purchaseNoble(Long nobleId) {
        Long userId = SecurityUtils.getUserId();
        // 不允许用户购买等级低的
        NobleMyPurchase nobleMyPurchase1 = nobleMyPurchaseService.selectNobleMyPurchase(userId, 0, 0);
        MiaoYuAssert.isBoolean(Objects.nonNull(nobleMyPurchase1) && nobleId.longValue() + 1 < nobleMyPurchase1.getNobleId().longValue(), ResponseCode.RESPONSE_CODE_40040);
        NobleNoble nobleNoble = nobleNobleMapper.selectNobleNobleByNobleId(nobleId + 1);
        Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
        Date nowDate = DateUtils.getNowDate();
        //扣钻
        int deduct = deduct(userId, nobleNoble.getNoblePrice(), snowFlakeId, nowDate);
        MiaoYuAssert.updateSuccess(deduct, ResponseCode.RESPONSE_CODE_40029);
        // 更新info
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        sysUserInformation.setId(userId);
        sysUserInformation.setNobleId(nobleNoble.getNobleId().toString());
        sysUserInformation.setDressUp(nobleNoble.getNobleHead());
        // 将贵族相关的图片存入其中
        if (Objects.isNull(sysUserInformation.getAttire()) || sysUserInformation.getAttire().equals("")) {
            sysUserInformation.setAttire(null);
        }
        Attire jsonObject = JSON.parseObject(sysUserInformation.getAttire(), Attire.class);
        if (Objects.isNull(jsonObject)) {
            jsonObject = new Attire();
        }
        if (Objects.nonNull(nobleNoble.getNobleMount())) {
            String[] split = nobleNoble.getNobleMount().split(",");
            int dotIndex = split[0].lastIndexOf(".");
            if (dotIndex != -1 && dotIndex < split[0].length()) {
                String suffix = split[0].substring(dotIndex + 1); // 从点号之后开始截取到字符串结尾
                System.out.println("文件后缀为：" + suffix);
                if (suffix.equals("png")) {
                    nobleNoble.setNobleMount(split[1]);
                } else {
                    nobleNoble.setNobleMount(split[0]);
                }
            }
            jsonObject.setMount(nobleNoble.getNobleMount());
        }
        if (Objects.nonNull(nobleNoble.getNobleBubble())) {
            jsonObject.setBubble(nobleNoble.getNobleBubble());
        }
        if (Objects.nonNull(nobleNoble.getNobleMobilization())) {
            jsonObject.setMobilization(nobleNoble.getNobleMobilization());
        }
        if (Objects.nonNull(nobleNoble.getNobleHead())) {
            jsonObject.setHeadwear(nobleNoble.getNobleHead());
        }
        if (Objects.nonNull(nobleNoble.getSoundWave())) {
            jsonObject.setSoundWave(nobleNoble.getSoundWave());
        }
        sysUserInformation.setAttire(JSON.toJSONString(jsonObject));
        sysUserInformationService.increaseWealthValue(userId,nobleNoble.getNoblePrice().longValue()); //财富等级
        boolean b = sysUserInformationService.updateDressUp(sysUserInformation);
        MiaoYuAssert.isBoolean(!b, ResponseCode.RESPONSE_CODE_400);
        NobleMyPurchase nobleMyPurchase = userInfo(userId, nobleNoble, nowDate);
        // 贵族飘屏
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setImg(nobleNoble.getNobleMedal());
        messageInfo.setUserName(sysUserInformation.getNickName());
        messageInfo.setType(BaseConstans.CONSTANT_ONE);
        messageInfo.setGiftName(nobleNoble.getNobleName());
        MessageBody messageBody = new MessageBody();
        messageBody.setMessage(com.alibaba.fastjson.JSON.toJSONString(messageInfo));
        RequestParamVO requestParamVO = new RequestParamVO();
        requestParamVO.setFromUserId(sysUserInformation.getId().toString());
        requestParamVO.setMessageType(1L);
        requestParamVO.setMessageBody(messageBody);
        HashMap<String, Object> map = new HashMap<>();
        map.put("FromUserId", requestParamVO.getFromUserId());
        map.put("MessageType", requestParamVO.getMessageType());
        map.put("MessageBody", requestParamVO.getMessageBody());
//            customSender.sendZEGOMessage(messageBody1);
//        rest.requestPost(ZIM, ActionEnum.SENDMESSAGETOALLUSERS, map);


        // 将装饰写入背包
        NobleNoble nobleNoble1 = nobleNobleMapper.selectNobleNobleByNobleId(nobleId + 1);
        String[] split = nobleNoble1.getNobleAttireShopId().split(",");
//        AttireMyattire attireMyattire1 = new AttireMyattire();
//        attireMyattire1.setUserId(userId);
//        attireMyattire1.setStatus(0);
//        attireMyattire1.setIsDelete(1);
//        nobleNobleMapper.updateMyAttire(attireMyattire1);

//        //优化
//        List<AttireMyattire> list = attireMyattireService.list(Wrappers.<AttireMyattire>lambdaQuery().eq(AttireMyattire::getUserId, sysUserInformation.getId()).in(AttireMyattire::getShopId, Arrays.asList(split)));
//        Map<Long, List<AttireMyattire>> shopIdMap = new HashMap<>();
//        Map<String,Integer> myAttireCountMap = new HashMap<>();
//        list.forEach( f -> shopIdMap.computeIfAbsent(f.getShopId(),v -> new ArrayList<>()).add(f));
//        for (int i = 0; i < split.length; i++) {
//            List<AttireMyattire> attireMyattires = shopIdMap.getOrDefault(Long.valueOf(split[i]),new ArrayList<>());
//            myAttireCountMap.put(split[i],attireMyattires.size());
//        }
//        List<AttireShop> attireShops = attireShopService.listByIds(Arrays.asList(split));
//        Map<String, Long> categoryMap = attireShops.stream().collect(Collectors.toMap(f -> String.valueOf(f.getId()), AttireShop::getCategoryId, (k1, k2) -> k1));
//        List<AttireMyattire> inserts = new ArrayList<>();
//        List<AttireMyattire> updates = new ArrayList<>();
//        for (int i = 0; i < split.length; i++) {
//            int number = myAttireCountMap.get(split[i]);
//            Long categoryId = categoryMap.get(split[i]);
//            AttireMyattire attireMyattire = new AttireMyattire();
//            attireMyattire.setUserId(sysUserInformation.getId());
//            attireMyattire.setShopId(Long.valueOf(split[i]));
//            attireMyattire.setCategoryId(categoryId);
//            attireMyattire.setCreatedTime(nowDate);
//            attireMyattire.setUpdatedTime(null);
//            attireMyattire.setExpireTime(nobleMyPurchase.getExpirationTime());
//            attireMyattire.setIsDelete(1);
//            attireMyattire.setStatus(0);
//            if (number <= BaseConstans.CONSTANT_ZERO){
//                inserts.add(attireMyattire);
//                continue;
//            }
//            updates.add(attireMyattire);
//        }
//        attireMyattireService.saveBatch(inserts);
//        attireMyattireService.updateBatchByUserIdAndShopId(updates);
//        //结束优化

        for (int i = 0; i < split.length; i++) {
            int number = nobleNobleMapper.selectMyAttire(split[i], sysUserInformation.getId());
            Long categoryId = nobleNobleMapper.selectAttire(split[i]);
            AttireMyattire attireMyattire = new AttireMyattire();
            attireMyattire.setUserId(sysUserInformation.getId());
            attireMyattire.setShopId(Long.valueOf(split[i]));
            attireMyattire.setCategoryId(categoryId);
            attireMyattire.setCreatedTime(nowDate);
            attireMyattire.setUpdatedTime(null);
            attireMyattire.setExpireTime(nobleMyPurchase.getExpirationTime());
            attireMyattire.setIsDelete(1);
            attireMyattire.setStatus(0);
            int zero = number <= BaseConstans.CONSTANT_ZERO ? nobleNobleMapper.insertMyAttire(attireMyattire) : nobleNobleMapper.updateMyAttire(attireMyattire);
        }
        Attire attire = JSON.parseObject(sysUserInformation.getAttire(), Attire.class);
        // 查询出装扮,更改为使用
        List<AttireMyattire> myattires = nobleNobleMapper.getMyAttire(sysUserInformation.getId());
        myattires = myattires.subList(myattires.size() - 4, myattires.size());
        cancellation(sysUserInformation.getId()); //清除
        nobleNobleMapper.updateMyAttireStatus(myattires);
        // 写日志
        int i = noblePurchaseService.insertNoblePurchase(new NoblePurchase(SnowFlakeUtil.getSnowFlakeId(), userId, nobleId+1, nowDate, nobleNoble.getNoblePrice()));
        MiaoYuAssert.isZero(i, ResponseCode.RESPONSE_CODE_404);
        //发送消息
        try {
            Date date = new Date();
//            long timeMill = 1 * 60 * 1000;
//            Date date1 = new Date(date.getTime() + timeMill);
            Long timeMill = nobleMyPurchase.getExpirationTime().getTime() - date.getTime() - BaseConstans.THREE_DAY;
//            nobleMyPurchase.setExpirationTime(date1);
            if (Objects.isNull(nobleMyPurchase1)) {
                nobleCustomSender.sendMsg(nobleMyPurchase, timeMill);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        nobleCustomSender.sendZEGOMessage(map);
        return 1;
    }
    public void cancellation(Long userId) {
        // 根据用户id修改用户所有装扮状态
        try {
            int i = nobleNobleMapper.updateMyattireStatus(userId);
            if (i == 0) {
                MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_500);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    /**
     * app展示(单个，主页展示)
     *
     * @return
     */
    @Override
    public Map<Integer, NobleMyPurchase> userNoble(Long userId) {
        Map<Integer, NobleMyPurchase> integerNobleMyPurchaseHashMap = new HashMap<>();
        NobleMyPurchase nobleMyPurchase = nobleMyPurchaseService.selectNobleMyPurchase(userId, 0, 0);
        if (Objects.isNull(nobleMyPurchase)) {
            integerNobleMyPurchaseHashMap.put(0, nobleMyPurchase);
        } else {
            integerNobleMyPurchaseHashMap.put(1, nobleMyPurchase);
        }
        return integerNobleMyPurchaseHashMap;
    }

    /**
     * 贵族列表list
     *
     * @return
     */
    @Override
    public List<NobleNoble> getNobleList() {
        return nobleNobleMapper.getNobleList();
    }

    /**
     * \* @return com.feitu.common.core.domain.AjaxResult
     * \* @Date 2023/12/22 11:43
     * \* @Author Predator
     * \* @Description
     * \*  获取自己贵族特效
     **/
    @Override
    public NobleNoble getNode() {
        Long userId = SecurityUtils.getUserId();
        NobleMyPurchase nobleMyPurchase = nobleMyPurchaseService.selectNobleMyPurchase(userId, 0, 0);
        if (Objects.nonNull(nobleMyPurchase)) {
            return nobleNobleMapper.getById(nobleMyPurchase.getNobleId());
        }
        return null;
    }


    /**
     * 扣款
     *
     * @param userId
     * @param price
     * @param orderId
     * @param date
     */
    private int deduct(Long userId, BigDecimal price, Long orderId, Date date) {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        int i = orderService.minusDiamond(userId, price, BaseConstans.BaseNoble.NOBLE_NOBLE_TYPE, orderId.toString(), null, format, 0L);
        MiaoYuAssert.isZero(i, ResponseCode.RESPONSE_CODE_40033);
        return i;
    }

    /**
     * 查询用户是否有此装扮（查询用户当前的贵族 1 是否拥有贵族 2 贵族的等级，降级还是升级 ）
     *
     * @param userId
     * @param nobleNoble
     */
    private NobleMyPurchase userInfo(Long userId, NobleNoble nobleNoble, Date date) {
        NobleMyPurchase nobleMyPurchase = nobleMyPurchaseService.selectNobleMyPurchase(userId, 0, 0); // 查出当前用户正在使用的贵族
        List<NobleMyPurchase> nobleMyPurchases = nobleMyPurchaseService.selectNobleMyPurchaseFindIds(userId); // 当前用户所有的贵族信息
        NobleMyPurchase nobleMyPurchase1 = new NobleMyPurchase();
        nobleMyPurchase1.setNobleUserId(userId);  //用户id
        nobleMyPurchase1.setNobleId(nobleNoble.getNobleId());
        Date time = null;
        NobleMyPurchase nobleMyPurchase3 = new NobleMyPurchase();
        nobleMyPurchase3.setUseStatus(1);
        nobleMyPurchase3.setNobleUserId(userId);
        nobleMyPurchase3.setIsDelete(0);
        List<NobleMyPurchase> collect = nobleMyPurchases.stream().filter(n -> n.getNobleId().equals(nobleNoble.getNobleId())).collect(Collectors.toList());
        List<NobleMyPurchase> collect1 = collect.stream().filter(n -> n.getNobleId() == nobleNoble.getNobleId() && n.getNobleUserId().equals(userId)).collect(Collectors.toList());
        // 过滤出正在使用的，修改它的状态
        List<NobleMyPurchase> collect2 = nobleMyPurchases.stream().filter(n -> n.getUseStatus() == BaseConstans.CONSTANT_ZERO).collect(Collectors.toList());
        if (Objects.nonNull(nobleMyPurchase)) { // 有正在使用的，就判断是否为升级
            if (nobleMyPurchase.getNobleId().longValue() < nobleNoble.getNobleId().longValue()) { // 正在使用的贵族id小于购买的id
                // 进行升级
                // 判断用户之前是否购买过现在要购买的贵族
                if (collect.size() == 0) { // 没有买过 ，插入，之前有的贵族进行暂停使用，等待现在购买的贵族到期后继续使用
                    nobleMyPurchaseService.updateNobleMyPurchaseList(userId, null);
                    int i = nobleMyPurchaseService.updateByUserId(nobleMyPurchase3);
//                    Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
//                    nobleMyPurchase1.setId(snowFlakeId);
                    nobleMyPurchase1.setExpirationTime(expire(date, BaseConstans.BaseNoble.NOBLE_LIFESPAN));
                    nobleMyPurchase1.setIsDelete(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                    nobleMyPurchase1.setUseStatus(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                    nobleMyPurchaseService.insertNobleMyPurchase(nobleMyPurchase1);
                    return nobleMyPurchase1;
                } else { // 买过，更新 之前有的贵族进行暂停使用，等待现在购买的贵族到期后继续使用
                    NobleMyPurchase nobleMyPurchase4 = collect2.get(BaseConstans.CONSTANT_ZERO);
                    nobleMyPurchase4.setUseStatus(BaseConstans.BaseNoble.NOBLE_NOBLE_IS_DELETE);
                    nobleMyPurchase4.setIsDelete(BaseConstans.CONSTANT_ZERO);
                    nobleMyPurchaseService.updateNobleMyPurchase(nobleMyPurchase4);
                    int i = nobleMyPurchaseService.updateByUserId(nobleMyPurchase3); // 更新时间
                    NobleMyPurchase nobleMyPurchase2 = collect1.get(BaseConstans.CONSTANT_ZERO); //已存在，且要更新的
                    nobleMyPurchase2.setExpirationTime(expire(date, BaseConstans.BaseNoble.NOBLE_LIFESPAN));
                    nobleMyPurchase2.setIsDelete(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                    nobleMyPurchase2.setUseStatus(BaseConstans.CONSTANT_ZERO);
                    nobleMyPurchaseService.updateNobleMyPurchase(nobleMyPurchase2);
                    return nobleMyPurchase2;
                }
            }
            if (nobleMyPurchase.getNobleId().equals(nobleNoble.getNobleId())) {
                // 购买的贵族与正在使用的贵族相同 续费
                int i = nobleMyPurchaseService.updateByUserId(nobleMyPurchase3);
                Date expire = expire(nobleMyPurchase.getExpirationTime(), BaseConstans.BaseNoble.NOBLE_LIFESPAN);
                nobleMyPurchase.setExpirationTime(expire);
                nobleMyPurchaseService.updateNobleMyPurchase(nobleMyPurchase);
            }
        } else {
            // 判断用户之前是否购买过贵族
            if (collect.size() == 0) { // 没有买过 ，插入
//                nobleMyPurchase1.setId(SnowFlakeUtil.getSnowFlakeId());
                nobleMyPurchase1.setExpirationTime(expire(date, BaseConstans.BaseNoble.NOBLE_LIFESPAN));
                nobleMyPurchase1.setIsDelete(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                nobleMyPurchase1.setUseStatus(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                nobleMyPurchaseService.insertNobleMyPurchase(nobleMyPurchase1);
                return nobleMyPurchase1;
            } else { // 买过，更新
                NobleMyPurchase nobleMyPurchase2 = collect.get(0);
                nobleMyPurchase2.setExpirationTime(expire(date, BaseConstans.BaseNoble.NOBLE_LIFESPAN));
                nobleMyPurchase2.setIsDelete(BaseConstans.BaseNoble.NOBLE_NOBLE_NOT_DELETE);
                nobleMyPurchase2.setUseStatus(0);
                nobleMyPurchaseService.updateNobleMyPurchase(nobleMyPurchase2);
                return nobleMyPurchase2;
            }
        }
        return nobleMyPurchase;
    }

    /**
     * 处理有效期叠加业务
     *
     * @param residueTime 之前存在的装扮有效期日期
     * @param lifespan    新增加的时间
     */
    private Date expire(Date residueTime, String lifespan) {
        if (residueTime == null) {
            return null;
        }
        Calendar rightNow = Calendar.getInstance();
        rightNow.setTime(residueTime);
        rightNow.add(Calendar.DAY_OF_YEAR, Integer.parseInt(lifespan)); // 增加30分钟
//        rightNow.add(Calendar.MINUTE,Integer.parseInt(lifespan)); // 增加1分钟
        System.out.println(rightNow.getTime());
        return rightNow.getTime();
    }

    @Override
    public NobleNoble getNoble() {
        return nobleNobleMapper.getNoble(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getNobleId());
    }

    @Data
    public class MessageInfo {
        private String userName;
        private String roomId;
        private String roomName;
        private String img;
        private Integer type; // 0 礼物
        private String giftName;
    }

}
