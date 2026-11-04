package com.feitu.trends.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.trends.domain.TrendsReport;
import com.feitu.trends.service.ITrendsReportService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 举报动态Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/trends/report")
@Api(tags = "动态举报")
public class TrendsReportController extends BaseController
{
    @Autowired
    private ITrendsReportService trendsReportService;

    /**
     * 查询举报动态列表
     */
    @PreAuthorize("@ss.hasPermi('trends:report:list')")
    @GetMapping("/list")
    public TableDataInfo list(TrendsReport trendsReport)
    {
        startPage();
        List<TrendsReport> list = trendsReportService.selectTrendsReportList(trendsReport);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('trends:report:selectReportList')")
    @GetMapping("/selectReportList")
    public TableDataInfo selectReportList(TrendsReport trendsReport)
    {
        startPage();
        List<TrendsReport> list = trendsReportService.selectReportList(trendsReport);
        return getDataTable(list);
    }


    /**
     * 导出举报动态列表
     */
    @PreAuthorize("@ss.hasPermi('trends:report:export')")
    @Log(title = "举报动态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TrendsReport trendsReport)
    {
        List<TrendsReport> list = trendsReportService.selectTrendsReportList(trendsReport);
        ExcelUtil<TrendsReport> util = new ExcelUtil<TrendsReport>(TrendsReport.class);
        util.exportExcel(response, list, "举报动态数据");
    }

    /**
     * 获取举报动态详细信息
     */
    @PreAuthorize("@ss.hasPermi('trends:report:query')")
    @GetMapping(value = "/{reportId}")
    public AjaxResult getInfo(@PathVariable("reportId") Long reportId)
    {
        return success(trendsReportService.selectTrendsReportByReportId(reportId));
    }

    /**
     * 新增举报动态
     */
    @PreAuthorize("@ss.hasPermi('trends:report:add')")
    @Log(title = "举报动态", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TrendsReport trendsReport)
    {
        return toAjax(trendsReportService.insertTrendsReport(trendsReport));
    }

    /**
     * 修改举报动态
     */
    @PreAuthorize("@ss.hasPermi('trends:report:edit')")
    @Log(title = "举报动态", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TrendsReport trendsReport)
    {
        return toAjax(trendsReportService.updateTrendsReport(trendsReport));
    }

    /**
     * 删除举报动态
     */
    @PreAuthorize("@ss.hasPermi('trends:report:remove')")
    @Log(title = "举报动态", businessType = BusinessType.DELETE)
	@DeleteMapping("/{reportIds}")
    public AjaxResult remove(@PathVariable Long[] reportIds)
    {
        return toAjax(trendsReportService.deleteTrendsReportByReportIds(reportIds));
    }
    @PostMapping("/report")
    @ApiOperation("举报动态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "reportedUserId",value = "被举报人id",required = true, dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "trendsId",value = "动态id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "commentId",value = "评论id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "reply_id",value = "回复id",dataType = "Long",dataTypeClass = Long.class),
            @ApiImplicitParam(name = "reportImg",value = "举报的图片",required = true,dataType = "string",dataTypeClass = String.class),
            @ApiImplicitParam(name = "reportedContext",value = "举报原因",required = true,dataType = "Long",dataTypeClass = String.class),
    })
    public AjaxResult report(@RequestBody TrendsReport trendsReport){
        return toAjax(trendsReportService.report(trendsReport));
    }

    @PostMapping("/process")
    @PreAuthorize("@ss.hasPermi('trends:report:process')")
    public AjaxResult process(@RequestBody TrendsReport trendsReport){
        return toAjax(trendsReportService.updateReport(trendsReport));
    }

}
