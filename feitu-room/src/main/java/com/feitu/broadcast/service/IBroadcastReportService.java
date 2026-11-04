package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastReport;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.dto.BroadcastReportDto;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 房间举报Service接口
 * 
 * @author LJ
 * @date 2023-12-28
 */
public interface IBroadcastReportService extends IService<BroadcastReport>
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
     * 批量删除房间举报
     * 
     * @param reportIds 需要删除的房间举报主键集合
     * @return 结果
     */
    public int deleteBroadcastReportByReportIds(Long[] reportIds);

    /**
     * 删除房间举报信息
     * 
     * @param reportId 房间举报主键
     * @return 结果
     */
    public int deleteBroadcastReportByReportId(Long reportId);

    /**
     * 新增房间举报
     */
    public int add(BroadcastReportDto broadcastReport);
    /**
     * 处理房间举报
     */
    public int handleReport(BroadcastReport broadcastReport);
}
