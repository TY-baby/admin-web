package com.feitu.app.controller;

import com.feitu.broadcast.domain.BroadcastLabel;
import com.feitu.broadcast.service.IBroadcastLabelService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/10/18 16:29
 * \* Description:
 * \ app端个人标签
 */
@RestController
@RequestMapping("/feitu/personalitytag")
@Api(tags = "app端个人标签")
public class AppFeituPersonalityTagController extends BaseController {

    @Autowired
    private IBroadcastLabelService iBroadcastLabelService;

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 16:30
     *  \* @Author Predator
     *  \* @Description
     *  \*  App查询所有个人标签
     **/
    @ApiOperation("App查询所有个人标签")
    @GetMapping("/get")
    public AjaxResult getPersonalityTag() {
        Map<Long, String> collect = iBroadcastLabelService.list().stream().
                collect(Collectors.toMap(BroadcastLabel::getLabelId, BroadcastLabel::getLabelName));
        return ObjectUtils.isEmpty(collect) ? error(MessageUtils.message("app.tag.error"))
                : success(collect);
    }
}
