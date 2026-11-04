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
import com.feitu.money.domain.MoneyUserCoin;
import com.feitu.money.service.IMoneyUserCoinService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 酷币Controller
 * 
 * @author admin
 * @date 2023-12-17
 */
@RestController
@RequestMapping("/money/coin")
public class MoneyUserCoinController extends BaseController
{
    @Autowired
    private IMoneyUserCoinService moneyUserCoinService;

    /**
     * 查询酷币列表
     */
    @PreAuthorize("@ss.hasPermi('money:coin:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyUserCoin moneyUserCoin)
    {
        startPage();
        List<MoneyUserCoin> list = moneyUserCoinService.selectMoneyUserCoinList(moneyUserCoin);
        return getDataTable(list);
    }

    /**
     * 导出酷币列表
     */
    @PreAuthorize("@ss.hasPermi('money:coin:export')")
    @Log(title = "酷币", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserCoin moneyUserCoin)
    {
        List<MoneyUserCoin> list = moneyUserCoinService.selectMoneyUserCoinList(moneyUserCoin);
        ExcelUtil<MoneyUserCoin> util = new ExcelUtil<MoneyUserCoin>(MoneyUserCoin.class);
        util.exportExcel(response, list, "酷币数据");
    }

    /**
     * 获取酷币详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:coin:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserCoinService.selectMoneyUserCoinById(id));
    }

    /**
     * 新增酷币
     */
    @PreAuthorize("@ss.hasPermi('money:coin:add')")
    @Log(title = "酷币", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserCoin moneyUserCoin)
    {
        return toAjax(moneyUserCoinService.insertMoneyUserCoin(moneyUserCoin));
    }

    /**
     * 修改酷币
     */
    @PreAuthorize("@ss.hasPermi('money:coin:edit')")
    @Log(title = "酷币", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserCoin moneyUserCoin)
    {
        return toAjax(moneyUserCoinService.updateMoneyUserCoin(moneyUserCoin));
    }

    /**
     * 删除酷币
     */
    @PreAuthorize("@ss.hasPermi('money:coin:remove')")
    @Log(title = "酷币", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserCoinService.deleteMoneyUserCoinByIds(ids));
    }
}
