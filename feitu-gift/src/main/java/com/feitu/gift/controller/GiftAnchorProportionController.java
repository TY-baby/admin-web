package com.feitu.gift.controller;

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
import com.feitu.gift.domain.GiftAnchorProportion;
import com.feitu.gift.service.IGiftAnchorProportionService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 抽成比例Controller
 *
 * @author feitu
 * @date 2023-11-28
 */
@RestController
@RequestMapping("/gift/proportion")
public class GiftAnchorProportionController extends BaseController
{
    @Autowired
    private IGiftAnchorProportionService giftAnchorProportionService;

    /**
     * 查询抽成比例列表
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:list')")
    @GetMapping("/list")
    public TableDataInfo list(GiftAnchorProportion giftAnchorProportion)
    {
        startPage();
        List<GiftAnchorProportion> list = giftAnchorProportionService.selectGiftAnchorProportionList(giftAnchorProportion);
        return getDataTable(list);
    }

    /**
     * 导出抽成比例列表
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:export')")
    @Log(title = "抽成比例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GiftAnchorProportion giftAnchorProportion)
    {
        List<GiftAnchorProportion> list = giftAnchorProportionService.selectGiftAnchorProportionList(giftAnchorProportion);
        ExcelUtil<GiftAnchorProportion> util = new ExcelUtil<GiftAnchorProportion>(GiftAnchorProportion.class);
        util.exportExcel(response, list, "抽成比例数据");
    }

    /**
     * 获取抽成比例详细信息
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(giftAnchorProportionService.selectGiftAnchorProportionById(id));
    }

    /**
     * 新增抽成比例
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:add')")
    @Log(title = "抽成比例", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GiftAnchorProportion giftAnchorProportion)
    {
        return toAjax(giftAnchorProportionService.insertGiftAnchorProportion(giftAnchorProportion));
    }

    /**
     * 修改抽成比例
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:edit')")
    @Log(title = "抽成比例", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GiftAnchorProportion giftAnchorProportion)
    {
        return toAjax(giftAnchorProportionService.updateGiftAnchorProportion(giftAnchorProportion));
    }

    /**
     * 删除抽成比例
     */
    @PreAuthorize("@ss.hasPermi('gift:proportion:remove')")
    @Log(title = "抽成比例", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(giftAnchorProportionService.deleteGiftAnchorProportionByIds(ids));
    }
}
