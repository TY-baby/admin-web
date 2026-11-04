package com.feitu.operate.service.impl;

import java.util.List;

import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.operate.mapper.BroadcastDurationMapper;
import com.feitu.operate.domain.BroadcastDuration;
import com.feitu.operate.service.IBroadcastDurationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 按厅统计当天直播时长和流水Service业务层处理
 *
 * @author feitu
 * @date 2023-12-14
 */
@Service
public class BroadcastDurationServiceImpl extends ServiceImpl<BroadcastDurationMapper, BroadcastDuration> implements IBroadcastDurationService {
    @Autowired
    private BroadcastDurationMapper broadcastDurationMapper;

    /**
     * 查询按厅统计当天直播时长和流水
     *
     * @param id 按厅统计当天直播时长和流水主键
     * @return 按厅统计当天直播时长和流水
     */
    @Override
    public BroadcastDuration selectBroadcastDurationById(Long id) {
        return broadcastDurationMapper.selectBroadcastDurationById(id);
    }

    /**
     * 查询按厅统计当天直播时长和流水列表
     *
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 按厅统计当天直播时长和流水
     */
    @Override
    public List<BroadcastDuration> selectBroadcastDurationList(BroadcastDuration broadcastDuration) {
        if(null!= SecurityUtils.getLoginUser().getUser().getGuildId()){
            broadcastDuration.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        return broadcastDurationMapper.selectBroadcastDurationList(broadcastDuration);
    }

    /**
     * @param broadcastDuration description
     * @return java.util.List<com.feitu.operate.domain.BroadcastDuration>
     * @Date 2024/2/28 11:57
     * @Author Predator
     * @Description 按厅统计当天直播时长和流水集合
     **/
    @Override
    public List<BroadcastDuration> selectAppBroadcastDurationList(BroadcastDuration broadcastDuration) {
        return broadcastDurationMapper.selectBroadcastDurationList(broadcastDuration);
    }

    /**
     * 新增按厅统计当天直播时长和流水
     *
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 结果
     */
    @Override
    public int insertBroadcastDuration(BroadcastDuration broadcastDuration) {
            return broadcastDurationMapper.insertBroadcastDuration(broadcastDuration);
    }

    /**
     * 修改按厅统计当天直播时长和流水
     *
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 结果
     */
    @Override
    public int updateBroadcastDuration(BroadcastDuration broadcastDuration) {
        return broadcastDurationMapper.updateBroadcastDuration(broadcastDuration);
    }

    /**
     * 批量删除按厅统计当天直播时长和流水
     *
     * @param ids 需要删除的按厅统计当天直播时长和流水主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastDurationByIds(Long[] ids) {
        return broadcastDurationMapper.deleteBroadcastDurationByIds(ids);
    }

    /**
     * 删除按厅统计当天直播时长和流水信息
     *
     * @param id 按厅统计当天直播时长和流水主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastDurationById(Long id) {
        return broadcastDurationMapper.deleteBroadcastDurationById(id);
    }
}
