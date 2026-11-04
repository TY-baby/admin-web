package com.feitu.app.controller;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/12/30 16:52
 * \* Description:
 * \
 */
@RestController
@RequestMapping("/test")
public class AppTestController extends BaseController {

    @Autowired
    SysUserInformationService sysUserInformationService;

    @GetMapping("/get")
    public AjaxResult get(){
        return success(SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation());
    }

    @PostMapping("/post")
    public AjaxResult post(){
        sysUserInformationService.increaseWealthValue(SecurityUtils.getUserId(),1L);
        return success();
    }
}
