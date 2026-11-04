package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Gashaponguarantee;
import com.feitu.treasurebox.service.IGashaponguaranteeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 扭蛋机保底Controller
 *
 * @author feitu
 * @date 2024-01-16
 */
@RestController
@RequestMapping("/treasurebox/gashaponguarantee")
public class GashaponguaranteeController extends BaseController
{
    @Autowired
    private IGashaponguaranteeService gashaponguaranteeService;

    /**
     * 查询扭蛋机保底列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:list')")
    @GetMapping("/list")
    public TableDataInfo list(Gashaponguarantee gashaponguarantee)
    {
        startPage();
        List<Gashaponguarantee> list = gashaponguaranteeService.selectGashaponguaranteeList(gashaponguarantee);
        return getDataTable(list);
    }

    /**
     * 导出扭蛋机保底列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:export')")
    @Log(title = "扭蛋机保底", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Gashaponguarantee gashaponguarantee)
    {
        List<Gashaponguarantee> list = gashaponguaranteeService.selectGashaponguaranteeList(gashaponguarantee);
        ExcelUtil<Gashaponguarantee> util = new ExcelUtil<Gashaponguarantee>(Gashaponguarantee.class);
        util.exportExcel(response, list, "扭蛋机保底数据");
    }

    /**
     * 获取扭蛋机保底详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(gashaponguaranteeService.selectGashaponguaranteeById(id));
    }

    /**
     * 新增扭蛋机保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:add')")
    @Log(title = "扭蛋机保底", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Gashaponguarantee gashaponguarantee)
    {
        return toAjax(gashaponguaranteeService.insertGashaponguarantee(gashaponguarantee));
    }

    /**
     * 修改扭蛋机保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:edit')")
    @Log(title = "扭蛋机保底", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Gashaponguarantee gashaponguarantee)
    {
        return toAjax(gashaponguaranteeService.updateGashaponguarantee(gashaponguarantee));
    }

    /**
     * 删除扭蛋机保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:gashaponguarantee:remove')")
    @Log(title = "扭蛋机保底", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(gashaponguaranteeService.deleteGashaponguaranteeByIds(ids));
    }
}
