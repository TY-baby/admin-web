package com.feitu.treasurebox.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.treasurebox.domain.Seapeople;
import com.feitu.treasurebox.service.ISeapeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 人鱼玩法Controller
 *
 * @author feitu
 * @date 2023-11-15
 */
@RestController
@RequestMapping("/treasurebox/seapeople")
public class SeapeopleController extends BaseController
{
    @Autowired
    private ISeapeopleService seapeopleService;

    /**
     * 查询人鱼玩法列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:list')")
    @GetMapping("/list")
    public TableDataInfo list(Seapeople seapeople)
    {
        startPage();
        List<Seapeople> list = seapeopleService.selectSeapeopleList(seapeople);
        return getDataTable(list);
    }

    /**
     * 导出人鱼玩法列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:export')")
    @Log(title = "人鱼玩法", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Seapeople seapeople)
    {
        List<Seapeople> list = seapeopleService.selectSeapeopleList(seapeople);
        ExcelUtil<Seapeople> util = new ExcelUtil<Seapeople>(Seapeople.class);
        util.exportExcel(response, list, "人鱼玩法数据");
    }

    /**
     * 获取人鱼玩法详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(seapeopleService.selectSeapeopleById(id));
    }

    /**
     * 新增人鱼玩法
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:add')")
    @Log(title = "人鱼玩法", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Seapeople seapeople)
    {
        return toAjax(seapeopleService.insertSeapeople(seapeople));
    }

    /**
     * 修改人鱼玩法
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:edit')")
    @Log(title = "人鱼玩法", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Seapeople seapeople)
    {
        return toAjax(seapeopleService.updateSeapeople(seapeople));
    }

    /**
     * 删除人鱼玩法
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:seapeople:remove')")
    @Log(title = "人鱼玩法", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(seapeopleService.deleteSeapeopleByIds(ids));
    }
}
