package com.feitu.app.service;

import com.feitu.app.domain.FeituHelpFeedback;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.dto.FeituHelpFeedbackDto;

import java.util.List;
import java.util.Map;

/**
* @author 淼宇
* @description 针对表【feitu_help_feedback(帮助与反馈列表 表)】的数据库操作Service
* @createDate 2023-12-18 14:06:31
*/
public interface FeituHelpFeedbackService extends IService<FeituHelpFeedback> {

    /***
     *	\* @param type 帮助与反馈的type(可以为null)
     *	\* @return java.util.List<com.feitu.app.domain.dto.FeituHelpFeedbackDto>
     *  \* @Date 2023/12/18 14:36
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据type获取帮助反馈列表
     **/
//    List<FeituHelpFeedbackDto> getHelpFeedback(String type);
    Map<String,List<FeituHelpFeedbackDto>> getHelpFeedback(String type);
}
