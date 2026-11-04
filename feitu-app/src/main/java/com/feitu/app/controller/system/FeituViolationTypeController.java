package com.feitu.app.controller.system;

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
import com.feitu.app.domain.FeituViolationType;
import com.feitu.app.service.IFeituViolationTypeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 违规类型Controller
 * 
 * @author feitu
 * @date 2023-10-21
 */
@RestController
@RequestMapping("/homepage/violationtype")
public class FeituViolationTypeController extends BaseController
{
    @Autowired
    private IFeituViolationTypeService feituViolationTypeService;

    /**
     * 查询违规类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituViolationType feituViolationType)
    {
        startPage();
        List<FeituViolationType> list = feituViolationTypeService.selectFeituViolationTypeList(feituViolationType);
        return getDataTable(list);
    }

    /**
     * 导出违规类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:export')")
    @Log(title = "违规类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituViolationType feituViolationType)
    {
        List<FeituViolationType> list = feituViolationTypeService.selectFeituViolationTypeList(feituViolationType);
        ExcelUtil<FeituViolationType> util = new ExcelUtil<FeituViolationType>(FeituViolationType.class);
        util.exportExcel(response, list, "违规类型数据");
    }

    /**
     * 获取违规类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituViolationTypeService.selectFeituViolationTypeById(id));
    }

    /**
     * 新增违规类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:add')")
    @Log(title = "违规类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituViolationType feituViolationType)
    {
        return toAjax(feituViolationTypeService.insertFeituViolationType(feituViolationType));
    }

    /**
     * 修改违规类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:edit')")
    @Log(title = "违规类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituViolationType feituViolationType)
    {
        return toAjax(feituViolationTypeService.updateFeituViolationType(feituViolationType));
    }

    /**
     * 删除违规类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:violationtype:remove')")
    @Log(title = "违规类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituViolationTypeService.deleteFeituViolationTypeByIds(ids));
    }
}
