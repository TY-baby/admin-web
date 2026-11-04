package com.feitu.noble.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.service.INobleMyPurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 拥有的贵族Controller
 *
 * @author feitu
 * @date 2023-12-14
 */
@RestController
@RequestMapping("/noble/myPurchase")
public class NobleMyPurchaseController extends BaseController
{
    @Autowired
    private INobleMyPurchaseService nobleMyPurchaseService;

    /**
     * 查询拥有的贵族列表
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(NobleMyPurchase nobleMyPurchase)
    {
        startPage();
        List<NobleMyPurchase> list = nobleMyPurchaseService.selectNobleMyPurchaseList(nobleMyPurchase);
        return getDataTable(list);
    }

    /**
     * 导出拥有的贵族列表
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:export')")
    @Log(title = "拥有的贵族", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NobleMyPurchase nobleMyPurchase)
    {
        List<NobleMyPurchase> list = nobleMyPurchaseService.selectNobleMyPurchaseList(nobleMyPurchase);
        ExcelUtil<NobleMyPurchase> util = new ExcelUtil<NobleMyPurchase>(NobleMyPurchase.class);
        util.exportExcel(response, list, "拥有的贵族数据");
    }

    /**
     * 获取拥有的贵族详细信息
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(nobleMyPurchaseService.selectNobleMyPurchaseById(id));
    }

    /**
     * 新增拥有的贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:add')")
    @Log(title = "拥有的贵族", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NobleMyPurchase nobleMyPurchase)
    {
        return toAjax(nobleMyPurchaseService.insertNobleMyPurchase(nobleMyPurchase));
    }

    /**
     * 修改拥有的贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:edit')")
    @Log(title = "拥有的贵族", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NobleMyPurchase nobleMyPurchase)
    {
        return toAjax(nobleMyPurchaseService.updateNobleMyPurchase(nobleMyPurchase));
    }

    /**
     * 删除拥有的贵族
     */
    @PreAuthorize("@ss.hasPermi('noble:myPurchase:remove')")
    @Log(title = "拥有的贵族", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(nobleMyPurchaseService.deleteNobleMyPurchaseByIds(ids));
    }
}
