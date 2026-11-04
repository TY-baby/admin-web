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
import com.feitu.money.domain.MoneyCompanyIncreaseDiamondLog;
import com.feitu.money.service.IMoneyCompanyIncreaseDiamondLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公司进账(钻石)记录Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyCompanyIncreaseDiamondLog")
public class MoneyCompanyIncreaseDiamondLogController extends BaseController
{
    @Autowired
    private IMoneyCompanyIncreaseDiamondLogService moneyCompanyIncreaseDiamondLogService;

    /**
     * 查询公司进账(钻石)记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog)
    {
        startPage();
        List<MoneyCompanyIncreaseDiamondLog> list = moneyCompanyIncreaseDiamondLogService.selectMoneyCompanyIncreaseDiamondLogList(moneyCompanyIncreaseDiamondLog);
        return getDataTable(list);
    }

    /**
     * 导出公司进账(钻石)记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:export')")
    @Log(title = "公司进账(钻石)记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog)
    {
        List<MoneyCompanyIncreaseDiamondLog> list = moneyCompanyIncreaseDiamondLogService.selectMoneyCompanyIncreaseDiamondLogList(moneyCompanyIncreaseDiamondLog);
        ExcelUtil<MoneyCompanyIncreaseDiamondLog> util = new ExcelUtil<MoneyCompanyIncreaseDiamondLog>(MoneyCompanyIncreaseDiamondLog.class);
        util.exportExcel(response, list, "公司进账(钻石)记录数据");
    }

    /**
     * 获取公司进账(钻石)记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyCompanyIncreaseDiamondLogService.selectMoneyCompanyIncreaseDiamondLogById(id));
    }

    /**
     * 新增公司进账(钻石)记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:add')")
    @Log(title = "公司进账(钻石)记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog)
    {
        return toAjax(moneyCompanyIncreaseDiamondLogService.insertMoneyCompanyIncreaseDiamondLog(moneyCompanyIncreaseDiamondLog));
    }

    /**
     * 修改公司进账(钻石)记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:edit')")
    @Log(title = "公司进账(钻石)记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog)
    {
        return toAjax(moneyCompanyIncreaseDiamondLogService.updateMoneyCompanyIncreaseDiamondLog(moneyCompanyIncreaseDiamondLog));
    }

    /**
     * 删除公司进账(钻石)记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyCompanyIncreaseDiamondLog:remove')")
    @Log(title = "公司进账(钻石)记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyCompanyIncreaseDiamondLogService.deleteMoneyCompanyIncreaseDiamondLogByIds(ids));
    }
}
