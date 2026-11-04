package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituHelpFeedbackDto;
import com.feitu.app.service.FeituHelpFeedbackService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 14:09
 * \* Description:
 * \ 根据type获取帮助反馈列表
 */
@RestController
@RequestMapping("/feitu/helpFeedback")
public class AppFeituHelpFeedbackController extends BaseController {

    @Autowired
    private FeituHelpFeedbackService feituHelpFeedbackService;

    /***
     *	\* @param type 类型
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/18 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据type获取帮助反馈列表
     **/
    @GetMapping("/get")
    @RepeatSubmit(interval = 500)
    public AjaxResult getHelpFeedback(String type){
        Map<String, List<FeituHelpFeedbackDto>> result = feituHelpFeedbackService.getHelpFeedback(type);
        return ObjectUtils.isEmpty(result) ? error():success(result);
    }



}
