package com.feitu.app.controller;

import com.feitu.app.domain.dto.FeituUserAgreementDto;
import com.feitu.app.service.FeituSharedInventoryAService;
import com.feitu.app.service.IFeituUserAgreementService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * \* @author: Predator
 * \* Date: 2023/10/20 13:52
 * \* Description:
 * \ 协议获取
 */
@RestController
@RequestMapping("/feitu/agreement")
@Api(tags = "协议获取")
public class AppFeituUserAgreementController extends BaseController {

    @Autowired
    private IFeituUserAgreementService iFeituUserAgreementService;

    @Autowired
    private FeituSharedInventoryAService sharedInventoryAService;

    /***
     *	\* @param type 类型
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/23 10:25
     *  \* @Author Predator
     *  \* @Description
     *  \*  （单个协议获取）获取协议类型
     **/
    @ApiOperation(value = "查询协议")
    @ApiImplicitParam(name = "type", value = "协议类型", required = true, dataType = "String")
    @GetMapping("/getType")
    public AjaxResult getType(Integer type) {
        List<FeituUserAgreementDto> feituUserAgreementDtos = iFeituUserAgreementService.getType(type);
        return ObjectUtils.isEmpty(feituUserAgreementDtos) ? error("没有" + type + "类型的协议")
                : success(feituUserAgreementDtos.get(0));
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/2 13:05
     * @Author Predator
     * @Description (关于我们)获取协议列表
     **/
    @ApiOperation(value = "查询协议列表")
    @GetMapping("/getAgreement")
    public AjaxResult getAgreement(){
        List<FeituUserAgreementDto> feituUserAgreementDtos = iFeituUserAgreementService.getAgreement();
        return ObjectUtils.isEmpty(feituUserAgreementDtos) ? error("网络延迟！")
                : success(feituUserAgreementDtos);
    }

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/4 14:19
     * @Author Predator
     * @Description 共享清单接口
     **/
    @GetMapping("/sharedInventory")
    public AjaxResult getSharedInventory(){
        Map<String,Object> result = sharedInventoryAService.getSharedInventory();
        return success(result);
    }
}
