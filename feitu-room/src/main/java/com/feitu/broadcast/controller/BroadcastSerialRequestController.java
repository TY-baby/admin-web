package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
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
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 申请麦序Controller
 * 
 * @author LJ
 * @date 2023-11-20
 */
@RestController
@RequestMapping("/broadcast/request")
public class BroadcastSerialRequestController extends BaseController
{
    @Autowired
    private IBroadcastSerialRequestService broadcastSerialRequestService;

    /**
     * 查询申请麦序列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation()
    public TableDataInfo list(BroadcastSerialRequest broadcastSerialRequest)
    {
        startPage();
        List<BroadcastSerialRequest> list = broadcastSerialRequestService.selectBroadcastSerialRequestList(broadcastSerialRequest);
        return getDataTable(list);
    }

    /**
     * 导出申请麦序列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:export')")
    @Log(title = "申请麦序", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation()
    public void export(HttpServletResponse response, BroadcastSerialRequest broadcastSerialRequest)
    {
        List<BroadcastSerialRequest> list = broadcastSerialRequestService.selectBroadcastSerialRequestList(broadcastSerialRequest);
        ExcelUtil<BroadcastSerialRequest> util = new ExcelUtil<BroadcastSerialRequest>(BroadcastSerialRequest.class);
        util.exportExcel(response, list, "申请麦序数据");
    }

    /**
     * 获取申请麦序详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:query')")
    @GetMapping(value = "/{requestId}")
    @ChackRoleAnnotation(1)
    public AjaxResult getInfo(@PathVariable("requestId") Long requestId,Long guildId)
    {
        return success(broadcastSerialRequestService.selectBroadcastSerialRequestByRequestId(requestId,guildId));
    }

    /**
     * 新增申请麦序
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:add')")
    @Log(title = "申请麦序", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastSerialRequest broadcastSerialRequest)
    {
        return toAjax(broadcastSerialRequestService.insertBroadcastSerialRequest(broadcastSerialRequest));
    }

    /**
     * 修改申请麦序
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:edit')")
    @Log(title = "申请麦序", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastSerialRequest broadcastSerialRequest)
    {
        return toAjax(broadcastSerialRequestService.updateBroadcastSerialRequest(broadcastSerialRequest));
    }

    /**
     * 删除申请麦序
     */
    @PreAuthorize("@ss.hasPermi('broadcast:request:remove')")
    @Log(title = "申请麦序", businessType = BusinessType.DELETE)
	@DeleteMapping("/{requestIds}")
    public AjaxResult remove(@PathVariable Long[] requestIds)
    {
        return toAjax(broadcastSerialRequestService.deleteBroadcastSerialRequestByRequestIds(requestIds));
    }
}
