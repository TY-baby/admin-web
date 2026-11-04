package com.feitu.individuation.service.impl;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.individuation.config.IndividuationCustomSender;
import com.feitu.individuation.domain.IndividuationUserVipLog;
import com.feitu.individuation.domain.IndividuationVip;
import com.feitu.individuation.enums.OrderNameEnum;
import com.feitu.individuation.service.IIndividuationUserVipLogService;
import com.feitu.individuation.service.IIndividuationVipService;
import com.feitu.money.service.OrderService;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.cache.CacheProperties;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationUserVipMapper;
import com.feitu.individuation.domain.IndividuationUserVip;
import com.feitu.individuation.service.IIndividuationUserVipService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.individuation.constant.BaseConstans.GUARDIANSHIP_MESS_1;
import static com.feitu.individuation.constant.BaseConstans.GUARDIANSHIP_MESS_2;
import static com.feitu.individuation.constant.RedisConstans.VIP_AGRING;

/**
 * vip购买记录Service业务层处理
 *
 * @author feitu
 * @date 2024-01-09
 */
@Service
public class IndividuationUserVipServiceImpl extends ServiceImpl<IndividuationUserVipMapper, IndividuationUserVip> implements IIndividuationUserVipService {
    @Autowired
    private IndividuationUserVipMapper individuationUserVipMapper;

    @Autowired
    private IIndividuationVipService individuationVipService;

    @Autowired
    private IIndividuationUserVipLogService iIndividuationUserVipLogService;

    @Autowired
    private IndividuationCustomSender sender;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private OrderService orderService;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    /**
     * 查询vip购买记录
     *
     * @param userVipId vip购买记录主键
     * @return vip购买记录
     */
    @Override
    public IndividuationUserVip selectIndividuationUserVipByUserVipId(Long userVipId) {
        return individuationUserVipMapper.selectIndividuationUserVipByUserVipId(userVipId);
    }

    /**
     * 查询vip购买记录列表
     *
     * @param individuationUserVip vip购买记录
     * @return vip购买记录
     */
    @Override
    public List<IndividuationUserVip> selectIndividuationUserVipList(IndividuationUserVip individuationUserVip) {
        return individuationUserVipMapper.selectIndividuationUserVipList(individuationUserVip);
    }

    /**
     * 新增vip购买记录
     *
     * @param individuationUserVip vip购买记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertIndividuationUserVip(IndividuationUserVip individuationUserVip) {
        Long userId = SecurityUtils.getUserId();
        LocalDateTime startTime = LocalDateTime.now();
        int i = 0;
        //获取vip的数据
        IndividuationVip one = individuationVipService.findOne(null);
        if (one == null) throw new BaseException(GUARDIANSHIP_MESS_1);
        Long vipId = one.getVipId();
        //根据vip天数计算结束时间
        LocalDateTime endTime = startTime.plusDays(one.getVipSustain());
        //生成随机订单号
        String orderName = OrderNameEnum.VIP_O.getName();
        String orderId = String.format("%s%s", orderName, UUID.NormalOrderID());
        //判断当前用户是否有购买vip
        IndividuationUserVip uservip = individuationUserVipMapper.selectOne(
                new LambdaQueryWrapper<IndividuationUserVip>()
                        .eq(IndividuationUserVip::getUserId, userId)
                        .eq(IndividuationUserVip::getVipId, vipId)
        );
        //当前用户没有vip身份或者vip身份过期
        if (uservip == null) {
            individuationUserVip.setStartTime(startTime);
            individuationUserVip.setUserId(userId);
            individuationUserVip.setVipId(vipId);
            individuationUserVip.setEndTime(endTime);
            individuationUserVip.setOrderNo(orderId);
            i = individuationUserVipMapper.insertIndividuationUserVip(individuationUserVip);
            //判断有效期是否大于30天
            LocalDateTime state;
            if (one.getVipSustain() > THIRTY)
                state = LocalDateTime.now().plusDays(THIRTY);
            else
                state = endTime;
            Duration duration = Duration.between(state, startTime);
            long time = duration.getSeconds();
            //开启异步数据处理
            sender.sendMsg(individuationUserVip, time);
        } else {
            //当前用户有vip身份
            //将当前记录插入到记录表
            iIndividuationUserVipLogService.addLog(uservip.getUserVipId());
            //计算过期时间
            LocalDateTime end = uservip.getEndTime().plusDays(THIRTY);
            uservip.setEndTime(end);
            individuationUserVip.setOrderNo(orderId);
            i = individuationUserVipMapper.updateById(uservip);
        }
        if (i == ONE) {
            //扣除购买砖石
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            BigDecimal multiply = one.getVipPrice().multiply(new BigDecimal("10"));
            i = orderService.minusDiamond(userId, multiply, orderName, orderId, "", startTime.format(formatter), ZERO_LONG);
            sysUserInformationService.increaseWealthValue(userId, multiply.longValue());
            if (i == -1) throw new TransactionalExcepion(GUARDIANSHIP_MESS_2);
        }
        return i;

    }

    /**
     * 修改vip购买记录
     *
     * @param individuationUserVip vip购买记录
     * @return 结果
     */
    @Override
    public int updateIndividuationUserVip(IndividuationUserVip individuationUserVip) {
        return individuationUserVipMapper.updateIndividuationUserVip(individuationUserVip);
    }

    /**
     * 批量删除vip购买记录
     *
     * @param userVipIds 需要删除的vip购买记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationUserVipByUserVipIds(Long[] userVipIds) {
        return individuationUserVipMapper.deleteIndividuationUserVipByUserVipIds(userVipIds);
    }

    /**
     * 删除vip购买记录信息
     *
     * @param userVipId vip购买记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationUserVipByUserVipId(Long userVipId) {
        return individuationUserVipMapper.deleteIndividuationUserVipByUserVipId(userVipId);
    }

    /**
     * 定时清理过期vip
     */
    public int jobUserVip() {
        return individuationUserVipMapper.jobUserVip();
    }

    /**
     * 开启关闭无痕模式
     */
    public int vipSwitch() {
        Long userId = SecurityUtils.getUserId();
        return individuationUserVipMapper.vipSwitch(userId);
    }

    /**
     * 判断当前用户是不是vip
     */
    public IndividuationUserVip checkNowUserId() {
        return individuationUserVipMapper.checkNowUserId(SecurityUtils.getUserId());
    }

    /**
     * 开启关闭无痕模式
     */
    public Boolean findSwitchStatus() {
        String switchStatus = individuationUserVipMapper.findSwitchStatus(SecurityUtils.getUserId().toString());
        if (StringUtils.isNotEmpty(switchStatus)) {
            if (switchStatus.equals("0")) {
                return true;
            }
        }
        return false;
    }
}


