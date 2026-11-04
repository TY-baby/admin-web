package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituRotationChartDto;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.app.service.IFeituRotationChartService;
import com.feitu.common.utils.MessageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * \* @author: Predator
 * \* Date: 2023/10/18 17:03
 * \* Description:
 * \ App主页获取轮播图
 */
@RestController
@RequestMapping("/feitu/rotationchart")
public class AppRotationChartController extends BaseController {

    @Autowired
    private IFeituRotationChartService iFeituRotationChartService;

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/18 17:06
     *  \* @Author Predator
     *  \* @Description
     *  \*  App主页获取轮播图
     **/
    @GetMapping("/get")
    public AjaxResult getRotationChart() {
        List<FeituRotationChartDto> feituRotationChartDtos = iFeituRotationChartService.selectList();
        return ObjectUtils.isEmpty(feituRotationChartDtos) ? error(MessageUtils.message("app.rotation.chart.error"))
                : success(feituRotationChartDtos);
    }
}
