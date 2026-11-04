package com.feitu.hunt.controller;


import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.hunt.pojo.dto.LuckyHuntGiftDTO;
import com.feitu.hunt.pojo.entity.LuckyHuntGift;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.service.ILuckyHuntGiftService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 幸运夺宝-礼物子表(FeituLuckyHuntGift)表控制层
 *
 * @author makejava
 * @since 2024-02-27 11:48:42
 */
@RestController
@RequestMapping("/lucky_hunt_gift")
public class LuckyHuntGiftController extends BaseController {
    /**
     * 服务对象
     */
    @Resource
    private ILuckyHuntGiftService luckyHuntGiftService;

    /**
     * 查询宝箱列表
     */
    @GetMapping("/page")
    public TableDataInfo list(LuckyHuntGiftDTO dto) {
        startPage();
        List<LuckyHuntGiftVO> list = luckyHuntGiftService.getList(dto);
        return getDataTable(list);
    }

    @GetMapping("/{id}")
    public AjaxResult get(@PathVariable("id") Long id) {
        return success(luckyHuntGiftService.getById(id));
    }

    @PostMapping("/save")
    public AjaxResult save(@RequestBody LuckyHuntGift luckyHuntGift) {
        luckyHuntGift.setCTime(new Date());
        return toAjax(luckyHuntGiftService.saveOne(luckyHuntGift));
    }

    @PostMapping("/save_batch")
    public AjaxResult saveBatch(@RequestBody List<LuckyHuntGift> luckyHuntGifts) {
        luckyHuntGifts.forEach(f -> f.setCTime(new Date()));
        return toAjax(luckyHuntGiftService.saveBatch(luckyHuntGifts));
    }

    @PutMapping
    public AjaxResult update(@RequestBody LuckyHuntGift luckyHuntGift) {
        RestAssert.fail(luckyHuntGift == null || luckyHuntGift.getId() == null, "请选择要更新的活动礼物或活动礼物id不能为空");
        luckyHuntGift.setUTime(new Date());
        return toAjax(luckyHuntGiftService.updateById(luckyHuntGift));
    }

    @DeleteMapping("/remove/{id}")
    public AjaxResult remove(@PathVariable("id") Long id) {
        RestAssert.nonNull(id, "id不能为空!");
        return toAjax(luckyHuntGiftService.removeById(id));
    }

    @DeleteMapping("/remove_batch/{ids}")
    public AjaxResult removeBatch(@PathVariable Long[] ids) {
        RestAssert.notEmpty(ids, "id不能为空!");
        return toAjax(luckyHuntGiftService.removeByIds(Arrays.asList(ids)));
    }

    @Log(title = "夺宝奖品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LuckyHuntGiftDTO dto) {
        List<LuckyHuntGift> list = luckyHuntGiftService.getExcelList(dto);
        ExcelUtil<LuckyHuntGift> util = new ExcelUtil<LuckyHuntGift>(LuckyHuntGift.class);
        util.exportExcel(response, list, "宝箱奖品数据");
    }

}

