package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.gift.domain.GiftGift;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.TreasureboxGiftdto;
import com.feitu.treasurebox.service.IBoxgiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 宝箱礼物Controller
 *
 * @author feitu
 * @date 2023-10-31
 */
@RestController
@RequestMapping("/treasurebox/boxgift")
public class BoxgiftController extends BaseController {
    @Autowired
    private IBoxgiftService boxgiftService;

    /**
     * 查询宝箱礼物列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:list')")
    @GetMapping("/list")
    public TableDataInfo list(Boxgift boxgift) {
        startPage();
        List<Boxgift> list = boxgiftService.selectBoxgiftList(boxgift);
        return getDataTable(list);
    }

    /**
     * 查询所有宝箱礼物
     *
     * @param giftGift
     * @return
     */
    @GetMapping("/giftlist")
    public TableDataInfo giftlist(GiftGift giftGift) {
        return getDataTable(boxgiftService.selectgiftlist(giftGift));
    }

    /**
     * 查询宝箱等级和id
     * @return
     */
    @GetMapping("/getgiftListByMiddle")
    public TableDataInfo getgiftListByMiddle() {
        return getDataTable(boxgiftService.getgiftListByMiddle());
    }

    /**
     * 从礼物表中查询宝箱礼物
     * @return
     */
    @GetMapping("/getGiftsList")
    public TableDataInfo getGiftsList() {
        return getDataTable(boxgiftService.getGiftsList());
    }

    /**
     * 获取礼物详情（宝箱列表中）
     * // TODO 配置好之后去掉LIMIT 1
     * @param id
     * @return
     */
    @GetMapping("/getGiftDatils/{id}")
    public AjaxResult getGiftDatils(@PathVariable("id") Long id) {
        return success(boxgiftService.getGiftDatils(id));
    }

    /**
     * 根据宝箱id查询宝箱中的礼物 —— 修改回显用
     *
     * @param boxId
     * @return
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:list')")
    @GetMapping("/boxlist/{id}")
    public AjaxResult getBoxlist(@PathVariable("id") Long boxId) {
//        startPage();
        return success(boxgiftService.selectGiftsByBox(boxId));
//        return getDataTable(list);
    }

    /**
     * 根据宝箱id和礼物id查询宝箱礼物
     *
     * @param id 礼物id
     * @return
     */
    @GetMapping("/getgiftid/{id}")
    public AjaxResult getgiftId(@PathVariable("id")Long id) {
        // 在这里使用id和boxId参数进行相应的处理
        return success(boxgiftService.selectByGiftId(id));
    }

    /**
     * 导出宝箱礼物列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:export')")
    @Log(title = "宝箱礼物", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Boxgift boxgift) {
        List<Boxgift> list = boxgiftService.selectBoxgiftList(boxgift);
        ExcelUtil<Boxgift> util = new ExcelUtil<Boxgift>(Boxgift.class);
        util.exportExcel(response, list, "宝箱礼物数据");
    }

    /**
     * 获取宝箱礼物详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(boxgiftService.selectBoxgiftById(id));
    }

    /**
     * 获取当前宝箱中的所有礼物
     *
     * @param id
     * @return
     */
    @GetMapping(value = "/getBoxgiftDatil/{id}")
    public TableDataInfo getBoxgiftDatil(@PathVariable("id") Long id) {
        startPage();
        return getDataTable(boxgiftService.getBoxgiftDatil(id));
    }

    /**
     * 新增宝箱礼物
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:add')")
    @Log(title = "宝箱礼物", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TreasureboxGiftdto treasureboxGiftdto) {
        return toAjax(boxgiftService.insertBoxgift(treasureboxGiftdto));
    }

    /**
     * 修改宝箱礼物
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:edit')")
    @Log(title = "宝箱礼物", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TreasureboxGiftdto treasureboxGiftdto) {
        return toAjax(boxgiftService.updateBoxgift(treasureboxGiftdto));
    }

    /**
     * 删除宝箱礼物
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:boxgift:remove')")
    @Log(title = "宝箱礼物", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
//        return toAjax(boxgiftService.deleteBoxgiftByIds(ids));
        return toAjax(boxgiftService.deleteByMiddle(ids));
    }
}
