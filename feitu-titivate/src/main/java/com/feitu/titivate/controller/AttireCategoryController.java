package com.feitu.titivate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.titivate.domain.AttireCategory;
import com.feitu.titivate.service.IAttireCategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 装扮商城类型Controller
 *
 * @author feitu
 * @date 2023-10-12
 */
@Api(tags="装扮类型")
@RestController
@RequestMapping("/titivate/category")
public class AttireCategoryController extends BaseController
{
    @Autowired
    private IAttireCategoryService attireCategoryService;

    /**
     * 查询装扮商城类型列表
     */
//    @ApiOperation("获取装扮类型列表")
    @PreAuthorize("@ss.hasPermi('titivate:category:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttireCategory attireCategory)
    {
        startPage();
        List<AttireCategory> list = attireCategoryService.selectAttireCategoryList(attireCategory);
        return getDataTable(list);
    }

    /**
     * 导出装扮商城类型列表
     */
//    @ApiOperation("导出装扮商城类型列表")
    @PreAuthorize("@ss.hasPermi('titivate:category:export')")
    @Log(title = "装扮商城类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttireCategory attireCategory)
    {
        List<AttireCategory> list = attireCategoryService.selectAttireCategoryList(attireCategory);
        ExcelUtil<AttireCategory> util = new ExcelUtil<AttireCategory>(AttireCategory.class);
        util.exportExcel(response, list, "装扮商城类型数据");
    }

    /**
     * 获取装扮商城类型详细信息
     */
//    @ApiOperation("获取装扮商城类型详细信息")
    @PreAuthorize("@ss.hasPermi('titivate:category:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(attireCategoryService.selectAttireCategoryById(id));
    }

    /**
     * 新增装扮商城类型
     */
//    @ApiOperation("新增装扮商城类型")
    @PreAuthorize("@ss.hasPermi('titivate:category:add')")
    @Log(title = "装扮商城类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttireCategory attireCategory)
    {
        return toAjax(attireCategoryService.insertAttireCategory(attireCategory));
    }

    /**
     * 修改装扮商城类型
     */
//    @ApiOperation("修改装扮商城类型")
    @PreAuthorize("@ss.hasPermi('titivate:category:edit')")
    @Log(title = "装扮商城类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttireCategory attireCategory)
    {
        return toAjax(attireCategoryService.updateAttireCategory(attireCategory));
    }

    /**
     * 删除装扮商城类型
     */
//    @ApiOperation("删除装扮商城类型")
    @PreAuthorize("@ss.hasPermi('titivate:category:remove')")
    @Log(title = "装扮商城类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attireCategoryService.deleteAttireCategoryByIds(ids));
    }

    /**
     * 获取所有的装扮类型
     * @return
     */
    @ApiOperation("获取装扮类型列表(无参)")
    @GetMapping("/all")
    public AjaxResult getCategoryShopList(){

        return AjaxResult.success(attireCategoryService.getCategoryList());
    }
}
