package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyRoomRewards;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 房间奖励与返点Mapper接口
 * 
 * @author feitu
 * @date 2023-12-23
 */
public interface MoneyRoomRewardsMapper extends BaseMapper<MoneyRoomRewards>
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
     * 删除房间奖励与返点
     * 
     * @param id 房间奖励与返点主键
     * @return 结果
     */
    public int deleteMoneyRoomRewardsById(Long id);

    /**
     * 批量删除房间奖励与返点
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyRoomRewardsByIds(Long ids);

    /**
     * @param guildId 工会id
     * @return java.lang.Long
     * @Date 2024/2/22 11:54
     * @Author Predator
     * @Description 根据工会id查询工会长id
     **/
    Long selectGuildIdByAppId(Long guildId);
}
