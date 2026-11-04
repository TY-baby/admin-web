package com.feitu.web.controller.system;

import com.feitu.app.web.service.SysRegisterService;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.model.RegisterBody;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 14:24
 * \* Description:
 * \ 后台注册
 */
@RestController
public class SysRegisterController extends BaseController {

    @Autowired
    private SysRegisterService registerService;

    /***
     *	\* @param appRegisterBody 注册信息
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 15:07
     *  \* @Author Predator
     *  \* @Description
     *  \*  用户注册服务
     **/
    @PostMapping("/register")
    @RepeatSubmit(interval = 500) //1秒内不能重复点击
    public AjaxResult register(@RequestBody RegisterBody registerBody) {
        return success(MessageUtils.message("user.register.success")).
                put(Constants.TOKEN, registerService.register(registerBody));
    }

    /***
     *	\* @param id 用户id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/17 11:53
     *  \* @Author Predator
     *  \* @Description
     *  \* 后台 注册通过时添加用户角色
     **/
    @PostMapping("/register/addroles")
    public AjaxResult addRoles() {
        return registerService.addRoles()? success(MessageUtils.message("user.register.success"))
                :error();
    }

}
