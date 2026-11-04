package com.feitu.app.controller.system;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 13:24
 * \* Description:
 * \ 后台注册效果
 */
@RestController
@RequestMapping("system/register")
public class FeituRegisterController extends BaseController {

    @Autowired
    private ISysUserService iSysUserService;

    @PostMapping("/")
    public AjaxResult GetRegister(){
        return success();
    }

}
