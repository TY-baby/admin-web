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
import com.feitu.money.domain.MoneyUserExceptionLog;
import com.feitu.money.service.IMoneyUserExceptionLogService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 用户异常风控Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyUserExceptionLog")
public class MoneyUserExceptionLogController extends BaseController
{
    @Autowired
    private IMoneyUserExceptionLogService moneyUserExceptionLogService;

    /**
     * 查询用户异常风控列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyUserExceptionLog moneyUserExceptionLog)
    {
        startPage();
        List<MoneyUserExceptionLog> list = moneyUserExceptionLogService.selectMoneyUserExceptionLogList(moneyUserExceptionLog);
        return getDataTable(list);
    }

    /**
     * 导出用户异常风控列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:export')")
    @Log(title = "用户异常风控", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserExceptionLog moneyUserExceptionLog)
    {
        List<MoneyUserExceptionLog> list = moneyUserExceptionLogService.selectMoneyUserExceptionLogList(moneyUserExceptionLog);
        ExcelUtil<MoneyUserExceptionLog> util = new ExcelUtil<MoneyUserExceptionLog>(MoneyUserExceptionLog.class);
        util.exportExcel(response, list, "用户异常风控数据");
    }

    /**
     * 获取用户异常风控详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserExceptionLogService.selectMoneyUserExceptionLogById(id));
    }

    /**
     * 新增用户异常风控
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:add')")
    @Log(title = "用户异常风控", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserExceptionLog moneyUserExceptionLog)
    {
        return toAjax(moneyUserExceptionLogService.insertMoneyUserExceptionLog(moneyUserExceptionLog));
    }

    /**
     * 修改用户异常风控
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:edit')")
    @Log(title = "用户异常风控", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserExceptionLog moneyUserExceptionLog)
    {
        return toAjax(moneyUserExceptionLogService.updateMoneyUserExceptionLog(moneyUserExceptionLog));
    }

    /**
     * 删除用户异常风控
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserExceptionLog:remove')")
    @Log(title = "用户异常风控", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserExceptionLogService.deleteMoneyUserExceptionLogByIds(ids));
    }
}
