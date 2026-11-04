package com.feitu.gift.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.gift.service.IGiftOrderLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.List;

/**
 * 订单日志Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/gift/log")
public class GiftOrderLogController extends BaseController
{
    @Autowired
    private IGiftOrderLogService giftOrderLogService;

    /**
     * 查询订单日志列表
     */
    @PreAuthorize("@ss.hasPermi('gift:log:list')")
    @GetMapping("/list")
    public TableDataInfo list(GiftOrderLog giftOrderLog)
    {
        startPage();
        List<GiftOrderLog> list = giftOrderLogService.selectGiftOrderLogList(giftOrderLog);
        return getDataTable(list);
    }

    /**
     * 导出订单日志列表
     */
    @PreAuthorize("@ss.hasPermi('gift:log:export')")
    @Log(title = "订单日志", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GiftOrderLog giftOrderLog)
    {
        List<GiftOrderLog> list = giftOrderLogService.selectGiftOrderLogList(giftOrderLog);
        for (GiftOrderLog orderLog : list) {
            if(orderLog.getGiftKindId().equals(98L)){
                orderLog.setGiftPrice(orderLog.getGiftPrice().multiply(BigDecimal.valueOf(orderLog.getGiftNum())));
            }
        }

        ExcelUtil<GiftOrderLog> util = new ExcelUtil<GiftOrderLog>(GiftOrderLog.class);
        util.exportExcel(response, list, "订单日志数据");
    }

    /**
     * 获取订单日志详细信息
     */
    @PreAuthorize("@ss.hasPermi('gift:log:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(giftOrderLogService.selectGiftOrderLogById(id));
    }

    /**
     * 新增订单日志
     */
    @PreAuthorize("@ss.hasPermi('gift:log:add')")
    @Log(title = "订单日志", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GiftOrderLog giftOrderLog)
    {
        return toAjax(giftOrderLogService.insertGiftOrderLog(giftOrderLog));
    }

    /**
     * 修改订单日志
     */
    @PreAuthorize("@ss.hasPermi('gift:log:edit')")
    @Log(title = "订单日志", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GiftOrderLog giftOrderLog)
    {
        return toAjax(giftOrderLogService.updateGiftOrderLog(giftOrderLog));
    }

    /**
     * 删除订单日志
     */
    @PreAuthorize("@ss.hasPermi('gift:log:remove')")
    @Log(title = "订单日志", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(giftOrderLogService.deleteGiftOrderLogByIds(ids));
    }
}
