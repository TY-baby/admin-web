package com.feitu.app.controller;

import com.feitu.app.web.service.AppSysRegisterService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.model.AppRegisterBody;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * APP注册验证
 *
 * @author feitu
 */
@RestController
@RequestMapping("/feitu")
public class AppSysRegisterController extends BaseController {

    @Autowired
    private AppSysRegisterService appSysRegisterService;

    /***
     *	\* @param appRegisterBody 注册信息
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 15:07
     *  \* @Author Predator
     *  \* @Description
     *  \*  用户注册服务
     **/
    @PostMapping("/register")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult register(@RequestBody AppRegisterBody appRegisterBody) {
        return success(MessageUtils.message("user.register.success")).
                put(Constants.TOKEN,appSysRegisterService.register(appRegisterBody));
    }

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/27 15:24
     *  \* @Author Predator
     *  \* @Description
     *  \*  账号删除注销
     **/
    @PostMapping("/logoff")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult logOff() {
        return appSysRegisterService.logOff() ? success(MessageUtils.message("user.logout.success"))
                : error(MessageUtils.message("user.logout.error"));
    }
}
