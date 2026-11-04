package com.feitu.operate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.operate.domain.DatingHallData;
import com.feitu.operate.service.IDatingHallDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 交友厅数据
 *
 * @author feitu
 * @date 2023-12-05
 */
@RestController
@RequestMapping("/operate/datingHallData")
public class DatingHallDataController extends BaseController
{
    @Autowired
    private IDatingHallDataService datingHallDataService;

    /**
     * 查询实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:list')")
    @GetMapping("/list")
    public TableDataInfo list(DatingHallData datingHallData)
    {
        startPage();
        List<DatingHallData> list = datingHallDataService.selectDatingHallDataList(datingHallData);
        return getDataTable(list);
    }

    /**
     * 导出实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:export')")
    @Log(title = "实时数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DatingHallData datingHallData)
    {
        List<DatingHallData> list = datingHallDataService.selectDatingHallDataList(datingHallData);
        ExcelUtil<DatingHallData> util = new ExcelUtil<DatingHallData>(DatingHallData.class);
        util.exportExcel(response, list, "实时数据数据");
    }

    /**
     * 获取实时数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(datingHallDataService.selectDatingHallDataById(id));
    }

    /**
     * 新增实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:add')")
    @Log(title = "实时数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DatingHallData datingHallData)
    {
        return toAjax(datingHallDataService.insertDatingHallData(datingHallData));
    }

    /**
     * 修改实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:edit')")
    @Log(title = "实时数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DatingHallData datingHallData)
    {
        return toAjax(datingHallDataService.updateDatingHallData(datingHallData));
    }

    /**
     * 删除实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:datingHallData:remove')")
    @Log(title = "实时数据", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(datingHallDataService.deleteDatingHallDataByIds(ids));
    }
}
