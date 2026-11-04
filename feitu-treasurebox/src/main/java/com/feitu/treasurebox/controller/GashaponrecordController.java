package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Gashaponrecord;
import com.feitu.treasurebox.service.IGashaponrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.Serializable;
import java.util.List;

/**
 * 扭蛋机抽奖记录Controller
 *
 * @author feitu
 * @date 2023-11-22
 */
@RestController
@RequestMapping("/treasurebox/gashaponrecord")
public class GashaponrecordController extends BaseController implements Serializable
{
    @Autowired
    private IGashaponrecordService gashaponrecordService;

    /**
     * 查询扭蛋机抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(Gashaponrecord gashaponrecord)
    {
        startPage();
        List<Gashaponrecord> list = gashaponrecordService.selectGashaponrecordList(gashaponrecord);
        return getDataTable(list);
    }

    /**
     * 导出扭蛋机抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:export')")
    @Log(title = "扭蛋机抽奖记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Gashaponrecord gashaponrecord)
    {
        List<Gashaponrecord> list = gashaponrecordService.selectGashaponrecordList(gashaponrecord);
        ExcelUtil<Gashaponrecord> util = new ExcelUtil<Gashaponrecord>(Gashaponrecord.class);
        util.exportExcel(response, list, "扭蛋机抽奖记录数据");
    }

    /**
     * 获取扭蛋机抽奖记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(gashaponrecordService.selectGashaponrecordById(id));
    }

    /**
     * 新增扭蛋机抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:add')")
    @Log(title = "扭蛋机抽奖记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Gashaponrecord gashaponrecord)
    {
        return toAjax(gashaponrecordService.insertGashaponrecord(gashaponrecord));
    }

    /**
     * 修改扭蛋机抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:edit')")
    @Log(title = "扭蛋机抽奖记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Gashaponrecord gashaponrecord)
    {
        return toAjax(gashaponrecordService.updateGashaponrecord(gashaponrecord));
    }

    /**
     * 删除扭蛋机抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponrecord:remove')")
    @Log(title = "扭蛋机抽奖记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(gashaponrecordService.deleteGashaponrecordByIds(ids));
    }
}
