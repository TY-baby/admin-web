package com.feitu.app.controller.system;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituClassification;
import com.feitu.app.service.IFeituClassificationService;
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
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主页分类Controller
 * 
 * @author feitu
 * @date 2023-10-16
 */
@RestController
@RequestMapping("/homepage/classification")
public class FeituClassificationController extends BaseController
{
    @Autowired
    private IFeituClassificationService feituClassificationService;

    /**
     * 查询主页分类列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituClassification feituClassification)
    {
        startPage();
        List<FeituClassification> list = feituClassificationService.selectFeituClassificationList(feituClassification);
        return getDataTable(list);
    }

    /**
     * 导出主页分类列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:export')")
    @Log(title = "主页分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituClassification feituClassification)
    {
        List<FeituClassification> list = feituClassificationService.selectFeituClassificationList(feituClassification);
        ExcelUtil<FeituClassification> util = new ExcelUtil<FeituClassification>(FeituClassification.class);
        util.exportExcel(response, list, "主页分类数据");
    }

    /**
     * 获取主页分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituClassificationService.selectFeituClassificationById(id));
    }

    /**
     * 新增主页分类
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:add')")
    @Log(title = "主页分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituClassification feituClassification)
    {
        feituClassification.setUpdateTime(new Date());
        return toAjax(feituClassificationService.insertFeituClassification(feituClassification));
    }

    /**
     * 修改主页分类
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:edit')")
    @Log(title = "主页分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituClassification feituClassification)
    {
        return toAjax(feituClassificationService.updateFeituClassification(feituClassification));
    }

    /**
     * 删除主页分类
     */
    @PreAuthorize("@ss.hasPermi('homepage:classification:remove')")
    @Log(title = "主页分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituClassificationService.deleteFeituClassificationByIds(ids));
    }
}
