package com.feitu.titivate.service.impl;

import com.feitu.common.constant.AttireConstants;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.titivate.domain.AttirePurchase;
import com.feitu.titivate.domain.AttireShop;
import com.feitu.titivate.domain.dto.GiveAttireShopDTO;
import com.feitu.titivate.mapper.AttireMyattireMapper;
import com.feitu.titivate.mapper.AttirePurchaseMapper;
import com.feitu.titivate.mapper.AttireShopMapper;
import com.feitu.titivate.rabbitmq.TitivateCustomSender;
import com.feitu.titivate.service.IAttireMyattireService;
import com.feitu.titivate.service.IAttireShopService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * 装扮列Service业务层处理
 *
 * @author feitu
 * @date 2023-10-12
 */
@Service
public class AttireShopServiceImpl implements IAttireShopService {
    @Autowired
    private AttireShopMapper attireShopMapper;

    @Autowired
    private AttirePurchaseMapper attirePurchaseMapper;

    @Autowired
    private IAttireMyattireService attireMyattireService;

    @Autowired
    private AttireMyattireMapper attireMyattireMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    // 接收者消费消息
    @Autowired
    private TitivateCustomSender customSender;
    @Autowired
    private OrderService orderService;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    private Logger logger = LoggerFactory.getLogger(AttireShopServiceImpl.class);

    /**
     * 查询装扮列
     *
     * @param id 装扮列主键
     * @return 装扮列
     */
    @Override
    public AttireShop selectAttireShopById(Long id) {
        return attireShopMapper.selectAttireShopById(id);
    }

    /**
     * 查询装扮列列表
     *
     * @param attireShop 装扮列表
     * @return 装扮列表
     */
    @Override
    public List<AttireShop> selectAttireShopList(AttireShop attireShop) {
        attireShop.setShopPrice(null);
        List<AttireShop> attireShops = attireShopMapper.selectAttireShopList(attireShop);
//        System.out.println(attireShops);
        return attireShops;
    }

    /**
     * 新增装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    @Override
    public int insertAttireShop(AttireShop attireShop) {
        attireShop.setShopStatus(1);
        attireShop.setCreatedTime(new Date());
        return attireShopMapper.insertAttireShop(attireShop);
    }

    /**
     * 修改装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    @Override
    public int updateAttireShop(AttireShop attireShop) {
        attireShop.setUpdatedTime(new Date());
        // 修改装饰，同步更新到用户中

        return attireShopMapper.updateAttireShop(attireShop);
    }

    /**
     * 批量删除装扮列
     *
     * @param ids 需要删除的装扮列主键
     * @return 结果
     */
    @Override
    public int deleteAttireShopByIds(Long[] ids) {
        return attireShopMapper.deleteAttireShopByIds(ids);
    }

    /**
     * 删除装扮列信息
     *
     * @param id 装扮列主键
     * @return 结果
     */
    @Override
    public int deleteAttireShopById(Long id) {
        return attireShopMapper.deleteAttireShopById(id);
    }

    @Override
    public List<AttireShop> getShopList() {
        return attireShopMapper.getShopList();
    }

