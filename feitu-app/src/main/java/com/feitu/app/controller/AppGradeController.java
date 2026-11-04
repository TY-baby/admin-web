package com.feitu.app.controller;

import com.feitu.app.domain.dto.GradeDto;
import com.feitu.app.service.IFeituUserGradeService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 *  @author: Predator
 *  @Date 2023/10/30 13:55
 *  @Description app端等级限制查看
 */
@RestController
@RequestMapping("/feitu/grade")
public class AppGradeController extends BaseController {

    @Autowired
    private IFeituUserGradeService iFeituUserGradeService;

    /**
     *	 @return com.feitu.common.core.domain.AjaxResult
     *   @Date 2023/10/30 14:09
     *   @Author Predator
     *   @Description 获取财富等级
     **/
    @GetMapping("/get/wealth")
    public AjaxResult getWealth(){
        GradeDto gradeDto = iFeituUserGradeService.getWealth();
        return ObjectUtils.isEmpty(gradeDto) ? error(MessageUtils.message("app.wealth.error"))
                :success(gradeDto);
    }

    /**
     *	 @return com.feitu.common.core.domain.AjaxResult
     *   @Date 2023/10/30 14:09
     *   @Author Predator
     *   @Description 获取魅力等级
     **/
    @GetMapping("/get/charm")
    public AjaxResult getCharm(){
        GradeDto gradeDto = iFeituUserGradeService.getCharm();
        return ObjectUtils.isEmpty(gradeDto) ? error(MessageUtils.message("app.charm.error"))
                :success(gradeDto);
    }

    /***
     *	\* @param type 财富魅力
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/12 20:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己等级
     **/
    @GetMapping("/get/grade")
    public AjaxResult getGrade(String type){
        Map<String,String> result =  iFeituUserGradeService.getGrade(type);
        return ObjectUtils.isEmpty(result) ? error(MessageUtils.message("app.error"))
                :success(result);
    }
}
