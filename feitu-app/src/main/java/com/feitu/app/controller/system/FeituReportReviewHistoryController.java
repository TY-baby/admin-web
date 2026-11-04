package com.feitu.app.controller.system;

import com.feitu.app.domain.FeituReportReview;
import com.feitu.app.domain.dto.FeituReportReviewDto;
import com.feitu.app.service.IFeituReportReviewService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 举报违规审核Controller
 *
 * @author feitu
 * @date 2023-10-17
 */
@RestController
@RequestMapping("/examine/reviewhistory")
public class FeituReportReviewHistoryController extends BaseController {
    @Autowired
    private IFeituReportReviewService feituReportReviewService;

    /**
     * 查询举报违规审核列表
     */
    @PreAuthorize("@ss.hasPermi('examine:reviewhistory:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituReportReview feituReportReview) {
        startPage();
        List<FeituReportReviewDto> list = feituReportReviewService.selectFeituReviewHistoryList(feituReportReview);
        return getDataTable(list);
    }

    /**
     * 导出举报违规审核列表
     */
    @PreAuthorize("@ss.hasPermi('examine:reviewhistory:export')")
    @Log(title = "举报违规审核", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FeituReportReview feituReportReview) {
        List<FeituReportReviewDto> list = feituReportReviewService.selectFeituReportReviewList(feituReportReview);
        ExcelUtil<FeituReportReviewDto> util = new ExcelUtil<FeituReportReviewDto>(FeituReportReviewDto.class);
        util.exportExcel(response, list, "举报违规审核数据");
    }

    /**
     * 获取举报违规审核详细信息
     */
    @PreAuthorize("@ss.hasPermi('examine:reviewhistory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(feituReportReviewService.selectFeituReportReviewById(id));
    }

    /**
     * 修改举报违规审核结果
     */
    @PreAuthorize("@ss.hasPermi('examine:reviewhistory:edit')")
    @Log(title = "举报违规审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituReportReview feituReportReview) {
        return toAjax(feituReportReviewService.updateFeituReportReview(feituReportReview));
    }

    /**
     * 删除举报违规审核
     */
    @PreAuthorize("@ss.hasPermi('examine:reviewhistory:remove')")
    @Log(title = "举报违规审核", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(feituReportReviewService.deleteFeituReportReviewByIds(ids));
    }
}
