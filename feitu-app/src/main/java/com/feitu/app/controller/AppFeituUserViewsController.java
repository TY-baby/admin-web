package com.feitu.app.controller;

import com.feitu.app.service.FeituUserViewsService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * \* @author: Predator
 * \* Date: 2023/12/26 11:09
 * \* Description:
 * \ 用户访问记录接口
 */
@RestController
@RequestMapping("/feitu/userviews")
public class AppFeituUserViewsController extends BaseController {

    @Autowired
    private FeituUserViewsService feituUserViewsService;

    @PostMapping("/")
    public AjaxResult setView(){
        return success();
    }
}
