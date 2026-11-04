package com.feitu.app.controller;

import com.feitu.app.web.service.AppLoginService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.model.AppThirdLoginBody;
import com.feitu.common.core.domain.model.LoginBody;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/10/12 16:23
 * \* Description:
 * \ App登录
 */
@RestController
@RequestMapping("/feitu")
@Api(tags = "App登录")
public class AppFeiTuLoginController {

    @Autowired
    private AppLoginService appLoginService;

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @ApiOperation(value = "密码登录方法")
    @ApiModelProperty(value = "登录对象", required = true)
    @PostMapping("/login")
    @RepeatSubmit(interval = 500) //0.5秒内不能重复点击
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        String token = appLoginService.login(loginBody);
        return StringUtils.isEmpty(token) ? AjaxResult.error(MessageUtils.message("app.login.error")) :
                AjaxResult.success(MessageUtils.message("app.login.success")).
                        put("token", token);
    }

    /***
     *	\* @param  description
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/22 10:30
     *  \* @Author Predator
     *  \* @Description
     *  \*  手机验证码登录
     **/
    @ApiOperation(value = "短信登录方法")
    @ApiModelProperty(value = "登录对象", required = true)
    @PostMapping("/codeLogin")
    @RepeatSubmit(interval = 500) //0.5秒内不能重复点击
    public AjaxResult codeLogin(@RequestBody LoginBody loginBody) {
        String token = appLoginService.codeLogin(loginBody);
        return StringUtils.isEmpty(token) ? AjaxResult.error(MessageUtils.message("app.login.error")) :
                AjaxResult.success(MessageUtils.message("app.login.success")).put("token", token);
    }

    /**
     * 微信登录方法
     *
     * @param appThirdLoginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login/wechat")
    public AjaxResult loginwechat(@RequestBody AppThirdLoginBody appThirdLoginBody) {
        String token = appLoginService.thirdLogin(appThirdLoginBody, "wechat");
        return StringUtils.isEmpty(token) ? AjaxResult.error(MessageUtils.message("app.login.error")) :
                AjaxResult.success(MessageUtils.message("app.login.success")).put("token", token);
    }

    /**
     * QQ登录方法
     *
     * @param appThirdLoginBody 登录信息
     * @return 结果
     */
    @PostMapping("/login/QQ")
    public AjaxResult login(@RequestBody AppThirdLoginBody appThirdLoginBody) {
        String token = appLoginService.thirdLogin(appThirdLoginBody, "QQ");
        return StringUtils.isEmpty(token) ? AjaxResult.error(MessageUtils.message("app.login.error")) :
                AjaxResult.success(MessageUtils.message("app.login.success")).put("token", token);
    }

    /**
     * App退出登录
     *
     * @return
     */
    @PostMapping("/logout")
    public AjaxResult logout() {
        appLoginService.appLogout();
        return AjaxResult.success(MessageUtils.message("app.logout.success"));
    }

}
