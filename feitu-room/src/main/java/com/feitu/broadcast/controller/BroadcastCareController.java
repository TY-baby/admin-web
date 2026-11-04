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
import com.feitu.broadcast.domain.BroadcastCare;
import com.feitu.broadcast.service.IBroadcastCareService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 关注Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/care")
public class BroadcastCareController extends BaseController
{
    @Autowired
    private IBroadcastCareService broadcastCareService;

    /**
     * 查询关注列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastCare broadcastCare)
    {
        startPage();
        List<BroadcastCare> list = broadcastCareService.selectBroadcastCareList(broadcastCare);
        return getDataTable(list);
    }

    /**
     * 导出关注列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:export')")
    @Log(title = "关注", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastCare broadcastCare)
    {
        List<BroadcastCare> list = broadcastCareService.selectBroadcastCareList(broadcastCare);
        ExcelUtil<BroadcastCare> util = new ExcelUtil<BroadcastCare>(BroadcastCare.class);
        util.exportExcel(response, list, "关注数据");
    }

    /**
     * 获取关注详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:query')")
    @GetMapping(value = "/{careId}")
    public AjaxResult getInfo(@PathVariable("careId") Long careId)
    {
        return success(broadcastCareService.selectBroadcastCareByCareId(careId));
    }

    /**
     * 新增关注
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:add')")
    @Log(title = "关注", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastCare broadcastCare)
    {
        return toAjax(broadcastCareService.insertBroadcastCare(broadcastCare));
    }

    /**
     * 修改关注
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:edit')")
    @Log(title = "关注", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastCare broadcastCare)
    {
        return toAjax(broadcastCareService.updateBroadcastCare(broadcastCare));
    }

    /**
     * 删除关注
     */
    @PreAuthorize("@ss.hasPermi('broadcast:care:remove')")
    @Log(title = "关注", businessType = BusinessType.DELETE)
	@DeleteMapping("/{careIds}")
    public AjaxResult remove(@PathVariable Long[] careIds)
    {
        return toAjax(broadcastCareService.deleteBroadcastCareByCareIds(careIds));
    }
}
