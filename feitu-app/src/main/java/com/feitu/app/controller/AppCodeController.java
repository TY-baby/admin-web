package com.feitu.app.controller;

import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.service.IFeituCodeService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author Predator
 * @Date 2023/11/10 18:28
 * @Description 发送验证码
 */
@RestController
@RequestMapping("/feitu")
@Api(tags = "发送验证码")
public class AppCodeController extends BaseController {

    @Autowired
    IFeituCodeService iFeituCodeService;

    /**
     * @param username 手机号
     * @param type     作用样式
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2023/11/22 17:20
     * @Author Predator
     * @Description 获取验证码
     **/
    @ApiOperation(value = "获取验证码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "发送手机号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "type", value = "发送手机号", required = true, dataType = "Integer")
    })
    @PostMapping("/code")
    public AjaxResult getCode(@RequestParam("username") String username,
                              @RequestParam("type") Integer type) {
        return iFeituCodeService.getCode(username, type) ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/3 17:31
     * @Author Predator
     * @Description 修改密码获取验证码
     **/
    @PostMapping("/update/retrievePassword")
    public AjaxResult retrievePassword() {
        return iFeituCodeService.retrievePassword() ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

    /**
     * @param username 手机号
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2023/10/13 12:54
     * @Author Predator
     * @Description app验证码登录，获取验证码
     **/
    @ApiOperation(value = "app验证码登录，获取验证码")
    @ApiImplicitParam(name = "username", value = "发送手机号", required = true, dataType = "String")
    @PostMapping("/codeLoginCode")
    public AjaxResult codeLoginCode(String username) {
        return iFeituCodeService.codeLoginCode(username, CodeCacheConstants.LOGIN_CODE_KEY) ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

    /**
     * @param username 手机号
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2023/10/13 12:54
     * @Author Predator
     * @Description App注册验证码请求
     **/
    @ApiOperation(value = "App注册验证码请求")
    @ApiImplicitParam(name = "username", value = "发送手机号", required = true, dataType = "String")
    @PostMapping("/verificationCode")
    public AjaxResult verificationCode(String username) {
        return iFeituCodeService.appRegisterVerificationCode(username, CodeCacheConstants.APP_REGISTER_CODE_KEY) ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

    /**
     * @param username 手机号
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2023/11/10 18:58
     * @Author Predator
     * @Description APP修改密码获取验证码
     **/
    @PostMapping("/modify/verificationCode")
    @ApiOperation(value = "APP修改密码获取验证码")
    @ApiImplicitParam(name = "username", value = "发送手机号", required = true, dataType = "String")
    public AjaxResult modifyVerificationCode(String username) {
        return iFeituCodeService.appModifyVerificationCode(username, CodeCacheConstants.APP_MODIFY_PASSWORD_CODE_KEY) ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

    /**
     * @param username 号码
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2023/11/10 19:00
     * @Author Predator
     * @Description 后台注册获取验证码
     **/
    @ApiOperation(value = "后台注册获取验证码")
    @ApiImplicitParam(name = "username", value = "发送手机号", required = true, dataType = "String")
    @PostMapping("/background/verificationCode")
    public AjaxResult backgroundRegisterVerificationCode(String username) {
        return iFeituCodeService.backVerificationCode(username, CodeCacheConstants.BACKGROUND_REGISTER_CODE_KEY) ?
                success(MessageUtils.message("app.code.send.success"))
                : error(MessageUtils.message("app.code.send.error"));
    }

}
