package com.feitu.money.controller;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.common.utils.SecurityUtils;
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
import com.feitu.money.domain.MoneySettlementLetter;
import com.feitu.money.service.IMoneySettlementLetterService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 结算函Controller
 * 
 * @author feitu
 * @date 2023-11-10
 */
@RestController
@RequestMapping("/money/letter")
public class MoneySettlementLetterController extends BaseController
{
    @Autowired
    private IMoneySettlementLetterService moneySettlementLetterService;

    /**
     * 查询结算函列表
     */
    @PreAuthorize("@ss.hasPermi('money:letter:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneySettlementLetter moneySettlementLetter)
    {
        startPage();
        List<MoneySettlementLetter> list = moneySettlementLetterService.selectMoneySettlementLetterList(moneySettlementLetter);
        return getDataTable(list);
    }

    /**
     * 导出结算函列表
     */
    @PreAuthorize("@ss.hasPermi('money:letter:export')")
    @Log(title = "结算函", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneySettlementLetter moneySettlementLetter)
    {
        List<MoneySettlementLetter> list = moneySettlementLetterService.selectMoneySettlementLetterList(moneySettlementLetter);
        ExcelUtil<MoneySettlementLetter> util = new ExcelUtil<MoneySettlementLetter>(MoneySettlementLetter.class);
        util.exportExcel(response, list, "结算函数据");
    }

    /**
     * 获取结算函详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:letter:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneySettlementLetterService.selectMoneySettlementLetterById(id));
    }

    /**
     * 新增结算函
     */
    @PreAuthorize("@ss.hasPermi('money:letter:add')")
    @Log(title = "结算函", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneySettlementLetter moneySettlementLetter)
    {
        return toAjax(moneySettlementLetterService.insertMoneySettlementLetter(moneySettlementLetter));
    }

    /**
     * 修改结算函
     */
    @PreAuthorize("@ss.hasPermi('money:letter:edit')")
    @Log(title = "结算函", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneySettlementLetter moneySettlementLetter)
    {
        moneySettlementLetter.setOperId(SecurityUtils.getUserId());
        moneySettlementLetter.setOperName(SecurityUtils.getUsername());
        moneySettlementLetter.setCreationDate(new Date());
        return toAjax(moneySettlementLetterService.updateMoneySettlementLetter(moneySettlementLetter));
    }

    /**
     * 删除结算函
     */
    @PreAuthorize("@ss.hasPermi('money:letter:remove')")
    @Log(title = "结算函", businessType = BusinessType.DELETE)
	@PutMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneySettlementLetterService.deleteMoneySettlementLetterByIds(ids));
    }
}
