package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.lottery.service.IlotteryService;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.service.ITreasureboxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 宝箱Controller
 *
 * @author feitu
 * @date 2023-10-31
 */
@RestController
@RequestMapping("/treasurebox/treasurebox")
public class TreasureboxController extends BaseController
{
    @Autowired
    private ITreasureboxService treasureboxService;

    @Autowired
    private IlotteryService ilotteryService;

    /**
     * 奖池初始化(后台管理)
     * @param id
     */
    @PostMapping("/{id}")
    public void initializePrizePool(@PathVariable("id") Long id){
        ilotteryService.initializePrizePool(id);
    }

    /**
     * 查询宝箱列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:list')")
    @GetMapping("/list")
    public TableDataInfo list(Treasurebox treasurebox)
    {
        startPage();
        List<Treasurebox> list = treasureboxService.selectTreasureboxList(treasurebox);
        return getDataTable(list);
    }

    /**
     * 导出宝箱列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:export')")
    @Log(title = "宝箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Treasurebox treasurebox)
    {
        List<Treasurebox> list = treasureboxService.selectTreasureboxList(treasurebox);
        ExcelUtil<Treasurebox> util = new ExcelUtil<Treasurebox>(Treasurebox.class);
        util.exportExcel(response, list, "宝箱数据");
    }

    /**
     * 获取宝箱详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(treasureboxService.selectTreasureboxById(id));
    }

    /**
     * 新增宝箱
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:add')")
    @Log(title = "宝箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Treasurebox treasurebox)
    {
        return toAjax(treasureboxService.insertTreasurebox(treasurebox));
    }

    /**
     * 修改宝箱
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:edit')")
    @Log(title = "宝箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Treasurebox treasurebox)
    {
        return toAjax(treasureboxService.updateTreasurebox(treasurebox));
    }

    /**
     * 删除宝箱
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:treasurebox:remove')")
    @Log(title = "宝箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(treasureboxService.deleteTreasureboxByIds(ids));
    }
}
