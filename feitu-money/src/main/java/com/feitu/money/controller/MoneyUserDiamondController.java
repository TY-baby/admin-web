package com.feitu.money.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.money.domain.MoneyUserDiamond;
import com.feitu.money.service.IMoneyUserDiamondService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

/**
 * 用户钻石Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/MoneyUserDiamond")
public class MoneyUserDiamondController extends BaseController
{
    @Autowired
    private IMoneyUserDiamondService moneyUserDiamondService;

    /**
     * 查询用户钻石列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:list')")
    @GetMapping("/list")
    public TableDataInfo list(Long userId)
    {
        startPage();
        return moneyUserDiamondService.selectMoneyUserDiamondList(userId);
    }

    /**
     * 导出用户钻石列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:export')")
    @Log(title = "用户钻石", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserDiamond moneyUserDiamond)
    {
//        List<MoneyUserDiamond> list = moneyUserDiamondService.selectMoneyUserDiamondList(moneyUserDiamond);
//        ExcelUtil<MoneyUserDiamond> util = new ExcelUtil<MoneyUserDiamond>(MoneyUserDiamond.class);
//        util.exportExcel(response, list, "用户钻石数据");
    }

    /**
     * 获取用户钻石详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserDiamondService.selectMoneyUserDiamondById(id));
    }

    /**
     * 新增用户钻石
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:add')")
    @Log(title = "用户钻石", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserDiamond moneyUserDiamond)
    {
        return toAjax(moneyUserDiamondService.insertMoneyUserDiamond(moneyUserDiamond));
    }

    /**
     * 修改用户钻石
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:edit')")
    @Log(title = "用户钻石", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserDiamond moneyUserDiamond)
    {
        return toAjax(moneyUserDiamondService.updateMoneyUserDiamond(moneyUserDiamond));
    }

    /**
     * 删除用户钻石
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyUserDiamond:remove')")
    @Log(title = "用户钻石", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserDiamondService.deleteMoneyUserDiamondByIds(ids));
    }
}
