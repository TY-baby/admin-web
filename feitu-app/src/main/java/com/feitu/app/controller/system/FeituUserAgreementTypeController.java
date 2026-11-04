package com.feitu.app.controller.system;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.app.domain.FeituUserAgreementType;
import com.feitu.app.service.impl.FeituUserAgreementTypeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 协议类型Controller
 *
 * @author feitu
 * @date 2023-10-20
 */
@RestController
@RequestMapping("/homepage/userAgreement")
public class FeituUserAgreementTypeController extends BaseController {
    @Autowired
    private FeituUserAgreementTypeServiceImpl feituUserAgreementTypeService;

    /**
     * 查询协议类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituUserAgreementType feituUserAgreementType) {
        startPage();
        List<FeituUserAgreementType> list = feituUserAgreementTypeService.selectSysDictDataList(feituUserAgreementType);
        return getDataTable(list);
    }

    /**
     * 导出协议类型列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:export')")
    @Log(title = "协议类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituUserAgreementType feituUserAgreementType) {
        List<FeituUserAgreementType> list = feituUserAgreementTypeService.selectSysDictDataList(feituUserAgreementType);
        ExcelUtil<FeituUserAgreementType> util = new ExcelUtil<FeituUserAgreementType>(FeituUserAgreementType.class);
        util.exportExcel(response, list, "协议类型数据");
    }

    /**
     * 获取协议类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:query')")
    @GetMapping(value = "/{dictCode}")
    public AjaxResult getInfo(@PathVariable("dictCode") Long dictCode) {
        return success(feituUserAgreementTypeService.selectSysDictDataByDictCode(dictCode));
    }

    /**
     * 新增协议类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:add')")
    @Log(title = "协议类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituUserAgreementType feituUserAgreementType) {
        return toAjax(feituUserAgreementTypeService.insertSysDictData(feituUserAgreementType));
    }

    /**
     * 修改协议类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:edit')")
    @Log(title = "协议类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituUserAgreementType feituUserAgreementType) {
        return toAjax(feituUserAgreementTypeService.updateSysDictData(feituUserAgreementType));
    }

    /**
     * 删除协议类型
     */
    @PreAuthorize("@ss.hasPermi('homepage:userAgreement:remove')")
    @Log(title = "协议类型", businessType = BusinessType.DELETE)
    @DeleteMapping("/{dictCodes}")
    public AjaxResult remove(@PathVariable Long[] dictCodes) {
        return toAjax(feituUserAgreementTypeService.deleteSysDictDataByDictCodes(dictCodes));
    }
}