    @Override
    @Transactional
    public String handleGrounding(List<Long> ids) {
        MiaoYuAssert.isNotNull(ids, ResponseCode.RESPONSE_CODE_40014);
        List<AttireShop> shopList = attireShopMapper.selectBatchIds(ids);
        shopList = shopList.stream().filter(s -> s.getShopStatus() == AttireConstants.ATTIRE_STATE_ONALE_ONSALE || s.getShopStatus() == 4).collect(Collectors.toList());
        // 判断shopList中是否存在null
        MiaoYuAssert.isNotNull(shopList, ResponseCode.RESPONSE_CODE_40015);
        // 需要返回的提示信息
        String msg = "当前操作总条数%s条,成功%s条,失败%s条";
        msg = String.format(msg, ids.size(), shopList.size(), ids.size() - shopList.size());

        //更改状态
        ids = shopList.stream().map(s -> s.getId()).collect(Collectors.toList());
        attireShopMapper.batchUpdate(ids, BaseConstans.ShopState.SHOP_STATE_ONSALE);
        // 保存日志
//        String info = "%s 在 %s 上架了 %s";
//        info = String.format(info, SecurityUtils.getUsername(), new Date(), shopList);
//        logger.info("slf4j print info msg:{}", info);


//        shopList.forEach(s->redisTemplate.opsForList().rightPush(AttireConstants.ATTIRE_SHOP_LIST_KEY+s.getId().toString(),s));
        // 将数据放入redis中,采用hash 已上架的
        redisTemplate.boundHashOps(AttireConstants.ATTIRE_SHOP_LIST_KEY).putAll(shopList.stream().collect(Collectors.toMap(attireShop -> attireShop.getId().toString(), Function.identity(), (key1, key2) -> key2)));
        return msg;
    }

    @Override
    public String undercarriage(List<Long> ids) {
        // 下架
//        ids.forEach(i -> redisTemplate.opsForHash().delete(AttireConstants.ATTIRE_SHOP_LIST_KEY, i.toString()));
        // 更改状态
        int i = attireShopMapper.batchUpdate(ids, BaseConstans.ShopState.SHOP_STATE_OFFSALE);
        // 需要返回的提示信息
        String msg = "当前操作总条数%s条,成功%s条,失败%s条";
        msg = String.format(msg, ids.size(), i, ids.size() - i);
        // 保存日志
//        String info = "%s 在 %s 上架了 %s";
//        info = String.format(info, SecurityUtils.getUsername(), new Date(), shopList);
//        logger.info("slf4j print info msg:{}", info);
        return msg;
    }

    @Override
    public List<AttireShop> getAppAttireList(Long type) {
        List<AttireShop> filterAttireShop = attireShopMapper.selectAttireListByType(type);
//        List<AttireShop> filterAttireShop = shopList.stream().filter(s -> s.getCategoryId() == type).collect(Collectors.toList());
//        filterAttireShop =  filterAttireShop.stream().filter(s->Objects.nonNull(s.getShopImg())).collect(Collectors.toList());
        filterAttireShop.forEach(s -> {
            if (s.getCategoryUnique().equals("zq")) {
                String[] split = s.getShopImg().split(",");
                int dotIndex = split[0].lastIndexOf(".");
                if (dotIndex != -1 && dotIndex < split[0].length()) {
                    String suffix = split[0].substring(dotIndex + 1); // 从点号之后开始截取到字符串结尾
                    System.out.println("文件后缀为：" + suffix);
                    if (suffix.equals("png")) {
                        s.setShopImg(split[0]);
                        s.setShopImgSvga(split[1]);
                    } else {
                        s.setShopImg(split[1]);
                        s.setShopImgSvga(split[0]);
                    }

                }

            }
        });
        return filterAttireShop;
    }

