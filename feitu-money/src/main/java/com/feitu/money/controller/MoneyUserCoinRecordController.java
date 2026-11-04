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
import com.feitu.money.domain.MoneyUserCoinRecord;
import com.feitu.money.service.IMoneyUserCoinRecordService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 酷币记录Controller
 * 
 * @author admin
 * @date 2023-12-17
 */
@RestController
@RequestMapping("/money/coinRecord")
public class MoneyUserCoinRecordController extends BaseController
{
    @Autowired
    private IMoneyUserCoinRecordService moneyUserCoinRecordService;

    /**
     * 查询酷币记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyUserCoinRecord moneyUserCoinRecord)
    {
        startPage();
        List<MoneyUserCoinRecord> list = moneyUserCoinRecordService.selectMoneyUserCoinRecordList(moneyUserCoinRecord);
        return getDataTable(list);
    }

    /**
     * 导出酷币记录列表
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:export')")
    @Log(title = "酷币记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserCoinRecord moneyUserCoinRecord)
    {
        List<MoneyUserCoinRecord> list = moneyUserCoinRecordService.selectMoneyUserCoinRecordList(moneyUserCoinRecord);
        ExcelUtil<MoneyUserCoinRecord> util = new ExcelUtil<MoneyUserCoinRecord>(MoneyUserCoinRecord.class);
        util.exportExcel(response, list, "酷币记录数据");
    }

    /**
     * 获取酷币记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserCoinRecordService.selectMoneyUserCoinRecordById(id));
    }

    /**
     * 新增酷币记录
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:add')")
    @Log(title = "酷币记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserCoinRecord moneyUserCoinRecord)
    {
        return toAjax(moneyUserCoinRecordService.insertMoneyUserCoinRecord(moneyUserCoinRecord));
    }

    /**
     * 修改酷币记录
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:edit')")
    @Log(title = "酷币记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserCoinRecord moneyUserCoinRecord)
    {
        return toAjax(moneyUserCoinRecordService.updateMoneyUserCoinRecord(moneyUserCoinRecord));
    }

    /**
     * 删除酷币记录
     */
    @PreAuthorize("@ss.hasPermi('money:coinRecord:remove')")
    @Log(title = "酷币记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserCoinRecordService.deleteMoneyUserCoinRecordByIds(ids));
    }
}
