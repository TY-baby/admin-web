package com.feitu.operate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.operate.domain.RealTimeData;
import com.feitu.operate.service.IRealTimeDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 实时数据Controller
 *
 * @author feitu
 * @date 2023-12-05
 */
@RestController
@RequestMapping("/operate/realTimeData")
public class RealTimeDataController extends BaseController
{
    @Autowired
    private IRealTimeDataService realTimeDataService;

    /**
     * 查询实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:list')")
    @GetMapping("/list")
    public TableDataInfo list(RealTimeData realTimeData)
    {
        startPage();
        List<RealTimeData> list = realTimeDataService.selectRealTimeDataList(realTimeData);
        return getDataTable(list);
    }

    /**
     * 导出实时数据列表
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:export')")
    @Log(title = "实时数据", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RealTimeData realTimeData)
    {
        List<RealTimeData> list = realTimeDataService.selectRealTimeDataList(realTimeData);
        ExcelUtil<RealTimeData> util = new ExcelUtil<RealTimeData>(RealTimeData.class);
        util.exportExcel(response, list, "实时数据数据");
    }

    /**
     * 获取实时数据详细信息
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(realTimeDataService.selectRealTimeDataById(id));
    }

    /**
     * 新增实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:add')")
    @Log(title = "实时数据", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RealTimeData realTimeData)
    {
        return toAjax(realTimeDataService.insertRealTimeData(realTimeData));
    }

    /**
     * 修改实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:edit')")
    @Log(title = "实时数据", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RealTimeData realTimeData)
    {
        return toAjax(realTimeDataService.updateRealTimeData(realTimeData));
    }

    /**
     * 删除实时数据
     */
    @PreAuthorize("@ss.hasPermi('operate:realTimeData:remove')")
    @Log(title = "实时数据", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(realTimeDataService.deleteRealTimeDataByIds(ids));
    }
}
