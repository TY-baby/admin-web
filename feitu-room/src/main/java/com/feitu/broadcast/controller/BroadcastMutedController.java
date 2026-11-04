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
import com.feitu.broadcast.domain.BroadcastMuted;
import com.feitu.broadcast.service.IBroadcastMutedService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 禁言记录Controller
 * 
 * @author LJ
 * @date 2023-12-26
 */
@RestController
@RequestMapping("/broadcast/muted")
public class BroadcastMutedController extends BaseController
{
    @Autowired
    private IBroadcastMutedService broadcastMutedService;

    /**
     * 查询禁言记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastMuted broadcastMuted)
    {
        startPage();
        List<BroadcastMuted> list = broadcastMutedService.selectBroadcastMutedList(broadcastMuted);
        return getDataTable(list);
    }

    /**
     * 导出禁言记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:export')")
    @Log(title = "禁言记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastMuted broadcastMuted)
    {
        List<BroadcastMuted> list = broadcastMutedService.selectBroadcastMutedList(broadcastMuted);
        ExcelUtil<BroadcastMuted> util = new ExcelUtil<BroadcastMuted>(BroadcastMuted.class);
        util.exportExcel(response, list, "禁言记录数据");
    }

    /**
     * 获取禁言记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:query')")
    @GetMapping(value = "/{mutedId}")
    public AjaxResult getInfo(@PathVariable("mutedId") Long mutedId)
    {
        return success(broadcastMutedService.selectBroadcastMutedByMutedId(mutedId));
    }

    /**
     * 新增禁言记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:add')")
    @Log(title = "禁言记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastMuted broadcastMuted)
    {
        return toAjax(broadcastMutedService.insertBroadcastMuted(broadcastMuted));
    }

    /**
     * 修改禁言记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:edit')")
    @Log(title = "禁言记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastMuted broadcastMuted)
    {
        return toAjax(broadcastMutedService.updateBroadcastMuted(broadcastMuted));
    }

    /**
     * 删除禁言记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:muted:remove')")
    @Log(title = "禁言记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{mutedIds}")
    public AjaxResult remove(@PathVariable Long[] mutedIds)
    {
        return toAjax(broadcastMutedService.deleteBroadcastMutedByMutedIds(mutedIds));
    }
}
