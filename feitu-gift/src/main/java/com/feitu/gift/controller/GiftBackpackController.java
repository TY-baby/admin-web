package com.feitu.gift.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.gift.domain.GiftBackpack;
import com.feitu.gift.service.IGiftBackpackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 礼物背包Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/gift/backpack")
public class GiftBackpackController extends BaseController
{
    @Autowired
    private IGiftBackpackService giftBackpackService;

    /**
     * 查询礼物背包列表
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:list')")
    @GetMapping("/list")
    public TableDataInfo list(GiftBackpack giftBackpack)
    {
        startPage();
        List<GiftBackpack> list = giftBackpackService.selectGiftBackpackList(giftBackpack);
        return getDataTable(list);
    }

    /**
     * 导出礼物背包列表
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:export')")
    @Log(title = "礼物背包", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GiftBackpack giftBackpack)
    {
        List<GiftBackpack> list = giftBackpackService.selectGiftBackpackList(giftBackpack);
        ExcelUtil<GiftBackpack> util = new ExcelUtil<GiftBackpack>(GiftBackpack.class);
        util.exportExcel(response, list, "礼物背包数据");
    }

    /**
     * 获取礼物背包详细信息
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(giftBackpackService.selectGiftBackpackById(id));
    }

    /**
     * 新增礼物背包
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:add')")
    @Log(title = "礼物背包", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GiftBackpack giftBackpack)
    {
        return toAjax(giftBackpackService.insertGiftBackpack(giftBackpack));
    }

    /**
     * 修改礼物背包
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:edit')")
    @Log(title = "礼物背包", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GiftBackpack giftBackpack)
    {
        return toAjax(giftBackpackService.updateGiftBackpack(giftBackpack));
    }

    /**
     * 删除礼物背包
     */
    @PreAuthorize("@ss.hasPermi('gift:backpack:remove')")
    @Log(title = "礼物背包", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}/{isDelete}")
    public AjaxResult remove(@PathVariable Long[] ids,@PathVariable Long isDelete)
    {
        return toAjax(giftBackpackService.deleteGiftBackpackByIds(isDelete,ids));
    }




}
