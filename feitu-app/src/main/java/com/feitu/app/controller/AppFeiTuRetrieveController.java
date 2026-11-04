package com.feitu.app.controller;

import com.feitu.app.web.service.AppRetrieveService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/10/13 11:27
 * \* Description:
 * \ 找回密码
 */
@Api("修改密码")
@RestController
@RequestMapping("/feitu")
public class AppFeiTuRetrieveController extends BaseController {

    @Autowired
    private AppRetrieveService appRetrieveService;

    /***
     *	\* @param username 手机号（用户账号）
     *	\* @param code 验证码
     *	\* @param type 样式 1登录里面验证码修改
     *	\* @return java.lang.String
     *  \* @Date 2023/10/13 11:26
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改密码验证码校验
     **/
    @ApiOperation(value = "修改密码的验证码 验证")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "手机号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "code", value = "修改用户密码的 验证码", required = true, dataType = "String")
    })
    @PostMapping("/retrievePassword")
    public AjaxResult retrievePassword(String username, String code, String type) {
        //返回标识
        String result = appRetrieveService.retrievePassword(username, code, type);
        return ObjectUtils.isEmpty(username) ? error(MessageUtils.message("user.jcaptcha.error")) :
                AjaxResult.success(MessageUtils.message("app.code.match.success"), result);
    }

    /***
     *	\* @param userid 账号id
     *	\* @param password 密码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 13:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证码  修改密码
     **/
    @ApiOperation(value = "验证码  修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userid", value = "用户id", required = true, dataType = "String"),
            @ApiImplicitParam(name = "password", value = "新密码", required = true, dataType = "String")
    })
    @PostMapping("/updatePassword")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult updateCodePassword(String result, String password) {
        return appRetrieveService.updateCodePassword(result, password) ?
                success(MessageUtils.message("app.password.update.success"))
                : error(MessageUtils.message("app.password.update.error"));
    }

    /***
     *	\* @param oldPassword 旧密码
     *	\* @param newPassword 新密码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 13:55
     *  \* @Author Predator
     *  \* @Description
     *  \*  有token根据旧密码修改密码
     **/
    @ApiOperation(value = "有token根据旧密码修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "oldPassword", value = "旧密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, dataType = "String")
    })
    @PostMapping("/updateByPassword")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult updateByPassword(String oldPassword, String newPassword) {
        return appRetrieveService.updateByPassword(oldPassword, newPassword) ?
                success(MessageUtils.message("app.password.update.success"))
                : error(MessageUtils.message("app.password.update.error"));
    }

}
