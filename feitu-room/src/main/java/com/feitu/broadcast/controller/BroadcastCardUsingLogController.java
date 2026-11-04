package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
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
import com.feitu.broadcast.domain.BroadcastCardUsingLog;
import com.feitu.broadcast.service.IBroadcastCardUsingLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 推热门记录（卡片使用记录）Controller
 * 
 * @author LJ
 * @date 2023-11-19
 */
@RestController
@RequestMapping("/broadcast/using")
public class BroadcastCardUsingLogController extends BaseController
{
    @Autowired
    private IBroadcastCardUsingLogService broadcastCardUsingLogService;

    /**
     * 查询推热门记录（卡片使用记录）列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:using:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation
    public TableDataInfo list(BroadcastCardUsingLog broadcastCardUsingLog)
    {
        startPage();
        List<BroadcastCardUsingLog> list = broadcastCardUsingLogService.selectBroadcastCardUsingLogList(broadcastCardUsingLog);
        return getDataTable(list);
    }

    /**
     * 导出推热门记录（卡片使用记录）列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:using:export')")
    @Log(title = "推热门记录（卡片使用记录）", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation
    public void export( BroadcastCardUsingLog broadcastCardUsingLog,HttpServletResponse response)
    {
        List<BroadcastCardUsingLog> list = broadcastCardUsingLogService.selectBroadcastCardUsingLogList(broadcastCardUsingLog);
        ExcelUtil<BroadcastCardUsingLog> util = new ExcelUtil<BroadcastCardUsingLog>(BroadcastCardUsingLog.class);
        util.exportExcel(response, list, "推热门记录（卡片使用记录）数据");
    }

    /**
     * 获取推热门记录（卡片使用记录）详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:using:query')")
    @GetMapping(value = "/{cardUsingId}")
    @ChackRoleAnnotation(1)
    public AjaxResult getInfo(@PathVariable("cardUsingId") Long cardUsingId,Long guildId)
    {
        return success(broadcastCardUsingLogService.selectBroadcastCardUsingLogByCardUsingId(cardUsingId));
    }

    /**
     * 推热门
     */
    @Log(title = "推热门", businessType = BusinessType.INSERT)
    @PostMapping
    @ChackRoleAnnotation
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult add(@RequestBody BroadcastCardUsingLog broadcastCardUsingLog)
    {
        return toAjax(broadcastCardUsingLogService.insertBroadcastCardUsingLog(broadcastCardUsingLog));
    }

    /**
     * 修改推热门记录（卡片使用记录）
     */
    @PreAuthorize("@ss.hasPermi('broadcast:using:edit')")
    @Log(title = "推热门记录（卡片使用记录）", businessType = BusinessType.UPDATE)
    @PutMapping
    @ChackRoleAnnotation
    public AjaxResult edit(@RequestBody BroadcastCardUsingLog broadcastCardUsingLog)
    {
        return toAjax(broadcastCardUsingLogService.updateBroadcastCardUsingLog(broadcastCardUsingLog));
    }

    /**
     * 删除推热门记录（卡片使用记录）
     */
    @PreAuthorize("@ss.hasPermi('broadcast:using:remove')")
    @Log(title = "推热门记录（卡片使用记录）", businessType = BusinessType.DELETE)
	@DeleteMapping("/{cardUsingIds}")
    @ChackRoleAnnotation(1)
    public AjaxResult remove(@PathVariable Long[] cardUsingIds,Long guild)
    {
        return toAjax(broadcastCardUsingLogService.deleteBroadcastCardUsingLogByCardUsingIds(cardUsingIds));
    }
}
