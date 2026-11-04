package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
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
import com.feitu.broadcast.domain.BroadcastDefBkgd;
import com.feitu.broadcast.service.IBroadcastDefBkgdService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 系统默认房间背景图Controller
 * 
 * @author LJ
 * @date 2023-12-18
 */
@RestController
@RequestMapping("/broadcast/bkgd")
public class BroadcastDefBkgdController extends BaseController
{
    @Autowired
    private IBroadcastDefBkgdService broadcastDefBkgdService;

    /**
     * 查询系统默认房间背景图列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastDefBkgd broadcastDefBkgd)
    {
        startPage();
        List<BroadcastDefBkgd> list = broadcastDefBkgdService.selectBroadcastDefBkgdList(broadcastDefBkgd);
        return getDataTable(list);
    }

    /**
     * 导出系统默认房间背景图列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:export')")
    @Log(title = "系统默认房间背景图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastDefBkgd broadcastDefBkgd)
    {
        List<BroadcastDefBkgd> list = broadcastDefBkgdService.selectBroadcastDefBkgdList(broadcastDefBkgd);
        ExcelUtil<BroadcastDefBkgd> util = new ExcelUtil<BroadcastDefBkgd>(BroadcastDefBkgd.class);
        util.exportExcel(response, list, "系统默认房间背景图数据");
    }

    /**
     * 获取系统默认房间背景图详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:query')")
    @GetMapping(value = "/{defBkgdId}")
    public AjaxResult getInfo(@PathVariable("defBkgdId") Long defBkgdId)
    {
        return success(broadcastDefBkgdService.selectBroadcastDefBkgdByDefBkgdId(defBkgdId));
    }

    /**
     * 新增系统默认房间背景图
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:add')")
    @Log(title = "系统默认房间背景图", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated BroadcastDefBkgd broadcastDefBkgd)
    {
        return toAjax(broadcastDefBkgdService.insertBroadcastDefBkgd(broadcastDefBkgd));
    }

    /**
     * 修改系统默认房间背景图
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:edit')")
    @Log(title = "系统默认房间背景图", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastDefBkgd broadcastDefBkgd)
    {
        return toAjax(broadcastDefBkgdService.updateBroadcastDefBkgd(broadcastDefBkgd));
    }

    /**
     * 删除系统默认房间背景图
     */
    @PreAuthorize("@ss.hasPermi('broadcast:bkgd:remove')")
    @Log(title = "系统默认房间背景图", businessType = BusinessType.DELETE)
	@DeleteMapping("/{defBkgdIds}")
    public AjaxResult remove(@PathVariable Long[] defBkgdIds)
    {
        return toAjax(broadcastDefBkgdService.deleteBroadcastDefBkgdByDefBkgdIds(defBkgdIds));
    }
}
