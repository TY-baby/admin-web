package com.feitu.money.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.service.IMoneyTransService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * moneyTransController
 * 
 * @author feitu
 * @date 2024-01-31
 */
@RestController
@RequestMapping("/moneyTrans/money")
public class MoneyTransController extends BaseController
{
    @Autowired
    private IMoneyTransService moneyTransService;

    /**
     * 查询moneyTrans列表
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyTrans moneyTrans)
    {
        startPage();
        List<MoneyTrans> list = moneyTransService.selectMoneyTransList(moneyTrans);
        return getDataTable(list);
    }

    /**
     * 导出moneyTrans列表
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:export')")
    @Log(title = "moneyTrans", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyTrans moneyTrans)
    {
        List<MoneyTrans> list = moneyTransService.selectMoneyTransList(moneyTrans);
        ExcelUtil<MoneyTrans> util = new ExcelUtil<MoneyTrans>(MoneyTrans.class);
        util.exportExcel(response, list, "moneyTrans数据");
    }

    /**
     * 获取moneyTrans详细信息
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyTransService.selectMoneyTransById(id));
    }

    /**
     * 新增moneyTrans
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:add')")
    @Log(title = "moneyTrans", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyTrans moneyTrans)
    {
        return toAjax(moneyTransService.insertMoneyTrans(moneyTrans));
    }

    /**
     * 修改moneyTrans
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:edit')")
    @Log(title = "moneyTrans", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyTrans moneyTrans)
    {
        moneyTrans.setEditTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        moneyTrans.setOperId(SecurityUtils.getUserId());
        moneyTrans.setOperName(SecurityUtils.getUsername());
        return toAjax(moneyTransService.updateMoneyTrans(moneyTrans));
    }

    /**
     * 删除moneyTrans
     */
    @PreAuthorize("@ss.hasPermi('moneyTrans:money:remove')")
    @Log(title = "moneyTrans", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyTransService.deleteMoneyTransByIds(ids));
    }
}