    @Override
    @Transactional
    public int payment(AttireShop attireShop) {
        noblePay(attireShop.getId().toString());
        Long userId = SecurityUtils.getUserId();// 获取当前登录用户的id
//        Long userId = 1L; //测试用的id
        Date date = new Date();
        // 判断钻石是否足够
        BigDecimal price = attireShop.getShopPrice();
        //写日志 attire_purchase 支付日志
        AttirePurchase attirePurchase = null;
        AttireMyattire attireMyattire = null;
        attirePurchase = writeRecord(new AttirePurchase(userId, attireShop.getId(), price, AttireConstants.ATTIRE_STATUS_SELF, null));
        // 支付钻石
        int deduct = deduct(userId, price, attirePurchase.getId(), date);
        MiaoYuAssert.updateSuccess(deduct, ResponseCode.RESPONSE_CODE_40029);
        sysUserInformationService.increaseWealthValue(userId, attireShop.getShopPrice().longValue());
        // 查出库中是否存在当前用户装扮信息
        attireMyattire = userInfo(userId, attireShop, date);
        // 计算毫秒
        Long timeMill = attireMyattire.getExpireTime().getTime() - date.getTime() - BaseConstans.THREE_DAY;
        // 使用rabbitmq的延迟消息实现装扮过期
//        Long timeMill = 2000L; // 测试延迟2秒
        try {
            customSender.sendMsg(attireMyattire, timeMill);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return 1;
    }

    public void noblePay(String id) {
        List<String> nobleAttireShopId = attireMyattireMapper.selectNobleList();
        nobleAttireShopId.forEach(n -> {
            String[] split = n.split(",");
            for (String s : split) {
                MiaoYuAssert.isBoolean(s.equals(id), ResponseCode.RESPONSE_CODE_40044);
            }
        });
    }

    @Override
    @Transactional
    public String giveAttire(GiveAttireShopDTO giveAttireShopDTO) {
        noblePay(giveAttireShopDTO.getAttireShop().getId().toString());
        Long initiatorId = SecurityUtils.getUserId();  // 获取用户id
//        Long initiatorId = 1L;  // 测试  用户登录的id
        Long recipientId = giveAttireShopDTO.getUserId(); // 接收人id
        // 判断接收人这个用户存不存在
        Date date = new Date();
        int user = attireShopMapper.selectFindByUser(recipientId);
        MiaoYuAssert.isZero(user, ResponseCode.RESPONSE_CODE_40026);
        BigDecimal price = giveAttireShopDTO.getAttireShop().getShopPrice();
        // 写入日志
        AttirePurchase attirePurchase = writeRecord(new AttirePurchase(initiatorId, giveAttireShopDTO.getAttireShop().getId(), price, AttireConstants.ATTIRE_STATUS_DELIVER, recipientId));
        // 扣除赠送人钻石
        int deduct = deduct(initiatorId, price, attirePurchase.getId(), date);
        MiaoYuAssert.updateSuccess(deduct, ResponseCode.RESPONSE_CODE_40029);
        sysUserInformationService.increaseWealthValue(initiatorId, price.longValue());
        // 判断接收人是否存在,并存入
        AttireMyattire attireMyattire = userInfo(recipientId, giveAttireShopDTO.getAttireShop(), date);
//        attireMyattireMapper.selectAttireMyattireFindById(recipientId, giveAttireShopDTO.getShopId());
        //计算延迟
        Long timeMill = attireMyattire.getExpireTime().getTime() - date.getTime() - BaseConstans.THREE_DAY;
        // 发送延迟消息到rabbitmq
//        long timeMill = 1 * 60 * 1000;
//        Date date1 = new Date(date.getTime() + timeMill);
//        attireMyattire.setExpireTime(date1);
//        Long timeMill = 2000L; // 测试延迟 2秒
        customSender.sendMsg(attireMyattire, timeMill);
        return "赠送成功";
    }


    @Override
    @Transactional
    public boolean paymentAttire(Long userId) {
        try {
            AttireShop attireShop = attireShopMapper.selectAttireShopById(2L);
            AttireShop attireShop1 = attireShopMapper.selectAttireShopById(43L);
            AttireMyattire attireMyattire1 = new AttireMyattire();
            attireMyattire1.setUserId(userId);
            attireMyattire1.setShopId(attireShop.getId());
            attireMyattire1.setCategoryId(attireShop.getCategoryId());
            Date date = new Date();
            Date expire = expire(date, "3");
            attireMyattire1.setCreatedTime(date);
            attireMyattire1.setExpireTime(expire);
            attireMyattire1.setIsDelete(1);
            attireMyattire1.setStatus(0);
            AttireMyattire attireMyattire2 = new AttireMyattire();
            attireMyattire2.setUserId(userId);
            attireMyattire2.setShopId(attireShop1.getId());
            attireMyattire2.setCategoryId(attireShop1.getCategoryId());
            attireMyattire2.setCreatedTime(date);
            attireMyattire2.setExpireTime(expire);
            attireMyattire2.setIsDelete(1);
            attireMyattire2.setStatus(0);
            attireMyattireMapper.insertAttireMyattire(attireMyattire1);
            attireMyattireMapper.insertAttireMyattire(attireMyattire2);
            Long timeMill = expire.getTime() - date.getTime() - BaseConstans.THREE_DAY;
            customSender.sendMsg(attireMyattire1, timeMill);
            customSender.sendMsg(attireMyattire2, timeMill);
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 扣钻
     *
     * @param userId 用户id，扣那个用户的id
     * @param price  扣钻金额
     */
    private int deduct(Long userId, BigDecimal price, Long orderId, Date date) {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        int i = orderService.minusDiamond(userId, price, BaseConstans.BaseAttire.ATTIRE_ATTIRE_TYPE, orderId.toString(), null, format, 0L);
        return i;
    }

    /**
     * 购买记录
     *
     * @param attirePurchase
     */
    private AttirePurchase writeRecord(AttirePurchase attirePurchase) {
        attirePurchaseMapper.insertAttirePurchase(attirePurchase);
        return attirePurchase;
    }

    /**
     * 查询用户是否有此装扮
     *
     * @param userId
     * @param attireShop
     */
    private AttireMyattire userInfo(Long userId, AttireShop attireShop, Date date) {
        AttireMyattire attireMyattire = attireMyattireMapper.selectAttireMyattireFindById(userId, attireShop.getId());
        AttireMyattire myAttire = new AttireMyattire();
        myAttire.setUserId(userId);  //用户id
        myAttire.setShopId(attireShop.getId()); // 装扮id
        myAttire.setCategoryId(attireShop.getCategoryId()); // 装扮类型id
        Date time = null;
        //如果不存在就新增用户装扮,,,存在就更新用户装扮
        if (Objects.isNull(attireMyattire)) {
            myAttire.setCreatedTime(date);
            time = expire(date, attireShop.getShopLifespan());
//            long timeMill = 1 * 60 * 1000;
//            Date date1 = new Date(date.getTime() + timeMill);
//            myAttire.setExpireTime(date1);
            myAttire.setExpireTime(time);
            myAttire.setIsDelete(AttireConstants.ATTIRE_MYATTIRE_NOT_DELETE);
            myAttire.setStatus(AttireConstants.ATTIRE_STATE_IS_DELETE_LAPSE);
            attireMyattireService.insertAttireMyattire(myAttire);
        } else {
            if (attireMyattire.getIsDelete() == AttireConstants.ATTIRE_STATE_IS_DELETE_LAPSE) {
                //表示失效，需要重置时间 isDelete==0时,表示过期了,重新生成过期时间并更改状态为1
//                long timeMill = 1 * 60 * 1000;
//                Date date1 = new Date(date.getTime() + timeMill);
//                myAttire.setExpireTime(date1);
                myAttire.setExpireTime(expire(date, attireShop.getShopLifespan()));
                myAttire.setIsDelete(AttireConstants.ATTIRE_MYATTIRE_NOT_DELETE);
            } else {
                // 装扮未失效
                myAttire.setUpdatedTime(date);
                myAttire.setIsDelete(AttireConstants.ATTIRE_MYATTIRE_NOT_DELETE);
//                long timeMill = 1 * 60 * 1000;
//                Date date1 = new Date(date.getTime() + timeMill);
//                myAttire.setExpireTime(date1);
                time = expire(attireMyattire.getExpireTime(), attireShop.getShopLifespan());
                myAttire.setExpireTime(time);
            }
            attireMyattireService.updateAttireMyattireUserId(myAttire);
        }
        return myAttire;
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
        rightNow.add(Calendar.DAY_OF_YEAR, Integer.parseInt(lifespan));
        System.out.println(rightNow.getTime());
        return rightNow.getTime();
    }

}
