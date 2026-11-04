package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.app.domain.FeituUserAgreement;
import com.feitu.app.service.IFeituUserAgreementService;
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
 * 用户协议Controller
 * 
 * @author feitu
 * @date 2023-10-20
 */
@RestController
@RequestMapping("/homepage/agreement")
public class FeituUserAgreementController extends BaseController
{
    @Autowired
    private IFeituUserAgreementService feituUserAgreementService;

    /**
     * 查询用户协议列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituUserAgreement feituUserAgreement)
    {
        startPage();
        List<FeituUserAgreement> list = feituUserAgreementService.selectFeituUserAgreementList(feituUserAgreement);
        return getDataTable(list);
    }

    /**
     * 导出用户协议列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:export')")
    @Log(title = "用户协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituUserAgreement feituUserAgreement)
    {
        List<FeituUserAgreement> list = feituUserAgreementService.selectFeituUserAgreementList(feituUserAgreement);
        ExcelUtil<FeituUserAgreement> util = new ExcelUtil<FeituUserAgreement>(FeituUserAgreement.class);
        util.exportExcel(response, list, "用户协议数据");
    }

    /**
     * 获取用户协议详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituUserAgreementService.selectFeituUserAgreementById(id));
    }

    /**
     * 新增用户协议
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:add')")
    @Log(title = "用户协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituUserAgreement feituUserAgreement)
    {
        return toAjax(feituUserAgreementService.insertFeituUserAgreement(feituUserAgreement));
    }

    /**
     * 修改用户协议
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:edit')")
    @Log(title = "用户协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituUserAgreement feituUserAgreement)
    {
        return toAjax(feituUserAgreementService.updateFeituUserAgreement(feituUserAgreement));
    }

    /**
     * 删除用户协议
     */
    @PreAuthorize("@ss.hasPermi('homepage:agreement:remove')")
    @Log(title = "用户协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituUserAgreementService.deleteFeituUserAgreementByIds(ids));
    }
}
