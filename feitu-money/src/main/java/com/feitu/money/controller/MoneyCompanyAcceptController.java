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
import com.feitu.money.domain.MoneyCompanyAccept;
import com.feitu.money.service.IMoneyCompanyAcceptService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * acceptController
 * 
 * @author admin
 * @date 2023-12-17
 */
@RestController
@RequestMapping("/money/accept")
public class MoneyCompanyAcceptController extends BaseController
{
    @Autowired
    private IMoneyCompanyAcceptService moneyCompanyAcceptService;

    /**
     * 查询accept列表
     */
    @PreAuthorize("@ss.hasPermi('money:accept:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyCompanyAccept moneyCompanyAccept)
    {
        startPage();
        List<MoneyCompanyAccept> list = moneyCompanyAcceptService.selectMoneyCompanyAcceptList(moneyCompanyAccept);
        return getDataTable(list);
    }

    /**
     * 导出accept列表
     */
    @PreAuthorize("@ss.hasPermi('money:accept:export')")
    @Log(title = "accept", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyCompanyAccept moneyCompanyAccept)
    {
        List<MoneyCompanyAccept> list = moneyCompanyAcceptService.selectMoneyCompanyAcceptList(moneyCompanyAccept);
        ExcelUtil<MoneyCompanyAccept> util = new ExcelUtil<MoneyCompanyAccept>(MoneyCompanyAccept.class);
        util.exportExcel(response, list, "accept数据");
    }

    /**
     * 获取accept详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:accept:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyCompanyAcceptService.selectMoneyCompanyAcceptById(id));
    }

    /**
     * 新增accept
     */
    @PreAuthorize("@ss.hasPermi('money:accept:add')")
    @Log(title = "accept", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyCompanyAccept moneyCompanyAccept)
    {
        return toAjax(moneyCompanyAcceptService.insertMoneyCompanyAccept(moneyCompanyAccept));
    }

    /**
     * 修改accept
     */
    @PreAuthorize("@ss.hasPermi('money:accept:edit')")
    @Log(title = "accept", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyCompanyAccept moneyCompanyAccept)
    {
        return toAjax(moneyCompanyAcceptService.updateMoneyCompanyAccept(moneyCompanyAccept));
    }

    /**
     * 删除accept
     */
    @PreAuthorize("@ss.hasPermi('money:accept:remove')")
    @Log(title = "accept", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyCompanyAcceptService.deleteMoneyCompanyAcceptByIds(ids));
    }
}
