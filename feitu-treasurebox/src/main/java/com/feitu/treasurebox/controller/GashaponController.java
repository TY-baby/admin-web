package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.service.IGashaponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 扭蛋机实体类Controller
 *
 * @author feitu
 * @date 2023-11-22
 */
@RestController
@RequestMapping("/treasurebox/gashapon")
public class GashaponController extends BaseController
{
    @Autowired
    private IGashaponService gashaponService;

    /**
     * 查询扭蛋机实体类列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:list')")
    @GetMapping("/list")
    public TableDataInfo list(Gashapon gashapon)
    {
        startPage();
        List<Gashapon> list = gashaponService.selectGashaponList(gashapon);
        return getDataTable(list);
    }

    /**
     * 导出扭蛋机实体类列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:export')")
    @Log(title = "扭蛋机实体类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Gashapon gashapon)
    {
        List<Gashapon> list = gashaponService.selectGashaponList(gashapon);
        ExcelUtil<Gashapon> util = new ExcelUtil<Gashapon>(Gashapon.class);
        util.exportExcel(response, list, "扭蛋机实体类数据");
    }

    /**
     * 获取扭蛋机实体类详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(gashaponService.selectGashaponById(id));
    }

    /**
     * 新增扭蛋机实体类
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:add')")
    @Log(title = "扭蛋机实体类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Gashapon gashapon)
    {
        return toAjax(gashaponService.insertGashapon(gashapon));
    }

    /**
     * 修改扭蛋机实体类
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:edit')")
    @Log(title = "扭蛋机实体类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Gashapon gashapon)
    {
        return toAjax(gashaponService.updateGashapon(gashapon));
    }

    /**
     * 删除扭蛋机实体类
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashapon:remove')")
    @Log(title = "扭蛋机实体类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(gashaponService.deleteGashaponByIds(ids));
    }
}
