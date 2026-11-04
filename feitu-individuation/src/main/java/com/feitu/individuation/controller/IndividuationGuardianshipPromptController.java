package com.feitu.individuation.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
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
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.feitu.individuation.service.IIndividuationGuardianshipPromptService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 青少年模式提示语Controller
 * 
 * @author feitu
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/individuation/prompt")
public class IndividuationGuardianshipPromptController extends BaseController
{
    @Autowired
    private IIndividuationGuardianshipPromptService individuationGuardianshipPromptService;

    /**
     * 查询青少年模式提示语列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationGuardianshipPrompt individuationGuardianshipPrompt)
    {
        startPage();
        List<IndividuationGuardianshipPrompt> list = individuationGuardianshipPromptService.selectIndividuationGuardianshipPromptList(individuationGuardianshipPrompt);
        return getDataTable(list);
    }

    /**
     * 导出青少年模式提示语列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:export')")
    @Log(title = "青少年模式提示语", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationGuardianshipPrompt individuationGuardianshipPrompt)
    {
        List<IndividuationGuardianshipPrompt> list = individuationGuardianshipPromptService.selectIndividuationGuardianshipPromptList(individuationGuardianshipPrompt);
        ExcelUtil<IndividuationGuardianshipPrompt> util = new ExcelUtil<IndividuationGuardianshipPrompt>(IndividuationGuardianshipPrompt.class);
        util.exportExcel(response, list, "青少年模式提示语数据");
    }

    /**
     * 获取青少年模式提示语详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:query')")
    @GetMapping(value = "/{promptId}")
    public AjaxResult getInfo(@PathVariable("promptId") Long promptId)
    {
        return success(individuationGuardianshipPromptService.selectIndividuationGuardianshipPromptByPromptId(promptId));
    }

    /**
     * 新增青少年模式提示语
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:add')")
    @Log(title = "青少年模式提示语", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody @Validated IndividuationGuardianshipPrompt individuationGuardianshipPrompt)
    {
        return toAjax(individuationGuardianshipPromptService.insertIndividuationGuardianshipPrompt(individuationGuardianshipPrompt));
    }

    /**
     * 修改青少年模式提示语
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:edit')")
    @Log(title = "青少年模式提示语", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationGuardianshipPrompt individuationGuardianshipPrompt)
    {
        return toAjax(individuationGuardianshipPromptService.updateIndividuationGuardianshipPrompt(individuationGuardianshipPrompt));
    }

    /**
     * 删除青少年模式提示语
     */
    @PreAuthorize("@ss.hasPermi('individuation:prompt:remove')")
    @Log(title = "青少年模式提示语", businessType = BusinessType.DELETE)
	@DeleteMapping("/{promptId}")
    public AjaxResult remove(@PathVariable Long promptId)
    {
        return toAjax(individuationGuardianshipPromptService.deleteIndividuationGuardianshipPromptByPromptId(promptId));
    }
}
