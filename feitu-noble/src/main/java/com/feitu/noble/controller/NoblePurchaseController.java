package com.feitu.noble.controller;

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
import com.feitu.noble.domain.NoblePurchase;
import com.feitu.noble.service.INoblePurchaseService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 贵族消费记录Controller
 * 
 * @author feitu
 * @date 2023-11-03
 */
@RestController
@RequestMapping("/noble/purchase")
public class NoblePurchaseController extends BaseController
{
    @Autowired
    private INoblePurchaseService noblePurchaseService;

    /**
     * 查询贵族消费记录列表
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:list')")
    @GetMapping("/list")
    public TableDataInfo list(NoblePurchase noblePurchase)
    {
        startPage();
        List<NoblePurchase> list = noblePurchaseService.selectNoblePurchaseList(noblePurchase);
        return getDataTable(list);
    }

    /**
     * 导出贵族消费记录列表
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:export')")
    @Log(title = "贵族消费记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, NoblePurchase noblePurchase)
    {
        List<NoblePurchase> list = noblePurchaseService.selectNoblePurchaseList(noblePurchase);
        ExcelUtil<NoblePurchase> util = new ExcelUtil<NoblePurchase>(NoblePurchase.class);
        util.exportExcel(response, list, "贵族消费记录数据");
    }

    /**
     * 获取贵族消费记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:query')")
    @GetMapping(value = "/{purchaseId}")
    public AjaxResult getInfo(@PathVariable("purchaseId") Long purchaseId)
    {
        return success(noblePurchaseService.selectNoblePurchaseByPurchaseId(purchaseId));
    }

    /**
     * 新增贵族消费记录
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:add')")
    @Log(title = "贵族消费记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody NoblePurchase noblePurchase)
    {
        return toAjax(noblePurchaseService.insertNoblePurchase(noblePurchase));
    }

    /**
     * 修改贵族消费记录
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:edit')")
    @Log(title = "贵族消费记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody NoblePurchase noblePurchase)
    {
        return toAjax(noblePurchaseService.updateNoblePurchase(noblePurchase));
    }

    /**
     * 删除贵族消费记录
     */
    @PreAuthorize("@ss.hasPermi('noble:purchase:remove')")
    @Log(title = "贵族消费记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{purchaseIds}")
    public AjaxResult remove(@PathVariable Long[] purchaseIds)
    {
        return toAjax(noblePurchaseService.deleteNoblePurchaseByPurchaseIds(purchaseIds));
    }
}
