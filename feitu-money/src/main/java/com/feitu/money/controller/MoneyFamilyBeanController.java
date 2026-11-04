package com.feitu.money.controller;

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
import com.feitu.money.domain.MoneyFamilyBean;
import com.feitu.money.service.IMoneyFamilyBeanService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 家族账号金豆Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyFamilyBean")
public class MoneyFamilyBeanController extends BaseController
{
    @Autowired
    private IMoneyFamilyBeanService moneyFamilyBeanService;

    /**
     * 查询家族账号金豆列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyFamilyBean moneyFamilyBean)
    {
        startPage();
        List<MoneyFamilyBean> list = moneyFamilyBeanService.selectMoneyFamilyBeanList(moneyFamilyBean);
        return getDataTable(list);
    }

    /**
     * 导出家族账号金豆列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:export')")
    @Log(title = "家族账号金豆", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyFamilyBean moneyFamilyBean)
    {
        List<MoneyFamilyBean> list = moneyFamilyBeanService.selectMoneyFamilyBeanList(moneyFamilyBean);
        ExcelUtil<MoneyFamilyBean> util = new ExcelUtil<MoneyFamilyBean>(MoneyFamilyBean.class);
        util.exportExcel(response, list, "家族账号金豆数据");
    }

    /**
     * 获取家族账号金豆详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyFamilyBeanService.selectMoneyFamilyBeanById(id));
    }

    /**
     * 新增家族账号金豆
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:add')")
    @Log(title = "家族账号金豆", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyFamilyBean moneyFamilyBean)
    {
        return toAjax(moneyFamilyBeanService.insertMoneyFamilyBean(moneyFamilyBean));
    }

    /**
     * 修改家族账号金豆
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:edit')")
    @Log(title = "家族账号金豆", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyFamilyBean moneyFamilyBean)
    {
        return toAjax(moneyFamilyBeanService.updateMoneyFamilyBean(moneyFamilyBean));
    }

    /**
     * 删除家族账号金豆
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyFamilyBean:remove')")
    @Log(title = "家族账号金豆", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyFamilyBeanService.deleteMoneyFamilyBeanByIds(ids));
    }
}
