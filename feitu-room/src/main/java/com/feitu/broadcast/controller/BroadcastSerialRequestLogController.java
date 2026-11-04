package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.feitu.broadcast.domain.BroadcastSerialRequestLog;
import com.feitu.broadcast.service.IBroadcastSerialRequestLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 申请麦序日志Controller
 * 
 * @author LJ
 * @date 2023-12-08
 */
@RestController
@RequestMapping("/broadcast/requestLog")
public class BroadcastSerialRequestLogController extends BaseController
{
    @Autowired
    private IBroadcastSerialRequestLogService broadcastSerialRequestLogService;

    /**
     * 查询申请麦序日志列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastSerialRequestLog broadcastSerialRequestLog)
    {
        startPage();
        List<BroadcastSerialRequestLog> list = broadcastSerialRequestLogService.selectBroadcastSerialRequestLogList(broadcastSerialRequestLog);
        return getDataTable(list);
    }

    /**
     * 导出申请麦序日志列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:export')")
    @Log(title = "申请麦序日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastSerialRequestLog broadcastSerialRequestLog)
    {
        List<BroadcastSerialRequestLog> list = broadcastSerialRequestLogService.selectBroadcastSerialRequestLogList(broadcastSerialRequestLog);
        ExcelUtil<BroadcastSerialRequestLog> util = new ExcelUtil<BroadcastSerialRequestLog>(BroadcastSerialRequestLog.class);
        util.exportExcel(response, list, "申请麦序日志数据");
    }

    /**
     * 获取申请麦序日志详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:query')")
    @GetMapping(value = "/{requestLogId}")
    public AjaxResult getInfo(@PathVariable("requestLogId") Long requestLogId)
    {
        return success(broadcastSerialRequestLogService.selectBroadcastSerialRequestLogByRequestLogId(requestLogId));
    }

    /**
     * 新增申请麦序日志
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:add')")
    @Log(title = "申请麦序日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastSerialRequestLog broadcastSerialRequestLog)
    {
        return toAjax(broadcastSerialRequestLogService.insertBroadcastSerialRequestLog(broadcastSerialRequestLog));
    }

    /**
     * 修改申请麦序日志
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:edit')")
    @Log(title = "申请麦序日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastSerialRequestLog broadcastSerialRequestLog)
    {
        return toAjax(broadcastSerialRequestLogService.updateBroadcastSerialRequestLog(broadcastSerialRequestLog));
    }

    /**
     * 删除申请麦序日志
     */
    @PreAuthorize("@ss.hasPermi('broadcast:requestLog:remove')")
    @Log(title = "申请麦序日志", businessType = BusinessType.DELETE)
	@DeleteMapping("/{requestLogIds}")
    public AjaxResult remove(@PathVariable Long[] requestLogIds)
    {
        return toAjax(broadcastSerialRequestLogService.deleteBroadcastSerialRequestLogByRequestLogIds(requestLogIds));
    }
}
