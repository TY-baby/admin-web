package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Plcaedetalis;
import com.feitu.treasurebox.service.IPlcaedetalisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 魔法学院地点Controller
 *
 * @author feitu
 * @date 2023-11-08
 */
@RestController
@RequestMapping("/treasurebox/plcaedetalis")
public class PlcaedetalisController extends BaseController
{
    @Autowired
    private IPlcaedetalisService plcaedetalisService;

    /**
     * 查询魔法学院地点列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:list')")
    @GetMapping("/list")
    public TableDataInfo list(Plcaedetalis plcaedetalis)
    {
        startPage();
        List<Plcaedetalis> list = plcaedetalisService.selectPlcaedetalisList(plcaedetalis);
        return getDataTable(list);
    }

    /**
     * 导出魔法学院地点列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:export')")
    @Log(title = "魔法学院地点", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Plcaedetalis plcaedetalis)
    {
        List<Plcaedetalis> list = plcaedetalisService.selectPlcaedetalisList(plcaedetalis);
        ExcelUtil<Plcaedetalis> util = new ExcelUtil<Plcaedetalis>(Plcaedetalis.class);
        util.exportExcel(response, list, "魔法学院地点数据");
    }

    /**
     * 获取魔法学院地点详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(plcaedetalisService.selectPlcaedetalisById(id));
    }

    /**
     * 新增魔法学院地点
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:add')")
    @Log(title = "魔法学院地点", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Plcaedetalis plcaedetalis)
    {
        return toAjax(plcaedetalisService.insertPlcaedetalis(plcaedetalis));
    }

    /**
     * 修改魔法学院地点
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:edit')")
    @Log(title = "魔法学院地点", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Plcaedetalis plcaedetalis)
    {
        return toAjax(plcaedetalisService.updatePlcaedetalis(plcaedetalis));
    }

    /**
     * 删除魔法学院地点
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:plcaedetalis:remove')")
    @Log(title = "魔法学院地点", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(plcaedetalisService.deletePlcaedetalisByIds(ids));
    }
}
