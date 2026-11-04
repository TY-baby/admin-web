package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.service.IBoxrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 抽奖记录Controller
 *
 * @author feitu
 * @date 2023-11-03
 */
@RestController
@RequestMapping("/treasurebox/boxrecord")
public class BoxrecordController extends BaseController {
    @Autowired
    private IBoxrecordService boxrecordService;

    /**
     * 查询抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(Boxrecord boxrecord) {
        startPage();
        List<Boxrecord> list = boxrecordService.selectBoxrecordList(boxrecord);
        return getDataTable(list);
    }

    /**
     * 导出抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:export')")
    @Log(title = "抽奖记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Boxrecord boxrecord) {
        List<Boxrecord> list = boxrecordService.selectBoxrecordList(boxrecord);
        ExcelUtil<Boxrecord> util = new ExcelUtil<Boxrecord>(Boxrecord.class);
        util.exportExcel(response, list, "抽奖记录数据");
    }

    /**
     * 获取抽奖记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(boxrecordService.selectBoxrecordById(id));
    }

    /**
     * 新增抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:add')")
    @Log(title = "抽奖记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Boxrecord boxrecord) {
        return toAjax(boxrecordService.insertBoxrecord(boxrecord));
    }

    /**
     * 修改抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:edit')")
    @Log(title = "抽奖记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Boxrecord boxrecord) {
        return toAjax(boxrecordService.updateBoxrecord(boxrecord));
    }

    /**
     * 删除抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxrecord:remove')")
    @Log(title = "抽奖记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(boxrecordService.deleteBoxrecordByIds(ids));
    }

}
