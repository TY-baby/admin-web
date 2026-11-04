package com.feitu.operate.controller;

import java.util.*;
import javax.servlet.http.HttpServletResponse;

import com.feitu.operate.mapper.DailyTimeMapper;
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
import com.feitu.operate.domain.BroadcastDuration;
import com.feitu.operate.service.IBroadcastDurationService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 按厅统计当天直播时长和流水Controller
 * 
 * @author feitu
 * @date 2023-12-14
 */
@RestController
@RequestMapping("/operate/duration")
public class BroadcastDurationController extends BaseController
{
    @Autowired
    private IBroadcastDurationService broadcastDurationService;
    @Autowired
    private DailyTimeMapper dailyTimeMapper;
    /**
     * 查询按厅统计当天直播时长和流水列表
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastDuration broadcastDuration)
    {
        startPage();
        List<BroadcastDuration> list = broadcastDurationService.selectBroadcastDurationList(broadcastDuration);
        return getDataTable(list);
    }

    /**
     * 导出按厅统计当天直播时长和流水列表
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:export')")
    @Log(title = "按厅统计当天直播时长和流水", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastDuration broadcastDuration)
    {
        List<BroadcastDuration> list = broadcastDurationService.selectBroadcastDurationList(broadcastDuration);
        ExcelUtil<BroadcastDuration> util = new ExcelUtil<BroadcastDuration>(BroadcastDuration.class);
        util.exportExcel(response, list, "按厅统计当天直播时长和流水数据");
    }

    /**
     * 获取按厅统计当天直播时长和流水详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(broadcastDurationService.selectBroadcastDurationById(id));
    }

    /**
     * 新增按厅统计当天直播时长和流水
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:add')")
    @Log(title = "按厅统计当天直播时长和流水", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastDuration broadcastDuration)
    {
        return toAjax(broadcastDurationService.insertBroadcastDuration(broadcastDuration));
    }

    /**
     * 修改按厅统计当天直播时长和流水
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:edit')")
    @Log(title = "按厅统计当天直播时长和流水", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastDuration broadcastDuration)
    {
        return toAjax(broadcastDurationService.updateBroadcastDuration(broadcastDuration));
    }

    /**
     * 删除按厅统计当天直播时长和流水
     */
    @PreAuthorize("@ss.hasPermi('operate:duration:remove')")
    @Log(title = "按厅统计当天直播时长和流水", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(broadcastDurationService.deleteBroadcastDurationByIds(ids));
    }
}
