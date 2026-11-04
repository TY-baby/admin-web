package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituGradeType;
import com.feitu.app.service.IFeituGradeTypeService;
import com.feitu.common.utils.poi.ExcelUtil;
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
import com.feitu.common.core.page.TableDataInfo;

/**
 * 等级类型Controller
 * 
 * @author feitu
 * @date 2023-10-28
 */
@RestController
@RequestMapping("/homepage/gradeType")
public class FeituGradeTypeController extends BaseController
{
    @Autowired
    private IFeituGradeTypeService feituGradeTypeService;

    /**
     * 查询等级类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituGradeType feituGradeType)
    {
        startPage();
        List<FeituGradeType> list = feituGradeTypeService.selectFeituGradeTypeList(feituGradeType);
        return getDataTable(list);
    }

    /**
     * 导出等级类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:export')")
    @Log(title = "等级类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituGradeType feituGradeType)
    {
        List<FeituGradeType> list = feituGradeTypeService.selectFeituGradeTypeList(feituGradeType);
        ExcelUtil<FeituGradeType> util = new ExcelUtil<FeituGradeType>(FeituGradeType.class);
        util.exportExcel(response, list, "等级类型数据");
    }

    /**
     * 获取等级类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituGradeTypeService.selectFeituGradeTypeById(id));
    }

    /**
     * 新增等级类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:add')")
    @Log(title = "等级类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituGradeType feituGradeType)
    {
        return toAjax(feituGradeTypeService.insertFeituGradeType(feituGradeType));
    }

    /**
     * 修改等级类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:edit')")
    @Log(title = "等级类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituGradeType feituGradeType)
    {
        return toAjax(feituGradeTypeService.updateFeituGradeType(feituGradeType));
    }

    /**
     * 删除等级类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:gradeType:remove')")
    @Log(title = "等级类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituGradeTypeService.deleteFeituGradeTypeByIds(ids));
    }
}
