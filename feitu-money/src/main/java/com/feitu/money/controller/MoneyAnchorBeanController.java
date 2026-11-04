package com.feitu.money.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.money.domain.MoneyAnchorBeanRecord;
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
import com.feitu.money.domain.MoneyAnchorBean;
import com.feitu.money.service.IMoneyAnchorBeanService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主播收益Controller
 *
 * @author feitu
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/money/MoneyAnchorBean")
public class MoneyAnchorBeanController extends BaseController
{
    @Autowired
    private IMoneyAnchorBeanService moneyAnchorBeanService;

    /**
     * 查询主播收益列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyAnchorBean moneyAnchorBean)
    {
        startPage();
        List<MoneyAnchorBean> list = moneyAnchorBeanService.selectMoneyAnchorBeanList(moneyAnchorBean);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBeanRecord:list')")
    @GetMapping("/anchorList")
    public TableDataInfo anchorlist(MoneyAnchorBean moneyAnchorBean)
    {
        startPage();
        List<MoneyAnchorBeanRecord> list = moneyAnchorBeanService.selectMoneyAnchorBeanRecordList(moneyAnchorBean);
        return getDataTable(list);
    }

    /**
     * 导出主播收益列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:export')")
    @Log(title = "主播收益", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyAnchorBean moneyAnchorBean)
    {
        List<MoneyAnchorBean> list = moneyAnchorBeanService.selectMoneyAnchorBeanList(moneyAnchorBean);
        ExcelUtil<MoneyAnchorBean> util = new ExcelUtil<MoneyAnchorBean>(MoneyAnchorBean.class);
        util.exportExcel(response, list, "主播收益数据");
    }

    /**
     * 获取主播收益详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyAnchorBeanService.selectMoneyAnchorBeanById(id));
    }

    /**
     * 新增主播收益
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:add')")
    @Log(title = "主播收益", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyAnchorBean moneyAnchorBean)
    {
        return toAjax(moneyAnchorBeanService.insertMoneyAnchorBean(moneyAnchorBean));
    }

    /**
     * 修改主播收益
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:edit')")
    @Log(title = "主播收益", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyAnchorBean moneyAnchorBean)
    {
        return toAjax(moneyAnchorBeanService.updateMoneyAnchorBean(moneyAnchorBean));
    }

    /**
     * 删除主播收益
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyAnchorBean:remove')")
    @Log(title = "主播收益", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyAnchorBeanService.deleteMoneyAnchorBeanByIds(ids));
    }
}
