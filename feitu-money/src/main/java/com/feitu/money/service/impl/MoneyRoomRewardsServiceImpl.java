package com.feitu.money.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.mapper.OrderMapper;
import com.feitu.money.utils.DateTimeUtil;
import com.feitu.system.service.impl.SysBackConnectAppServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyRoomRewardsMapper;
import com.feitu.money.domain.MoneyRoomRewards;
import com.feitu.money.service.IMoneyRoomRewardsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

/**
 * 房间奖励与返点Service业务层处理
 *
 * @author feitu
 * @date 2023-12-23
 */
@Service
public class MoneyRoomRewardsServiceImpl extends ServiceImpl<MoneyRoomRewardsMapper, MoneyRoomRewards> implements IMoneyRoomRewardsService {
    @Autowired
    private MoneyRoomRewardsMapper moneyRoomRewardsMapper;
    @Autowired
    private OrderMapper orderMapper;

    /**
     * 查询房间奖励与返点
     *
     * @param id 房间奖励与返点主键
     * @return 房间奖励与返点
     */
    @Override
    public MoneyRoomRewards selectMoneyRoomRewardsById(Long id) {
        return moneyRoomRewardsMapper.selectMoneyRoomRewardsById(id);
    }

    /**
     * 查询房间奖励与返点列表
     *
     * @param moneyRoomRewards 房间奖励与返点
     * @return 房间奖励与返点
     */
    @Override
    public List<MoneyRoomRewards> selectMoneyRoomRewardsList(MoneyRoomRewards moneyRoomRewards) {
        return moneyRoomRewardsMapper.selectMoneyRoomRewardsList(moneyRoomRewards);
    }

    /**
     * 新增房间奖励与返点
     *
     * @param moneyRoomRewards 房间奖励与返点
     * @return 结果
     */
    @Override
    public int insertMoneyRoomRewards(MoneyRoomRewards moneyRoomRewards) {
        return moneyRoomRewardsMapper.insertMoneyRoomRewards(moneyRoomRewards);
    }

    /**
     * 修改房间奖励与返点
     *
     * @param moneyRoomRewards 房间奖励与返点
     * @return 结果
     */
    @Override
    public int updateMoneyRoomRewards(MoneyRoomRewards moneyRoomRewards) {
        return moneyRoomRewardsMapper.updateMoneyRoomRewards(moneyRoomRewards);
    }

    /**
     * 批量删除房间奖励与返点
     *
     * @param ids 需要删除的房间奖励与返点主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteMoneyRoomRewardsByIds(Long ids, boolean flag) {
        //查询房间奖励与返点
        MoneyRoomRewards moneyRoomRewards = moneyRoomRewardsMapper.selectMoneyRoomRewardsById(ids);
        if (null == moneyRoomRewards) {
            throw new RuntimeException("审批id异常");
        }
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        int i = 0;
        int m = 0;
        int n = 0;


        BigDecimal totalRewards = moneyRoomRewards.getTotalDailyRewards();

        //标志位 是否给考核3%   true给     false不给
        if (flag) {
            totalRewards = totalRewards.add(moneyRoomRewards.getCycleRewards());
        }
        moneyRoomRewards.setTotalRewards(totalRewards);

        //查询给工会长app端userId
        Long userAppId = moneyRoomRewardsMapper.selectGuildIdByAppId(moneyRoomRewards.getGuildId());

        //周奖励 添加到主播账号
        i = orderMapper.anchorBeanPlus(totalRewards, userAppId);
        //周奖励 主播收益记录
        m = orderMapper.anchorBeanRecord(null, userAppId, null, null, totalRewards.setScale(2, RoundingMode.DOWN), time, ids, 2L, 0);

        Long operid = SecurityUtils.getUserId();
        String oper = SecurityUtils.getUsername();
        moneyRoomRewards.setOper(oper);
        moneyRoomRewards.setOperId(operid);
        moneyRoomRewards.setEditTime(time);
        moneyRoomRewards.setApprovalStatus(1);
        //修改返点记录
        n = moneyRoomRewardsMapper.updateMoneyRoomRewards(moneyRoomRewards);
        if (i == 0 || m == 0 || n == 0) {
            throw new RuntimeException("审批发放房间奖励异常");
        }
        return 1;
    }

    /**
     * 删除房间奖励与返点信息
     *
     * @param id 房间奖励与返点主键
     * @return 结果
     */
    @Override
    public int deleteMoneyRoomRewardsById(Long id) {
        return moneyRoomRewardsMapper.deleteMoneyRoomRewardsById(id);
    }
}
