package com.feitu.operate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.operate.domain.BroadcastRecord;
import com.feitu.operate.service.IBroadcastRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 开播记录
 *
 * @author feitu
 * @date 2023-12-05
 */
@RestController
@RequestMapping("/operate/broadcastRecord")
public class BroadcastRecordController extends BaseController
{
    @Autowired
    private IBroadcastRecordService broadcastRecordService;

    /**
     * 查询实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastRecord broadcastRecord)
    {
        startPage();
        List<BroadcastRecord> list = broadcastRecordService.selectBroadcastRecordList(broadcastRecord);
        return getDataTable(list);
    }

    /**
     * 导出实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:export')")
    @Log(title = "实时数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastRecord broadcastRecord)
    {
        List<BroadcastRecord> list = broadcastRecordService.selectBroadcastRecordList(broadcastRecord);
        ExcelUtil<BroadcastRecord> util = new ExcelUtil<BroadcastRecord>(BroadcastRecord.class);
        util.exportExcel(response, list, "实时数据数据");
    }

    /**
     * 获取实时数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(broadcastRecordService.selectBroadcastRecordById(id));
    }

    /**
     * 新增实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:add')")
    @Log(title = "实时数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastRecord broadcastRecord)
    {
        return toAjax(broadcastRecordService.insertBroadcastRecord(broadcastRecord));
    }

    /**
     * 修改实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:edit')")
    @Log(title = "实时数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastRecord broadcastRecord)
    {
        return toAjax(broadcastRecordService.updateBroadcastRecord(broadcastRecord));
    }

    /**
     * 删除实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:broadcastRecord:remove')")
    @Log(title = "实时数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(broadcastRecordService.deleteBroadcastRecordByIds(ids));
    }
}
