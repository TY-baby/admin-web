package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituViolationTypeDto;
import com.feitu.app.service.IFeituViolationTypeService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/21 13:21
 * \* Description:
 * \ 举报类型获取
 */
@RestController
@RequestMapping("/feitu/violationType")
public class AppFeituViolationTypeController extends BaseController {

    @Autowired
    private IFeituViolationTypeService iFeituViolationTypeService;

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 11:37
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取举报类型
     **/
    @GetMapping("/get")
    public AjaxResult getViolationType() {
        List<FeituViolationTypeDto> feituViolationTypeDtos = iFeituViolationTypeService.getViolationTypes();
        return ObjectUtils.isEmpty(feituViolationTypeDtos) ? error(MessageUtils.message("app.reportReview.type.error"))
                : success(feituViolationTypeDtos);
    }
}
