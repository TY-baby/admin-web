package com.feitu.individuation.controller;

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
import com.feitu.individuation.domain.IndividuationGuardianship;
import com.feitu.individuation.service.IIndividuationGuardianshipService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 青少年监护模式Controller
 * 
 * @author LJ
 * @date 2024-01-04
 */
@RestController
@RequestMapping("/individuation/guardianship")
public class IndividuationGuardianshipController extends BaseController
{
    @Autowired
    private IIndividuationGuardianshipService individuationGuardianshipService;

    /**
     * 查询青少年监护模式列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:list')")
    @GetMapping("/list")
    public TableDataInfo list(IndividuationGuardianship individuationGuardianship)
    {
        startPage();
        List<IndividuationGuardianship> list = individuationGuardianshipService.selectIndividuationGuardianshipList(individuationGuardianship);
        return getDataTable(list);
    }

    /**
     * 导出青少年监护模式列表
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:export')")
    @Log(title = "青少年监护模式", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IndividuationGuardianship individuationGuardianship)
    {
        List<IndividuationGuardianship> list = individuationGuardianshipService.selectIndividuationGuardianshipList(individuationGuardianship);
        ExcelUtil<IndividuationGuardianship> util = new ExcelUtil<IndividuationGuardianship>(IndividuationGuardianship.class);
        util.exportExcel(response, list, "青少年监护模式数据");
    }

    /**
     * 获取青少年监护模式详细信息
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:query')")
    @GetMapping(value = "/{guardianshipId}")
    public AjaxResult getInfo(@PathVariable("guardianshipId") Long guardianshipId)
    {
        return success(individuationGuardianshipService.selectIndividuationGuardianshipByGuardianshipId(guardianshipId));
    }

    /**
     * 新增青少年监护模式
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:add')")
    @Log(title = "青少年监护模式", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IndividuationGuardianship individuationGuardianship)
    {
        return toAjax(individuationGuardianshipService.insertIndividuationGuardianship(individuationGuardianship));
    }

    /**
     * 修改青少年监护模式
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:edit')")
    @Log(title = "青少年监护模式", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IndividuationGuardianship individuationGuardianship)
    {
        return toAjax(individuationGuardianshipService.updateIndividuationGuardianship(individuationGuardianship));
    }

    /**
     * 删除青少年监护模式
     */
    @PreAuthorize("@ss.hasPermi('individuation:guardianship:remove')")
    @Log(title = "青少年监护模式", businessType = BusinessType.DELETE)
	@DeleteMapping("/{guardianshipIds}")
    public AjaxResult remove(@PathVariable Long[] guardianshipIds)
    {
        return toAjax(individuationGuardianshipService.deleteIndividuationGuardianshipByGuardianshipIds(guardianshipIds));
    }
}
