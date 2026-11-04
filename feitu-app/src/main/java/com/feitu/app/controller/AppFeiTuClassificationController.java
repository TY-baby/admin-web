package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituClassificationDto;
import com.feitu.app.service.IFeituClassificationService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/18 15:06
 * \* Description:
 * \ app查询主页类型
 */
@RestController
@RequestMapping("/feitu/classification")
@Api(tags = "app查询主页类型")
public class AppFeiTuClassificationController extends BaseController {

    @Autowired
    private IFeituClassificationService feituClassificationService;

    /***
     *	\* @param  description
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 15:10
     *  \* @Author Predator
     *  \* @Description
     *  \*  App获取主页分类信息
     **/
    @ApiOperation("App获取主页分类信息")
    @GetMapping("/get")
    public AjaxResult getClassification() {
        List<FeituClassificationDto> feituClassificationDtos = feituClassificationService.selectList();
        return ObjectUtils.isEmpty(feituClassificationDtos) ? error(MessageUtils.message("app.classification.error")) : success(feituClassificationDtos);
    }
}
