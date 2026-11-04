package com.feitu.law.app;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.law.constant.NumberConstant;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.domain.LawSpecial;
import com.feitu.law.service.ILawSpecialService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 靓号管理Controller
 *
 * @author LJ
 * @date 2023-12-04
 */
@RestController
@RequestMapping("/app/special")
@Api(tags = "房间靓号")
public class AppLawSpecialController extends BaseController {
    @Autowired
    private ILawSpecialService broadcastSpecialService;

    /**
     * 查询靓号管理列表
     */
    @GetMapping("/list")
    @ApiOperation("查询靓号管理列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "specialType",value = "靓号类型（0：个人-1：厅播）",required = true)
    })
    public AjaxResult list(LawSpecial lawSpecial) {
        List<LawSpecial> list = broadcastSpecialService.findList(lawSpecial);
        return success(list);
    }

    /**
     * 我的靓号
     */
    @GetMapping("/mySpecial")
    @ApiOperation("我的靓号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "specialType",value = "靓号类型（0：个人-1：厅播）",required = true)
    })
    public AjaxResult mySpecial(LawSpecial lawSpecial) {
        List<LawSpecial> list = broadcastSpecialService.mySpecial(lawSpecial);
        return success(list);
    }

    /**
     * 购买
     */
    @Log(title = "购买", businessType = BusinessType.INSERT)
    @PostMapping("/buySpecial")
    @ApiOperation("购买")
    public AjaxResult buySpecial(@RequestBody @Validated LawRoomSpecial lawRoomSpecial) {

        lawRoomSpecial.setObtainType(NumberConstant.ONE_STRING);
        return toAjax(broadcastSpecialService.giveSpecial(lawRoomSpecial));
    }

    /**
     * 使用靓号
     */
    @Log(title = "使用靓号", businessType = BusinessType.INSERT)
    @PostMapping("/useSpecial")
    @ApiOperation("使用靓号")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "specialType", value = "靓号类型",required = true ),
            @ApiImplicitParam(name = "specialId", value = "靓号id",required = true)
    })
    public AjaxResult useSpecial(@RequestBody LawSpecial lawSpecial) {
        return toAjax(broadcastSpecialService.useSpecial(lawSpecial));
    }


}
