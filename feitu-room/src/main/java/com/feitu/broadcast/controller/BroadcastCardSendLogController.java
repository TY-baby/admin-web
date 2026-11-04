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
import com.feitu.broadcast.domain.BroadcastCardSendLog;
import com.feitu.broadcast.service.IBroadcastCardSendLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 热门卡赠送记录Controller
 * 
 * @author LJ
 * @date 2023-11-18
 */
@RestController
@RequestMapping("/broadcast/send")
public class BroadcastCardSendLogController extends BaseController
{
    @Autowired
    private IBroadcastCardSendLogService broadcastCardSendLogService;

    /**
     * 查询热门卡赠送记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastCardSendLog broadcastCardSendLog)
    {
        startPage();
        List<BroadcastCardSendLog> list = broadcastCardSendLogService.selectBroadcastCardSendLogList(broadcastCardSendLog);
        return getDataTable(list);
    }

    /**
     * 导出热门卡赠送记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:export')")
    @Log(title = "热门卡赠送记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastCardSendLog broadcastCardSendLog)
    {
        List<BroadcastCardSendLog> list = broadcastCardSendLogService.selectBroadcastCardSendLogList(broadcastCardSendLog);
        ExcelUtil<BroadcastCardSendLog> util = new ExcelUtil<BroadcastCardSendLog>(BroadcastCardSendLog.class);
        util.exportExcel(response, list, "热门卡赠送记录数据");
    }

    /**
     * 获取热门卡赠送记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:query')")
    @GetMapping(value = "/{cardSendId}")
    public AjaxResult getInfo(@PathVariable("cardSendId") Long cardSendId)
    {
        return success(broadcastCardSendLogService.selectBroadcastCardSendLogByCardSendId(cardSendId));
    }

    /**
     * 新增热门卡赠送记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:add')")
    @Log(title = "热门卡赠送记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastCardSendLog broadcastCardSendLog)
    {
        return toAjax(broadcastCardSendLogService.insertBroadcastCardSendLog(broadcastCardSendLog));
    }

    /**
     * 修改热门卡赠送记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:edit')")
    @Log(title = "热门卡赠送记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastCardSendLog broadcastCardSendLog)
    {
        return toAjax(broadcastCardSendLogService.updateBroadcastCardSendLog(broadcastCardSendLog));
    }

    /**
     * 删除热门卡赠送记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:send:remove')")
    @Log(title = "热门卡赠送记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{cardSendIds}")
    public AjaxResult remove(@PathVariable Long[] cardSendIds)
    {
        return toAjax(broadcastCardSendLogService.deleteBroadcastCardSendLogByCardSendIds(cardSendIds));
    }
}
