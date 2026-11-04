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
import com.feitu.money.domain.MoneyCompanyIncomeLog;
import com.feitu.money.service.IMoneyCompanyIncomeLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公司账户记录Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyCompanyIncomeLog")
public class MoneyCompanyIncomeLogController extends BaseController
{
    @Autowired
    private IMoneyCompanyIncomeLogService moneyCompanyIncomeLogService;

    /**
     * 查询公司账户记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyCompanyIncomeLog moneyCompanyIncomeLog)
    {
        startPage();
        List<MoneyCompanyIncomeLog> list = moneyCompanyIncomeLogService.selectMoneyCompanyIncomeLogList(moneyCompanyIncomeLog);
        return getDataTable(list);
    }

    /**
     * 导出公司账户记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:export')")
    @Log(title = "公司账户记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyCompanyIncomeLog moneyCompanyIncomeLog)
    {
        List<MoneyCompanyIncomeLog> list = moneyCompanyIncomeLogService.selectMoneyCompanyIncomeLogList(moneyCompanyIncomeLog);
        ExcelUtil<MoneyCompanyIncomeLog> util = new ExcelUtil<MoneyCompanyIncomeLog>(MoneyCompanyIncomeLog.class);
        util.exportExcel(response, list, "公司账户记录数据");
    }

    /**
     * 获取公司账户记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyCompanyIncomeLogService.selectMoneyCompanyIncomeLogById(id));
    }

    /**
     * 新增公司账户记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:add')")
    @Log(title = "公司账户记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyCompanyIncomeLog moneyCompanyIncomeLog)
    {
        return toAjax(moneyCompanyIncomeLogService.insertMoneyCompanyIncomeLog(moneyCompanyIncomeLog));
    }

    /**
     * 修改公司账户记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:edit')")
    @Log(title = "公司账户记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyCompanyIncomeLog moneyCompanyIncomeLog)
    {
        return toAjax(moneyCompanyIncomeLogService.updateMoneyCompanyIncomeLog(moneyCompanyIncomeLog));
    }

    /**
     * 删除公司账户记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncomeLog:remove')")
    @Log(title = "公司账户记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyCompanyIncomeLogService.deleteMoneyCompanyIncomeLogByIds(ids));
    }
}
