package com.feitu.titivate.controller;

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
import com.feitu.titivate.domain.AttirePurchase;
import com.feitu.titivate.service.IAttirePurchaseService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 装扮购买记录Controller
 * 
 * @author feitu
 * @date 2023-10-12
 */
@RestController
@RequestMapping("/titivate/purchase")
public class AttirePurchaseController extends BaseController
{
    @Autowired
    private IAttirePurchaseService attirePurchaseService;

    /**
     * 查询装扮购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttirePurchase attirePurchase)
    {
        startPage();
        List<AttirePurchase> list = attirePurchaseService.selectAttirePurchaseList(attirePurchase);
        return getDataTable(list);
    }

    /**
     * 导出装扮购买记录列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:export')")
    @Log(title = "装扮购买记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttirePurchase attirePurchase)
    {
        List<AttirePurchase> list = attirePurchaseService.selectAttirePurchaseList(attirePurchase);
        ExcelUtil<AttirePurchase> util = new ExcelUtil<AttirePurchase>(AttirePurchase.class);
        util.exportExcel(response, list, "装扮购买记录数据");
    }

    /**
     * 获取装扮购买记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(attirePurchaseService.selectAttirePurchaseById(id));
    }

    /**
     * 新增装扮购买记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:add')")
    @Log(title = "装扮购买记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttirePurchase attirePurchase)
    {
        return toAjax(attirePurchaseService.insertAttirePurchase(attirePurchase));
    }

    /**
     * 修改装扮购买记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:edit')")
    @Log(title = "装扮购买记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttirePurchase attirePurchase)
    {
        return toAjax(attirePurchaseService.updateAttirePurchase(attirePurchase));
    }

    /**
     * 删除装扮购买记录
     */
    @PreAuthorize("@ss.hasPermi('titivate:purchase:remove')")
    @Log(title = "装扮购买记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attirePurchaseService.deleteAttirePurchaseByIds(ids));
    }
}
