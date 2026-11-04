package com.feitu.app.controller.system;

import com.feitu.app.domain.FeituReportReview;
import com.feitu.app.domain.dto.FeituReportReviewDto;
import com.feitu.app.service.IFeituReportReviewService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 举报违规审核Controller
 *
 * @author feitu
 * @date 2023-10-17
 */
@RestController
@RequestMapping("/examine/review")
public class FeituReportReviewController extends BaseController {
    @Autowired
    private IFeituReportReviewService feituReportReviewService;

    /**
     * 查询举报违规审核列表
     */
    @PreAuthorize("@ss.hasPermi('examine:review:list')")
    @GetMapping("/list")
    public TableDataInfo list(FeituReportReview feituReportReview) {
        startPage();
        List<FeituReportReviewDto> list = feituReportReviewService.selectFeituReportReviewList(feituReportReview);

        return getDataTable(list);
    }

    /**
     * 获取举报违规审核详细信息
     */
    @PreAuthorize("@ss.hasPermi('examine:review:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(feituReportReviewService.selectFeituReportReviewById(id));
    }

    /**
     * 审核举报信息
     */
    @PreAuthorize("@ss.hasPermi('examine:review:edit')")
    @Log(title = "举报违规审核", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeituReportReview feituReportReview) {
        return toAjax(feituReportReviewService.updateFeituReportReview(feituReportReview));
    }

}
