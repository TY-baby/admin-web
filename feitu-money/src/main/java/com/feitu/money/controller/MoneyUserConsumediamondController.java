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
import com.feitu.money.domain.MoneyUserConsumediamond;
import com.feitu.money.service.IMoneyUserConsumediamondService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 用户在不同主播那里消费的钻石数，用于计算等级Controller
 * 
 * @author feitu
 * @date 2023-10-24
 */
@RestController
@RequestMapping("/money/consumeDiamond")
public class MoneyUserConsumediamondController extends BaseController
{
    @Autowired
    private IMoneyUserConsumediamondService moneyUserConsumediamondService;

    /**
     * 查询用户在不同主播那里消费的钻石数，用于计算等级列表
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyUserConsumediamond moneyUserConsumediamond)
    {
        startPage();
        List<MoneyUserConsumediamond> list = moneyUserConsumediamondService.selectMoneyUserConsumediamondList(moneyUserConsumediamond);
        return getDataTable(list);
    }

    /**
     * 导出用户在不同主播那里消费的钻石数，用于计算等级列表
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:export')")
    @Log(title = "用户在不同主播那里消费的钻石数，用于计算等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyUserConsumediamond moneyUserConsumediamond)
    {
        List<MoneyUserConsumediamond> list = moneyUserConsumediamondService.selectMoneyUserConsumediamondList(moneyUserConsumediamond);
        ExcelUtil<MoneyUserConsumediamond> util = new ExcelUtil<MoneyUserConsumediamond>(MoneyUserConsumediamond.class);
        util.exportExcel(response, list, "用户在不同主播那里消费的钻石数，用于计算等级数据");
    }

    /**
     * 获取用户在不同主播那里消费的钻石数，用于计算等级详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyUserConsumediamondService.selectMoneyUserConsumediamondById(id));
    }

    /**
     * 新增用户在不同主播那里消费的钻石数，用于计算等级
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:add')")
    @Log(title = "用户在不同主播那里消费的钻石数，用于计算等级", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyUserConsumediamond moneyUserConsumediamond)
    {
        return toAjax(moneyUserConsumediamondService.insertMoneyUserConsumediamond(moneyUserConsumediamond));
    }

    /**
     * 修改用户在不同主播那里消费的钻石数，用于计算等级
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:edit')")
    @Log(title = "用户在不同主播那里消费的钻石数，用于计算等级", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyUserConsumediamond moneyUserConsumediamond)
    {
        return toAjax(moneyUserConsumediamondService.updateMoneyUserConsumediamond(moneyUserConsumediamond));
    }

    /**
     * 删除用户在不同主播那里消费的钻石数，用于计算等级
     */
    @PreAuthorize("@ss.hasPermi('money:consumeDiamond:remove')")
    @Log(title = "用户在不同主播那里消费的钻石数，用于计算等级", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moneyUserConsumediamondService.deleteMoneyUserConsumediamondByIds(ids));
    }
}
