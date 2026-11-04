package com.feitu.titivate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.titivate.domain.AttireDressiup;
import com.feitu.titivate.service.IAttireDressiupService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 用户装扮记录Controller
 *
 * @author feitu
 * @date 2023-10-12
 */
@Api("装扮商城")
@RestController
@RequestMapping("/titivate/dressiup")
public class AttireDressiupController extends BaseController
{
    @Autowired
    private IAttireDressiupService attireDressiupService;

    /**
     * 查询用户装扮记录列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttireDressiup attireDressiup)
    {
        startPage();
        List<AttireDressiup> list = attireDressiupService.selectAttireDressiupList(attireDressiup);
        return getDataTable(list);
    }

    /**
     * 导出用户装扮记录列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:export')")
    @Log(title = "用户装扮记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttireDressiup attireDressiup)
    {
        List<AttireDressiup> list = attireDressiupService.selectAttireDressiupList(attireDressiup);
        ExcelUtil<AttireDressiup> util = new ExcelUtil<AttireDressiup>(AttireDressiup.class);
        util.exportExcel(response, list, "用户装扮记录数据");
    }

    /**
     * 获取用户装扮记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(attireDressiupService.selectAttireDressiupById(id));
    }

    /**
     * 新增用户装扮记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:add')")
    @Log(title = "用户装扮记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttireDressiup attireDressiup)
    {
        return toAjax(attireDressiupService.insertAttireDressiup(attireDressiup));
    }

    /**
     * 修改用户装扮记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:edit')")
    @Log(title = "用户装扮记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttireDressiup attireDressiup)
    {
        return toAjax(attireDressiupService.updateAttireDressiup(attireDressiup));
    }

    /**
     * 删除用户装扮记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:dressiup:remove')")
    @Log(title = "用户装扮记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attireDressiupService.deleteAttireDressiupByIds(ids));
    }
}
