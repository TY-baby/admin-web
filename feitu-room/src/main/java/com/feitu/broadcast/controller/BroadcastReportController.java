package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.broadcast.domain.BroadcastReport;
import com.feitu.broadcast.service.IBroadcastReportService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 房间举报Controller
 * 
 * @author LJ
 * @date 2023-12-28
 */
@RestController
@RequestMapping("/broadcast/report")
public class BroadcastReportController extends BaseController
{
    @Autowired
    private IBroadcastReportService broadcastReportService;

    /**
     * 查询房间举报列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastReport broadcastReport)
    {
        startPage();
        List<BroadcastReport> list = broadcastReportService.selectBroadcastReportList(broadcastReport);
        return getDataTable(list);
    }

    /**
     * 导出房间举报列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:export')")
    @Log(title = "房间举报", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastReport broadcastReport)
    {
        List<BroadcastReport> list = broadcastReportService.selectBroadcastReportList(broadcastReport);
        ExcelUtil<BroadcastReport> util = new ExcelUtil<BroadcastReport>(BroadcastReport.class);
        util.exportExcel(response, list, "房间举报数据");
    }

    /**
     * 获取房间举报详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:query')")
    @GetMapping(value = "/{reportId}")
    public AjaxResult getInfo(@PathVariable("reportId") Long reportId)
    {
        return success(broadcastReportService.selectBroadcastReportByReportId(reportId));
    }

    /**
     * 新增房间举报
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:add')")
    @Log(title = "房间举报", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastReport broadcastReport)
    {
        return toAjax(broadcastReportService.insertBroadcastReport(broadcastReport));
    }

    /**
     * 修改房间举报
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:edit')")
    @Log(title = "房间举报", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastReport broadcastReport)
    {
        return toAjax(broadcastReportService.updateBroadcastReport(broadcastReport));
    }

    /**
     * 删除房间举报
     */
    @PreAuthorize("@ss.hasPermi('broadcast:report:remove')")
    @Log(title = "房间举报", businessType = BusinessType.DELETE)
	@DeleteMapping("/{reportIds}")
    public AjaxResult remove(@PathVariable Long[] reportIds)
    {
        return toAjax(broadcastReportService.deleteBroadcastReportByReportIds(reportIds));
    }
    /**
     * 处理房间举报
     */
    @Log(title = "处理房间举报", businessType = BusinessType.UPDATE)
    @PutMapping("/handleReport")
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult handleReport(@RequestBody BroadcastReport broadcastReport)
    {
        return toAjax(broadcastReportService.handleReport(broadcastReport));
    }
}
