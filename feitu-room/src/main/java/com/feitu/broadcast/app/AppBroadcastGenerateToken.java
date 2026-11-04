package com.feitu.broadcast.app;

import com.feitu.broadcast.service.IBroadcastGenerateTokenService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * 直播间Tonke
 * Controller
 *
 *@author LJ
 *@date 2023/10/30
 */
@RestController
@RequestMapping("/app/generateToken")
@Api(tags="直播间Tonke")
public class AppBroadcastGenerateToken extends BaseController {
    @Autowired
    private IBroadcastGenerateTokenService iBroadcastGenerateTokenService;


    @GetMapping("/getBaseToken")
    @ApiOperation("获取基础Token")
    public AjaxResult getBaseToken() {
        return success(iBroadcastGenerateTokenService.getBaseToken());
    }


    @GetMapping("/getAuthorityToken/{roomId}")
    @ApiOperation(value = "获取权限Token")
    @ApiImplicitParam(name = "roomId", value = "房间Id", required = true, dataType = "String", paramType = "path", dataTypeClass = String.class)
    public AjaxResult getAuthorityToken(@PathVariable String roomId) {
        return success(iBroadcastGenerateTokenService.getAuthorityToken(roomId));
    }

}
