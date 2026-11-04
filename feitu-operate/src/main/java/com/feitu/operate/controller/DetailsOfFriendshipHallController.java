package com.feitu.operate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.operate.domain.DetailsOfFriendshipHall;
import com.feitu.operate.service.IDetailsOfFriendshipHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 *
 *
 * @author feitu
 * @date 2023-12-05
 */
@RestController
@RequestMapping("/operate/detailsOfFriendshipHall")
public class DetailsOfFriendshipHallController extends BaseController
{
    @Autowired
    private IDetailsOfFriendshipHallService detailsOfFriendshipHallService;

    /**
     * 查询实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:list')")
    @GetMapping("/list")
    public TableDataInfo list(DetailsOfFriendshipHall detailsOfFriendshipHall)
    {
        startPage();
        List<DetailsOfFriendshipHall> list = detailsOfFriendshipHallService.selectDetailsOfFriendshipHallList(detailsOfFriendshipHall);
        return getDataTable(list);
    }

    /**
     * 导出实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:export')")
    @Log(title = "实时数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DetailsOfFriendshipHall detailsOfFriendshipHall)
    {
        List<DetailsOfFriendshipHall> list = detailsOfFriendshipHallService.selectDetailsOfFriendshipHallList(detailsOfFriendshipHall);
        ExcelUtil<DetailsOfFriendshipHall> util = new ExcelUtil<DetailsOfFriendshipHall>(DetailsOfFriendshipHall.class);
        util.exportExcel(response, list, "实时数据数据");
    }

    /**
     * 获取实时数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(detailsOfFriendshipHallService.selectDetailsOfFriendshipHallById(id));
    }

    /**
     * 新增实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:add')")
    @Log(title = "实时数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DetailsOfFriendshipHall detailsOfFriendshipHall)
    {
        return toAjax(detailsOfFriendshipHallService.insertDetailsOfFriendshipHall(detailsOfFriendshipHall));
    }

    /**
     * 修改实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:edit')")
    @Log(title = "实时数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DetailsOfFriendshipHall detailsOfFriendshipHall)
    {
        return toAjax(detailsOfFriendshipHallService.updateDetailsOfFriendshipHall(detailsOfFriendshipHall));
    }

    /**
     * 删除实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:detailsOfFriendshipHall:remove')")
    @Log(title = "实时数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(detailsOfFriendshipHallService.deleteDetailsOfFriendshipHallByIds(ids));
    }
}
