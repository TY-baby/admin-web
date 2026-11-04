package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituRuleDto;
import com.feitu.app.service.IFeituRuleService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/20 18:27
 * \* Description:
 * \ 活动规则查询
 */
@RestController
@RequestMapping("/feitu/rule")
public class AppFeiTuRuleController extends BaseController {

    @Autowired
    private IFeituRuleService iFeituRuleService;

    /***
     *	\* @param name 规则名字
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/20 18:32
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据规则名字获取一个规则数据
     **/
    @GetMapping("/get")
    public AjaxResult getFeiTuRule(String name){
        FeituRuleDto feituRuleDto = iFeituRuleService.getFeiTuRule(name);
        return ObjectUtils.isEmpty(feituRuleDto)?error(MessageUtils.message("app.rule.error"))
                :success(feituRuleDto);
    }

    /***
     *	\* @param name 规则名字数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/20 18:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据一组数据获取规则组
     **/
    @GetMapping("/gets")
    public AjaxResult getFeiTuRule(@RequestBody List<String> names){
        List<FeituRuleDto> feituRuleDtos = iFeituRuleService.getFeiTuRules(names);
        return ObjectUtils.isEmpty(feituRuleDtos)?error(MessageUtils.message("app.rule.error"))
                :success(feituRuleDtos);
    }
}
