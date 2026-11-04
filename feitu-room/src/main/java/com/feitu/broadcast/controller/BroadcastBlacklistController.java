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
import com.feitu.broadcast.domain.BroadcastBlacklist;
import com.feitu.broadcast.service.IBroadcastBlacklistService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 房间黑名单Controller
 * 
 * @author LJ
 * @date 2023-12-26
 */
@RestController
@RequestMapping("/broadcast/blacklist")
public class BroadcastBlacklistController extends BaseController
{
    @Autowired
    private IBroadcastBlacklistService broadcastBlacklistService;

    /**
     * 查询房间黑名单列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastBlacklist broadcastBlacklist)
    {
        startPage();
        List<BroadcastBlacklist> list = broadcastBlacklistService.selectBroadcastBlacklistList(broadcastBlacklist);
        return getDataTable(list);
    }

    /**
     * 导出房间黑名单列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:export')")
    @Log(title = "房间黑名单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastBlacklist broadcastBlacklist)
    {
        List<BroadcastBlacklist> list = broadcastBlacklistService.selectBroadcastBlacklistList(broadcastBlacklist);
        ExcelUtil<BroadcastBlacklist> util = new ExcelUtil<BroadcastBlacklist>(BroadcastBlacklist.class);
        util.exportExcel(response, list, "房间黑名单数据");
    }

    /**
     * 获取房间黑名单详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:query')")
    @GetMapping(value = "/{blacklistId}")
    public AjaxResult getInfo(@PathVariable("blacklistId") Long blacklistId)
    {
        return success(broadcastBlacklistService.selectBroadcastBlacklistByBlacklistId(blacklistId));
    }

    /**
     * 新增房间黑名单
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:add')")
    @Log(title = "房间黑名单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastBlacklist broadcastBlacklist)
    {
        return toAjax(broadcastBlacklistService.insertBroadcastBlacklist(broadcastBlacklist));
    }

    /**
     * 修改房间黑名单
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:edit')")
    @Log(title = "房间黑名单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastBlacklist broadcastBlacklist)
    {
        return toAjax(broadcastBlacklistService.updateBroadcastBlacklist(broadcastBlacklist));
    }

    /**
     * 删除房间黑名单
     */
    @PreAuthorize("@ss.hasPermi('broadcast:blacklist:remove')")
    @Log(title = "房间黑名单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{blacklistIds}")
    public AjaxResult remove(@PathVariable Long[] blacklistIds)
    {
        return toAjax(broadcastBlacklistService.deleteBroadcastBlacklistByBlacklistIds(blacklistIds));
    }
}
