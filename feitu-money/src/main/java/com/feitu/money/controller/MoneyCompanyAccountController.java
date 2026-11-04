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
import com.feitu.money.domain.MoneyCompanyAccount;
import com.feitu.money.service.IMoneyCompanyAccountService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公司账户Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyCompanyAccount")
public class MoneyCompanyAccountController extends BaseController
{
    @Autowired
    private IMoneyCompanyAccountService moneyCompanyAccountService;

    /**
     * 查询公司账户列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyCompanyAccount moneyCompanyAccount)
    {
        startPage();
        List<MoneyCompanyAccount> list = moneyCompanyAccountService.selectMoneyCompanyAccountList(moneyCompanyAccount);
        return getDataTable(list);
    }

    /**
     * 导出公司账户列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:export')")
    @Log(title = "公司账户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyCompanyAccount moneyCompanyAccount)
    {
        List<MoneyCompanyAccount> list = moneyCompanyAccountService.selectMoneyCompanyAccountList(moneyCompanyAccount);
        ExcelUtil<MoneyCompanyAccount> util = new ExcelUtil<MoneyCompanyAccount>(MoneyCompanyAccount.class);
        util.exportExcel(response, list, "公司账户数据");
    }

    /**
     * 获取公司账户详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyCompanyAccountService.selectMoneyCompanyAccountById(id));
    }

    /**
     * 新增公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:add')")
    @Log(title = "公司账户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyCompanyAccount moneyCompanyAccount)
    {
        return toAjax(moneyCompanyAccountService.insertMoneyCompanyAccount(moneyCompanyAccount));
    }

    /**
     * 修改公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:edit')")
    @Log(title = "公司账户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyCompanyAccount moneyCompanyAccount)
    {
        return toAjax(moneyCompanyAccountService.updateMoneyCompanyAccount(moneyCompanyAccount));
    }

    /**
     * 删除公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyAccount:remove')")
    @Log(title = "公司账户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyCompanyAccountService.deleteMoneyCompanyAccountByIds(ids));
    }
}
