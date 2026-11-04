package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituUserGrade;
import com.feitu.app.service.IFeituUserGradeService;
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
 * 用户等级Controller
 * 
 * @author feitu
 * @date 2023-10-28
 */
@RestController
@RequestMapping("/homepage/grade")
public class FeituUserGradeController extends BaseController
{
    @Autowired
    private IFeituUserGradeService feituUserGradeService;

    /**
     * 查询用户等级列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituUserGrade feituUserGrade)
    {
        startPage();
        List<FeituUserGrade> list = feituUserGradeService.selectFeituUserGradeList(feituUserGrade);
        return getDataTable(list);
    }

    /**
     * 导出用户等级列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:export')")
    @Log(title = "用户等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituUserGrade feituUserGrade)
    {
        List<FeituUserGrade> list = feituUserGradeService.selectFeituUserGradeList(feituUserGrade);
        ExcelUtil<FeituUserGrade> util = new ExcelUtil<FeituUserGrade>(FeituUserGrade.class);
        util.exportExcel(response, list, "用户等级数据");
    }

    /**
     * 获取用户等级详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituUserGradeService.selectFeituUserGradeById(id));
    }

    /**
     * 新增用户等级
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:add')")
    @Log(title = "用户等级", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituUserGrade feituUserGrade)
    {
        return toAjax(feituUserGradeService.insertFeituUserGrade(feituUserGrade));
    }

    /**
     * 修改用户等级
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:edit')")
    @Log(title = "用户等级", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituUserGrade feituUserGrade)
    {
        return toAjax(feituUserGradeService.updateFeituUserGrade(feituUserGrade));
    }

    /**
     * 删除用户等级
     */
    @PreAuthorize("@ss.hasPermi('homepage:grade:remove')")
    @Log(title = "用户等级", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituUserGradeService.deleteFeituUserGradeByIds(ids));
    }
}
