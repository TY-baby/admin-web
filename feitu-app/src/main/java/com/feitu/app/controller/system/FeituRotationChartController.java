package com.feitu.app.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.app.domain.FeituRotationChart;
import com.feitu.app.service.IFeituRotationChartService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主页轮播图Controller
 * 
 * @author feitu
 * @date 2023-10-18
 */
@RestController
@RequestMapping("/homepage/rotationchart")
public class FeituRotationChartController extends BaseController
{
    @Autowired
    private IFeituRotationChartService feituRotationChartService;

    /**
     * 查询主页轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituRotationChart feituRotationChart)
    {
        startPage();
        List<FeituRotationChart> list = feituRotationChartService.selectFeituRotationChartList(feituRotationChart);
        return getDataTable(list);
    }

    /**
     * 导出主页轮播图列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:export')")
    @Log(title = "主页轮播图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituRotationChart feituRotationChart)
    {
        List<FeituRotationChart> list = feituRotationChartService.selectFeituRotationChartList(feituRotationChart);
        ExcelUtil<FeituRotationChart> util = new ExcelUtil<FeituRotationChart>(FeituRotationChart.class);
        util.exportExcel(response, list, "主页轮播图数据");
    }

    /**
     * 获取主页轮播图详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(feituRotationChartService.selectFeituRotationChartById(id));
    }

    /**
     * 新增主页轮播图
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:add')")
    @Log(title = "主页轮播图", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeituRotationChart feituRotationChart)
    {
        return toAjax(feituRotationChartService.insertFeituRotationChart(feituRotationChart));
    }

    /**
     * 修改主页轮播图
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:edit')")
    @Log(title = "主页轮播图", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituRotationChart feituRotationChart)
    {
        return toAjax(feituRotationChartService.updateFeituRotationChart(feituRotationChart));
    }

    /**
     * 删除主页轮播图
     */
    @PreAuthorize("@ss.hasPermi('homepage:rotationchart:remove')")
    @Log(title = "主页轮播图", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feituRotationChartService.deleteFeituRotationChartByIds(ids));
    }
}
