package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituUserFeedbackDto;
import com.feitu.app.service.IFeituUserFeedbackService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/12/18 16:52
 * \* Description:
 * \ 用户反馈接口
 */
@RestController
@RequestMapping("/feitu/userFeedback")
public class AppFeituUserFeedbackController extends BaseController {

    @Autowired
    private IFeituUserFeedbackService feituUserFeedbackService;

    /***
     *	\* @param feituUserFeedbackDto 接受参数
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/18 16:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  用户反馈信息
     **/
    @PostMapping("/feedback")
    @RepeatSubmit(interval = 60000) //一分钟内不允许重复提交
    public AjaxResult insertFeedback(FeituUserFeedbackDto feituUserFeedbackDto) {
        return feituUserFeedbackService.insertFeedback(feituUserFeedbackDto) ?
                success("反馈成功！") : error("网络延迟，反馈失败！");
    }

}
