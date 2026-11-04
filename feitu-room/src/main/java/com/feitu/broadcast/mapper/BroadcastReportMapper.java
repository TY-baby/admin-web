package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 房间举报Mapper接口
 * 
 * @author LJ
 * @date 2023-12-28
 */
public interface BroadcastReportMapper extends BaseMapper<BroadcastReport>
{
    /**
     * 查询房间举报
     * 
     * @param reportId 房间举报主键
     * @return 房间举报
     */
    public BroadcastReport selectBroadcastReportByReportId(Long reportId);

    /**
     * 查询房间举报列表
     * 
     * @param broadcastReport 房间举报
     * @return 房间举报集合
     */
    public List<BroadcastReport> selectBroadcastReportList(BroadcastReport broadcastReport);

    /**
     * 新增房间举报
     * 
     * @param broadcastReport 房间举报
     * @return 结果
     */
    public int insertBroadcastReport(BroadcastReport broadcastReport);

    /**
     * 修改房间举报
     * 
     * @param broadcastReport 房间举报
     * @return 结果
     */
    public int updateBroadcastReport(BroadcastReport broadcastReport);

    /**
     * 删除房间举报
     * 
     * @param reportId 房间举报主键
     * @return 结果
     */
    public int deleteBroadcastReportByReportId(Long reportId);

    /**
     * 批量删除房间举报
     * 
     * @param reportIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastReportByReportIds(Long[] reportIds);
}
