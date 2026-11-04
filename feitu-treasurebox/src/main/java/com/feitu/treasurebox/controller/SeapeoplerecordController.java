package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Seapeoplerecord;
import com.feitu.treasurebox.service.ISeapeoplerecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 人鱼游戏抽奖记录Controller
 *
 * @author feitu
 * @date 2023-11-13
 */
@RestController
@RequestMapping("/treasurebox/seapeoplerecord")
@Api(value = "扭蛋机")
public class SeapeoplerecordController extends BaseController {
    @Autowired
    private ISeapeoplerecordService seapeoplerecordService;

    /**
     * 查询人鱼游戏抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(Seapeoplerecord seapeoplerecord) {
        startPage();
        List<Seapeoplerecord> list = seapeoplerecordService.selectSeapeoplerecordList(seapeoplerecord);
        return getDataTable(list);
    }

    /**
     * 导出人鱼游戏抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:export')")
    @Log(title = "人鱼游戏抽奖记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Seapeoplerecord seapeoplerecord) {
        List<Seapeoplerecord> list = seapeoplerecordService.selectSeapeoplerecordList(seapeoplerecord);
        ExcelUtil<Seapeoplerecord> util = new ExcelUtil<Seapeoplerecord>(Seapeoplerecord.class);
        util.exportExcel(response, list, "人鱼游戏抽奖记录数据");
    }

    /**
     * 获取人鱼游戏抽奖记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seapeoplerecordService.selectSeapeoplerecordById(id));
    }

    /**
     * 新增人鱼游戏抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:add')")
    @Log(title = "人鱼游戏抽奖记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Seapeoplerecord seapeoplerecord) {
        return toAjax(seapeoplerecordService.insertSeapeoplerecord(seapeoplerecord));
    }

    /**
     * 修改人鱼游戏抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:edit')")
    @Log(title = "人鱼游戏抽奖记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Seapeoplerecord seapeoplerecord) {
        return toAjax(seapeoplerecordService.updateSeapeoplerecord(seapeoplerecord));
    }

    /**
     * 删除人鱼游戏抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeoplerecord:remove')")
    @Log(title = "人鱼游戏抽奖记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seapeoplerecordService.deleteSeapeoplerecordByIds(ids));
    }

    /**
     * 扭蛋机抽奖记录查询
     * @param userId
     * @return
     */
    @ApiOperation(value = "扭蛋机游戏抽奖记录查询")
    @GetMapping("/getSeapeoplerecord")
    public TableDataInfo getSeapeoplerecord(@RequestParam(value = "userId") Long userId) {
        startPage();
        return getDataTable(seapeoplerecordService.getSeapeoplerecord(userId));
    }


}
