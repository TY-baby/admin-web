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
import com.feitu.money.domain.MoneyCompanyDiamond;
import com.feitu.money.service.IMoneyCompanyDiamondService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公司账户Controller
 * 
 * @author feitu
 * @date 2023-11-03
 */
@RestController
@RequestMapping("/money/companydiamond")
public class MoneyCompanyDiamondController extends BaseController
{
    @Autowired
    private IMoneyCompanyDiamondService moneyCompanyDiamondService;

    /**
     * 查询公司账户列表
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyCompanyDiamond moneyCompanyDiamond)
    {
        startPage();
        List<MoneyCompanyDiamond> list = moneyCompanyDiamondService.selectMoneyCompanyDiamondList(moneyCompanyDiamond);
        return getDataTable(list);
    }

    /**
     * 导出公司账户列表
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:export')")
    @Log(title = "公司账户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyCompanyDiamond moneyCompanyDiamond)
    {
        List<MoneyCompanyDiamond> list = moneyCompanyDiamondService.selectMoneyCompanyDiamondList(moneyCompanyDiamond);
        ExcelUtil<MoneyCompanyDiamond> util = new ExcelUtil<MoneyCompanyDiamond>(MoneyCompanyDiamond.class);
        util.exportExcel(response, list, "公司账户数据");
    }

    /**
     * 获取公司账户详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyCompanyDiamondService.selectMoneyCompanyDiamondById(id));
    }

    /**
     * 新增公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:add')")
    @Log(title = "公司账户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyCompanyDiamond moneyCompanyDiamond)
    {
        return toAjax(moneyCompanyDiamondService.insertMoneyCompanyDiamond(moneyCompanyDiamond));
    }

    /**
     * 修改公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:edit')")
    @Log(title = "公司账户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyCompanyDiamond moneyCompanyDiamond)
    {
        return toAjax(moneyCompanyDiamondService.updateMoneyCompanyDiamond(moneyCompanyDiamond));
    }

    /**
     * 删除公司账户
     */
    @PreAuthorize("@ss.hasPermi('money:companydiamond:remove')")
    @Log(title = "公司账户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyCompanyDiamondService.deleteMoneyCompanyDiamondByIds(ids));
    }
}
