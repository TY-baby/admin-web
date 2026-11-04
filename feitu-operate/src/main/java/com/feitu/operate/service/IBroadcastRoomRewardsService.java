package com.feitu.operate.service;

import java.util.List;
import com.feitu.operate.domain.BroadcastRoomRewards;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * broadcast_room_rewardsService接口
 * 
 * @author feitu
 * @date 2023-12-14
 */
public interface IBroadcastRoomRewardsService extends IService<BroadcastRoomRewards>
{
    /**
     * 查询broadcast_room_rewards
     * 
     * @param id broadcast_room_rewards主键
     * @return broadcast_room_rewards
     */
    public BroadcastRoomRewards selectBroadcastRoomRewardsById(Long id);

    /**
     * 查询broadcast_room_rewards列表
     * 
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return broadcast_room_rewards集合
     */
    public List<BroadcastRoomRewards> selectBroadcastRoomRewardsList(BroadcastRoomRewards broadcastRoomRewards);

    /**
     * 新增broadcast_room_rewards
     * 
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return 结果
     */
    public int insertBroadcastRoomRewards(BroadcastRoomRewards broadcastRoomRewards);

    /**
     * 修改broadcast_room_rewards
     * 
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return 结果
     */
    public int updateBroadcastRoomRewards(BroadcastRoomRewards broadcastRoomRewards);

    /**
     * 批量删除broadcast_room_rewards
     * 
     * @param ids 需要删除的broadcast_room_rewards主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomRewardsByIds(Long[] ids);

    /**
     * 删除broadcast_room_rewards信息
     * 
     * @param id broadcast_room_rewards主键
     * @return 结果
     */
    public int deleteBroadcastRoomRewardsById(Long id);
}
