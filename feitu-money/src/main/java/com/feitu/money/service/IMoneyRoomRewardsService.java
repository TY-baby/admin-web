package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyRoomRewards;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 房间奖励与返点Service接口
 * 
 * @author feitu
 * @date 2023-12-23
 */
public interface IMoneyRoomRewardsService extends IService<MoneyRoomRewards>
{
    /**
     * 查询房间奖励与返点
     * 
     * @param id 房间奖励与返点主键
     * @return 房间奖励与返点
     */
    public MoneyRoomRewards selectMoneyRoomRewardsById(Long id);

    /**
     * 查询房间奖励与返点列表
     * 
     * @param moneyRoomRewards 房间奖励与返点
     * @return 房间奖励与返点集合
     */
    public List<MoneyRoomRewards> selectMoneyRoomRewardsList(MoneyRoomRewards moneyRoomRewards);

    /**
     * 新增房间奖励与返点
     * 
     * @param moneyRoomRewards 房间奖励与返点
     * @return 结果
     */
    public int insertMoneyRoomRewards(MoneyRoomRewards moneyRoomRewards);

    /**
     * 修改房间奖励与返点
     * 
     * @param moneyRoomRewards 房间奖励与返点
     * @return 结果
     */
    public int updateMoneyRoomRewards(MoneyRoomRewards moneyRoomRewards);

    /**
     * 批量删除房间奖励与返点
     * 
     * @param ids 需要删除的房间奖励与返点主键集合
     * @return 结果
     */
    public int deleteMoneyRoomRewardsByIds(Long ids,boolean flag);

    /**
     * 删除房间奖励与返点信息
     * 
     * @param id 房间奖励与返点主键
     * @return 结果
     */
    public int deleteMoneyRoomRewardsById(Long id);
}
