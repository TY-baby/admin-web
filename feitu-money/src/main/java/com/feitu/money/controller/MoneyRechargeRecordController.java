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
import com.feitu.money.domain.MoneyRechargeRecord;
import com.feitu.money.service.IMoneyRechargeRecordService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 用户充值记录Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyRechargeRecord")
public class MoneyRechargeRecordController extends BaseController
{
    @Autowired
    private IMoneyRechargeRecordService moneyRechargeRecordService;

    /**
     * 查询用户充值记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyRechargeRecord moneyRechargeRecord)
    {
        startPage();
        List<MoneyRechargeRecord> list = moneyRechargeRecordService.selectMoneyRechargeRecordList(moneyRechargeRecord);
        return getDataTable(list);
    }

    /**
     * 导出用户充值记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:export')")
    @Log(title = "用户充值记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyRechargeRecord moneyRechargeRecord)
    {
        List<MoneyRechargeRecord> list = moneyRechargeRecordService.selectMoneyRechargeRecordList(moneyRechargeRecord);
        ExcelUtil<MoneyRechargeRecord> util = new ExcelUtil<MoneyRechargeRecord>(MoneyRechargeRecord.class);
        util.exportExcel(response, list, "用户充值记录数据");
    }

    /**
     * 获取用户充值记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyRechargeRecordService.selectMoneyRechargeRecordById(id));
    }

    /**
     * 新增用户充值记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:add')")
    @Log(title = "用户充值记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyRechargeRecord moneyRechargeRecord)
    {
        return toAjax(moneyRechargeRecordService.insertMoneyRechargeRecord(moneyRechargeRecord));
    }

    /**
     * 修改用户充值记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:edit')")
    @Log(title = "用户充值记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyRechargeRecord moneyRechargeRecord)
    {
        return toAjax(moneyRechargeRecordService.updateMoneyRechargeRecord(moneyRechargeRecord));
    }

    /**
     * 删除用户充值记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRechargeRecord:remove')")
    @Log(title = "用户充值记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyRechargeRecordService.deleteMoneyRechargeRecordByIds(ids));
    }
}
