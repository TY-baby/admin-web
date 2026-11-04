package com.feitu.gift.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.gift.domain.GiftGiftKind;
import com.feitu.gift.service.IGiftGiftKindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 礼物类型Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/gift/kind")
public class GiftGiftKindController extends BaseController
{
    @Autowired
    private IGiftGiftKindService giftGiftKindService;

    /**
     * 查询礼物类型列表
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:list')")
    @GetMapping("/list")
    public TableDataInfo list(GiftGiftKind giftGiftKind)
    {
        startPage();
        List<GiftGiftKind> list = giftGiftKindService.selectGiftGiftKindList(giftGiftKind);
        return getDataTable(list);
    }


    @PreAuthorize("@ss.hasPermi('gift:kind:giftKindList')")
    @GetMapping("/giftKindList")
    public AjaxResult giftKindList()
    {
        return AjaxResult.success(giftGiftKindService.selectGiftKindList());
    }

    /**
     * 导出礼物类型列表
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:export')")
    @Log(title = "礼物类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GiftGiftKind giftGiftKind)
    {
        List<GiftGiftKind> list = giftGiftKindService.selectGiftGiftKindList(giftGiftKind);
        ExcelUtil<GiftGiftKind> util = new ExcelUtil<GiftGiftKind>(GiftGiftKind.class);
        util.exportExcel(response, list, "礼物类型数据");
    }

    /**
     * 获取礼物类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(giftGiftKindService.selectGiftGiftKindById(id));
    }

    /**
     * 新增礼物类型
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:add')")
    @Log(title = "礼物类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GiftGiftKind giftGiftKind)
    {
        return toAjax(giftGiftKindService.insertGiftGiftKind(giftGiftKind));
    }

    /**
     * 修改礼物类型
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:edit')")
    @Log(title = "礼物类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GiftGiftKind giftGiftKind)
    {
        return toAjax(giftGiftKindService.updateGiftGiftKind(giftGiftKind));
    }

    /**
     * 删除礼物类型
     */
    @PreAuthorize("@ss.hasPermi('gift:kind:remove')")
    @Log(title = "礼物类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}/{delFlag}")
    public AjaxResult remove(@PathVariable Long[] ids,@PathVariable Long delFlag)
    {
        return toAjax(giftGiftKindService.deleteGiftGiftKindByIds(delFlag,ids));
    }



    @GetMapping("/getTypeList")
    public AjaxResult getTypeList(){
        clearPage();
        return AjaxResult.success(giftGiftKindService.getTypeList());
    }
}
