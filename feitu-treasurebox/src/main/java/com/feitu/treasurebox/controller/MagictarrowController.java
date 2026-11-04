package com.feitu.treasurebox.controller;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.treasurebox.service.IBoxrecordService;
import com.feitu.treasurebox.service.IGashaponrecordService;
import com.feitu.treasurebox.service.IMagicrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/treasurebox/magictarrow")
public class MagictarrowController extends BaseController {

    @Autowired
    private IMagicrecordService magicrecordService;
    @Autowired
    private IGashaponrecordService gashaponrecordService;
    @Autowired
    private IBoxrecordService boxrecordService;

    /**
     * 获取塔罗牌历史营收比
     * @return
     */
    @GetMapping("/index")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:index')")
    public AjaxResult getHistoryResult(){
        return success(magicrecordService.getHistoryResult());
    }

    /**
     * 获取塔罗牌今日营收比
     * @return
     */
    @GetMapping("/tarboxResult")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:tarboxResult')")
    public AjaxResult getNowResult(){
        return success(magicrecordService.getNowResult());
    }

    /**
     * 查询扭蛋机历史记录营收比
     * @return
     */
    @GetMapping("/gashaponRevenueRatioHistory")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:gashaponRevenueRatioHistory')")
    public AjaxResult gashaponRevenueRatioHistory(){
        return success(gashaponrecordService.gashaponRevenueRatioHistory());
    }

    /**
     * 查询扭蛋机今日记录营收比
     * @return
     */
    @GetMapping("/gashaponRevenueRatioNow")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:gashaponRevenueRatioNow')")
    public AjaxResult gashaponRevenueRatioNow(){
        return success(gashaponrecordService.gashaponRevenueRatioNow());
    }

    /**
     * 宝箱抽奖历史记录营收比
     * @return
     */
    @GetMapping("/treasureboxRevenueRatioHistory")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:treasureboxRevenueRatioHistory')")
    public AjaxResult treasureboxRevenueRatioHistory(){
        return success(boxrecordService.treasureboxRevenueRatioHistory());
    }

    /**
     * 宝箱抽奖今日记录营收比
     * @return
     */
    @GetMapping("/treasureboxRevenueRatioNow")
    @PreAuthorize("@ss.hasPermi('treasurebox:magictarrow:treasureboxRevenueRatioNow')")
    public AjaxResult treasureboxRevenueRatioNow(){
       return success(boxrecordService.treasureboxRevenueRatioNow());
    }

}
