package com.feitu.app.controller;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

/**
 * \* @author: Predator
 * \* Date: 2023/10/21 14:36
 * \* Description:
 * \ 联系官网静态请求
 */
@RestController
@RequestMapping("/feitu/contacttheofficial")
@Api(tags = "联系官网静态请求")
public class AppFeiTuContactTheOfficialController extends BaseController {

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/15 10:55
     *  \* @Author Predator
     *  \* @Description
     *  \*
     **/
    @GetMapping("/get")
    @ApiOperation("联系官网静态请求")
    public AjaxResult get(){
        HashMap<String,String> map = new HashMap<>();
        map.put("wechat",MessageUtils.message("official.wechat"));
        map.put("QQ",MessageUtils.message("official.QQ"));
        map.put("QRCode",MessageUtils.message("official.QRCode"));
        return success(map);
    }
}
