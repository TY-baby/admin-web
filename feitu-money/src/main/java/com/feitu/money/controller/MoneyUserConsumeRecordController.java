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
import com.feitu.money.domain.MoneyUserConsumeRecord;
import com.feitu.money.service.IMoneyUserConsumeRecordService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 用户消费记录Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyUserConsumeRecord")
public class MoneyUserConsumeRecordController extends BaseController
{
    @Autowired
    private IMoneyUserConsumeRecordService moneyUserConsumeRecordService;

    /**
     * 查询用户消费记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyUserConsumeRecord moneyUserConsumeRecord)
    {
        startPage();
        List<MoneyUserConsumeRecord> list = moneyUserConsumeRecordService.selectMoneyUserConsumeRecordList(moneyUserConsumeRecord);
        return getDataTable(list);
    }

    /**
     * 导出用户消费记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:export')")
    @Log(title = "用户消费记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserConsumeRecord moneyUserConsumeRecord)
    {
        List<MoneyUserConsumeRecord> list = moneyUserConsumeRecordService.selectMoneyUserConsumeRecordList(moneyUserConsumeRecord);
        ExcelUtil<MoneyUserConsumeRecord> util = new ExcelUtil<MoneyUserConsumeRecord>(MoneyUserConsumeRecord.class);
        util.exportExcel(response, list, "用户消费记录数据");
    }

    /**
     * 获取用户消费记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserConsumeRecordService.selectMoneyUserConsumeRecordById(id));
    }

    /**
     * 新增用户消费记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:add')")
    @Log(title = "用户消费记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserConsumeRecord moneyUserConsumeRecord)
    {
        return toAjax(moneyUserConsumeRecordService.insertMoneyUserConsumeRecord(moneyUserConsumeRecord));
    }

    /**
     * 修改用户消费记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:edit')")
    @Log(title = "用户消费记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserConsumeRecord moneyUserConsumeRecord)
    {
        return toAjax(moneyUserConsumeRecordService.updateMoneyUserConsumeRecord(moneyUserConsumeRecord));
    }

    /**
     * 删除用户消费记录
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserConsumeRecord:remove')")
    @Log(title = "用户消费记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserConsumeRecordService.deleteMoneyUserConsumeRecordByIds(ids));
    }
}
