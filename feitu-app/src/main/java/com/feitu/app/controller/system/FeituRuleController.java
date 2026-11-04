package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituRule;
import com.feitu.app.service.IFeituRuleService;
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
 * 活动规则管理Controller
 *
 * @author feitu
 * @date 2023-10-20
 */
@RestController
@RequestMapping("/homepage/rule")
public class FeituRuleController extends BaseController {
    @Autowired
    private IFeituRuleService feituRuleService;

    /**
     * 查询活动规则管理列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituRule feituRule) {
        startPage();
        List<FeituRule> list = feituRuleService.selectFeituRuleList(feituRule);
        return getDataTable(list);
    }

    /**
     * 导出活动规则管理列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:export')")
    @Log(title = "活动规则管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituRule feituRule) {
        List<FeituRule> list = feituRuleService.selectFeituRuleList(feituRule);
        ExcelUtil<FeituRule> util = new ExcelUtil<FeituRule>(FeituRule.class);
        util.exportExcel(response, list, "活动规则管理数据");
    }

    /**
     * 获取活动规则管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(feituRuleService.selectFeituRuleById(id));
    }

    /**
     * 新增活动规则管理
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:add')")
    @Log(title = "活动规则管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituRule feituRule) {
        return toAjax(feituRuleService.insertFeituRule(feituRule));
    }

    /**
     * 修改活动规则管理
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:edit')")
    @Log(title = "活动规则管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituRule feituRule) {
        return toAjax(feituRuleService.updateFeituRule(feituRule));
    }

    /**
     * 删除活动规则管理
     */
    @PreAuthorize("@ss.hasPermi('homepage:rule:remove')")
    @Log(title = "活动规则管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(feituRuleService.deleteFeituRuleByIds(ids));
    }
}
