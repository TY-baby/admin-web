package com.feitu.treasurebox.controller;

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
import com.feitu.treasurebox.domain.GlobalGuarantee;
import com.feitu.treasurebox.service.IGlobalGuaranteeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 扭蛋机全局保底Controller
 * 
 * @author feitu
 * @date 2024-01-23
 */
@RestController
@RequestMapping("/treasurebox/GlobalGuarantee")
public class GlobalGuaranteeController extends BaseController
{
    @Autowired
    private IGlobalGuaranteeService globalGuaranteeService;

    /**
     * 查询扭蛋机全局保底列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:list')")
    @GetMapping("/list")
    public TableDataInfo list(GlobalGuarantee globalGuarantee)
    {
        startPage();
        List<GlobalGuarantee> list = globalGuaranteeService.selectGlobalGuaranteeList(globalGuarantee);
        return getDataTable(list);
    }

    /**
     * 导出扭蛋机全局保底列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:export')")
    @Log(title = "扭蛋机全局保底", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GlobalGuarantee globalGuarantee)
    {
        List<GlobalGuarantee> list = globalGuaranteeService.selectGlobalGuaranteeList(globalGuarantee);
        ExcelUtil<GlobalGuarantee> util = new ExcelUtil<GlobalGuarantee>(GlobalGuarantee.class);
        util.exportExcel(response, list, "扭蛋机全局保底数据");
    }

    /**
     * 获取扭蛋机全局保底详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(globalGuaranteeService.selectGlobalGuaranteeById(id));
    }

    /**
     * 新增扭蛋机全局保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:add')")
    @Log(title = "扭蛋机全局保底", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GlobalGuarantee globalGuarantee)
    {
        return toAjax(globalGuaranteeService.insertGlobalGuarantee(globalGuarantee));
    }

    /**
     * 修改扭蛋机全局保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:edit')")
    @Log(title = "扭蛋机全局保底", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GlobalGuarantee globalGuarantee)
    {
        return toAjax(globalGuaranteeService.updateGlobalGuarantee(globalGuarantee));
    }

    /**
     * 删除扭蛋机全局保底
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:GlobalGuarantee:remove')")
    @Log(title = "扭蛋机全局保底", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(globalGuaranteeService.deleteGlobalGuaranteeByIds(ids));
    }
}
