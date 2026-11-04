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
import com.feitu.money.domain.MoneyRoomRewards;
import com.feitu.money.service.IMoneyRoomRewardsService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 房间奖励与返点Controller
 * 
 * @author feitu
 * @date 2023-12-23
 */
@RestController
@RequestMapping("/money/MoneyRoomRewards")
public class MoneyRoomRewardsController extends BaseController
{
    @Autowired
    private IMoneyRoomRewardsService moneyRoomRewardsService;

    /**
     * 查询房间奖励与返点列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:list')")
    @GetMapping("/list")
    public TableDataInfo list(MoneyRoomRewards moneyRoomRewards)
    {
        startPage();
        List<MoneyRoomRewards> list = moneyRoomRewardsService.selectMoneyRoomRewardsList(moneyRoomRewards);
        return getDataTable(list);
    }

    /**
     * 导出房间奖励与返点列表
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:export')")
    @Log(title = "房间奖励与返点", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoneyRoomRewards moneyRoomRewards)
    {
        List<MoneyRoomRewards> list = moneyRoomRewardsService.selectMoneyRoomRewardsList(moneyRoomRewards);
        ExcelUtil<MoneyRoomRewards> util = new ExcelUtil<MoneyRoomRewards>(MoneyRoomRewards.class);
        util.exportExcel(response, list, "房间奖励与返点数据");
    }

    /**
     * 获取房间奖励与返点详细信息
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(moneyRoomRewardsService.selectMoneyRoomRewardsById(id));
    }

    /**
     * 新增房间奖励与返点
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:add')")
    @Log(title = "房间奖励与返点", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoneyRoomRewards moneyRoomRewards)
    {
        return toAjax(moneyRoomRewardsService.insertMoneyRoomRewards(moneyRoomRewards));
    }

    /**
     * 修改房间奖励与返点
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:edit')")
    @Log(title = "房间奖励与返点", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoneyRoomRewards moneyRoomRewards)
    {
        return toAjax(moneyRoomRewardsService.updateMoneyRoomRewards(moneyRoomRewards));
    }

    /**
     * 发放房间奖励与返点
     */
    @PreAuthorize("@ss.hasPermi('money:MoneyRoomRewards:remove')")
    @Log(title = "房间奖励与返点", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}/{flag}")
    public AjaxResult remove(@PathVariable("ids") Long ids,@PathVariable("flag") boolean flag)
    {
        return toAjax(moneyRoomRewardsService.deleteMoneyRoomRewardsByIds(ids,flag));
    }
}
