package com.feitu.operate.service.impl;

import java.util.List;

import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.operate.mapper.BroadcastRoomRewardsMapper;
import com.feitu.operate.domain.BroadcastRoomRewards;
import com.feitu.operate.service.IBroadcastRoomRewardsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * broadcast_room_rewardsService业务层处理
 *
 * @author feitu
 * @date 2023-12-14
 */
@Service
public class BroadcastRoomRewardsServiceImpl extends ServiceImpl<BroadcastRoomRewardsMapper, BroadcastRoomRewards> implements IBroadcastRoomRewardsService {
    @Autowired
    private BroadcastRoomRewardsMapper broadcastRoomRewardsMapper;

    /**
     * 查询broadcast_room_rewards
     *
     * @param id broadcast_room_rewards主键
     * @return broadcast_room_rewards
     */
    @Override
    public BroadcastRoomRewards selectBroadcastRoomRewardsById(Long id) {
        return broadcastRoomRewardsMapper.selectBroadcastRoomRewardsById(id);
    }

    /**
     * 查询broadcast_room_rewards列表
     *
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return broadcast_room_rewards
     */
    @Override
    public List<BroadcastRoomRewards> selectBroadcastRoomRewardsList(BroadcastRoomRewards broadcastRoomRewards) {
        if(null!= SecurityUtils.getLoginUser().getUser().getGuildId()){
            broadcastRoomRewards.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        return broadcastRoomRewardsMapper.selectBroadcastRoomRewardsList(broadcastRoomRewards);
    }

    /**
     * 新增broadcast_room_rewards
     *
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return 结果
     */
    @Override
    public int insertBroadcastRoomRewards(BroadcastRoomRewards broadcastRoomRewards) {
            return broadcastRoomRewardsMapper.insertBroadcastRoomRewards(broadcastRoomRewards);
    }

    /**
     * 修改broadcast_room_rewards
     *
     * @param broadcastRoomRewards broadcast_room_rewards
     * @return 结果
     */
    @Override
    public int updateBroadcastRoomRewards(BroadcastRoomRewards broadcastRoomRewards) {
        return broadcastRoomRewardsMapper.updateBroadcastRoomRewards(broadcastRoomRewards);
    }

    /**
     * 批量删除broadcast_room_rewards
     *
     * @param ids 需要删除的broadcast_room_rewards主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomRewardsByIds(Long[] ids) {
        return broadcastRoomRewardsMapper.deleteBroadcastRoomRewardsByIds(ids);
    }

    /**
     * 删除broadcast_room_rewards信息
     *
     * @param id broadcast_room_rewards主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomRewardsById(Long id) {
        return broadcastRoomRewardsMapper.deleteBroadcastRoomRewardsById(id);
    }
}
