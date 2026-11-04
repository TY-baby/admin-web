package com.feitu.app.controller.system;

import com.feitu.app.domain.FeituInformationArtificialExamine;
import com.feitu.app.service.IFeituInformationArtificialExamineService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 个人信息人工审核Controller
 *
 * @author feitu
 * @date 2023-11-25
 */
@RestController
@RequestMapping("/examine/examine")
public class FeituInformationArtificialExamineController extends BaseController
{
    @Autowired
    private IFeituInformationArtificialExamineService feituInformationArtificialExamineService;

    /**
     * 查询个人信息人工审核列表
     */
    @PreAuthorize("@ss.hasPermi('examine:examine:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituInformationArtificialExamine feituInformationArtificialExamine)
    {
        startPage();
        List<FeituInformationArtificialExamine> list = feituInformationArtificialExamineService.selectFeituInformationArtificialExamineList(feituInformationArtificialExamine);
        return getDataTable(list);
    }

    /**
     * 导出个人信息人工审核列表
     */
    @PreAuthorize("@ss.hasPermi('examine:examine:export')")
    @Log(title = "个人信息人工审核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituInformationArtificialExamine feituInformationArtificialExamine)
    {
        List<FeituInformationArtificialExamine> list = feituInformationArtificialExamineService.selectFeituInformationArtificialExamineList(feituInformationArtificialExamine);
        ExcelUtil<FeituInformationArtificialExamine> util = new ExcelUtil<FeituInformationArtificialExamine>(FeituInformationArtificialExamine.class);
        util.exportExcel(response, list, "个人信息人工审核数据");
    }

    /**
     * 获取个人信息人工审核详细信息
     */
    @PreAuthorize("@ss.hasPermi('examine:examine:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituInformationArtificialExamineService.selectFeituInformationArtificialExamineById(id));
    }

    /**
     * 新增个人信息人工审核
     */
    @PreAuthorize("@ss.hasPermi('examine:examine:add')")
    @Log(title = "个人信息人工审核", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituInformationArtificialExamine feituInformationArtificialExamine)
    {
        return toAjax(feituInformationArtificialExamineService.insertFeituInformationArtificialExamine(feituInformationArtificialExamine));
    }

    /**
     * 修改个人信息人工审核
     */
//    @PreAuthorize("@ss.hasPermi('examine:examine:edit')")
    @Log(title = "个人信息人工审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituInformationArtificialExamine feituInformationArtificialExamine)
    {
        return toAjax(feituInformationArtificialExamineService.updateFeituInformationArtificialExamine(feituInformationArtificialExamine));
    }

    /**
     * 删除个人信息人工审核
     */
    @PreAuthorize("@ss.hasPermi('examine:examine:remove')")
    @Log(title = "个人信息人工审核", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituInformationArtificialExamineService.deleteFeituInformationArtificialExamineByIds(ids));
    }
}
