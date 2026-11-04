package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Magicrecord;
import com.feitu.treasurebox.service.IMagicrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.Serializable;
import java.util.List;

/**
 * 魔法学院玩法抽奖记录Controller
 *
 * @author feitu
 * @date 2023-11-07
 */
@RestController
@RequestMapping("/treasurebox/magicrecord")
public class MagicrecordController extends BaseController implements Serializable
{
    @Autowired
    private IMagicrecordService magicrecordService;

    /**
     * 查询魔法学院玩法抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(Magicrecord magicrecord)
    {
        startPage();
        List<Magicrecord> list = magicrecordService.selectMagicrecordList(magicrecord);
        return getDataTable(list);
    }

    /**
     * 导出魔法学院玩法抽奖记录列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:export')")
    @Log(title = "魔法学院玩法抽奖记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Magicrecord magicrecord)
    {
        List<Magicrecord> list = magicrecordService.selectMagicrecordList(magicrecord);
        ExcelUtil<Magicrecord> util = new ExcelUtil<Magicrecord>(Magicrecord.class);
        util.exportExcel(response, list, "魔法学院玩法抽奖记录数据");
    }

    /**
     * 获取魔法学院玩法抽奖记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(magicrecordService.selectMagicrecordById(id));
    }

    /**
     * 新增魔法学院玩法抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:add')")
    @Log(title = "魔法学院玩法抽奖记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Magicrecord magicrecord)
    {
        return toAjax(magicrecordService.insertMagicrecord(magicrecord));
    }

    /**
     * 修改魔法学院玩法抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:edit')")
    @Log(title = "魔法学院玩法抽奖记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Magicrecord magicrecord)
    {
        return toAjax(magicrecordService.updateMagicrecord(magicrecord));
    }

    /**
     * 删除魔法学院玩法抽奖记录
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicrecord:remove')")
    @Log(title = "魔法学院玩法抽奖记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(magicrecordService.deleteMagicrecordByIds(ids));
    }

}
