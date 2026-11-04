package com.feitu.operate.mapper;

import java.util.List;
import com.feitu.operate.domain.BroadcastDuration;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 按厅统计当天直播时长和流水Mapper接口
 * 
 * @author feitu
 * @date 2023-12-14
 */
public interface BroadcastDurationMapper extends BaseMapper<BroadcastDuration>
{
    /**
     * 查询按厅统计当天直播时长和流水
     * 
     * @param id 按厅统计当天直播时长和流水主键
     * @return 按厅统计当天直播时长和流水
     */
    public BroadcastDuration selectBroadcastDurationById(Long id);

    /**
     * 查询按厅统计当天直播时长和流水列表
     * 
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 按厅统计当天直播时长和流水集合
     */
    public List<BroadcastDuration> selectBroadcastDurationList(BroadcastDuration broadcastDuration);

    /**
     * 新增按厅统计当天直播时长和流水
     * 
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 结果
     */
    public int insertBroadcastDuration(BroadcastDuration broadcastDuration);

    /**
     * 修改按厅统计当天直播时长和流水
     * 
     * @param broadcastDuration 按厅统计当天直播时长和流水
     * @return 结果
     */
    public int updateBroadcastDuration(BroadcastDuration broadcastDuration);

    /**
     * 删除按厅统计当天直播时长和流水
     * 
     * @param id 按厅统计当天直播时长和流水主键
     * @return 结果
     */
    public int deleteBroadcastDurationById(Long id);

    /**
     * 批量删除按厅统计当天直播时长和流水
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastDurationByIds(Long[] ids);
}
