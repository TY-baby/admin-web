package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituReportReviewDto;
import com.feitu.app.service.IFeituReportReviewService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/10/17 15:39
 * \* Description:
 * \ app端举报信息创建
 */
@Api(tags = "app端举报信息创建")
@RestController
@RequestMapping("/feitu/reportReview")
public class AppFeituReportReviewController extends BaseController {

    @Autowired
    private IFeituReportReviewService feituReportReviewService;


    /***
     *	\* @param files 上传的违规图片
     *	\* @param feituReportReview 举报信息
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 11:24
     *  \* @Author Predator
     *  \* @Description
     *  \*  举报用户请求
     **/
    @ApiOperation(value = "举报用户请求")
    @ApiImplicitParam(name = "feituReportReviewDto", value = "举报对象", required = true,
            dataType = "feituReportReviewDto",dataTypeClass = FeituReportReviewDto.class)
    @PostMapping("/insert")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult createReportReview(@RequestBody FeituReportReviewDto feituReportReviewDto) {
        return feituReportReviewService.insertFeituReportReview(feituReportReviewDto) ?
                success(MessageUtils.message("app.reportReview.success"))
                : error(MessageUtils.message("app.reportReview.error"));
    }

    /***
     *	\* @param feituReportReviewDto 申诉参数
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/7 15:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据id申诉
     **/
    @PostMapping("/appeal")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult appealReportReview(Long id) {
        return feituReportReviewService.appealReportReview(id) ?
                success(MessageUtils.message("app.reportReview.appeal.success"))
                : error(MessageUtils.message("app.reportReview.appeal.error"));
    }
}
