package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastDefBkgd;
import com.feitu.broadcast.service.IBroadcastDefBkgdService;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.Param;
import com.feitu.common.annotation.ParamCheck;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 系统默认房间背景图Controller
 * 
 * @author LJ
 * @date 2023-12-18
 */
@RestController
@Api(tags = "系统背景图")
@RequestMapping("/app/bkgd")
public class AppBroadcastDefBkgdController extends BaseController
{
    @Autowired
    private IBroadcastDefBkgdService broadcastDefBkgdService;

    /**
     * 查询系统默认房间背景图列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "获取系统背景列表")
    public AjaxResult list(BroadcastDefBkgd broadcastDefBkgd)
    {
        List<BroadcastDefBkgd> list = broadcastDefBkgdService.selectBroadcastDefBkgdList(broadcastDefBkgd);
        return success(list);
    }

    /**
     * 获取系统默认房间背景图详细信息
     */
    @GetMapping(value = "/{defBkgdId}")
    @ApiOperation(value = "获取系统背景信息")
    @ParamCheck({@Param(name = "房间背景图Id",key="defBkgdId")})
    public AjaxResult getInfo(@PathVariable("defBkgdId") Long defBkgdId)
    {
        return success(broadcastDefBkgdService.selectBroadcastDefBkgdByDefBkgdId(defBkgdId));
    }

    /**
     * 获取系统默认房间背景图详细信息
     */
    @GetMapping(value = "/{defBkgdId}/{roomId}")
    @ApiOperation(value = "设置房间背景图")
    @ParamCheck({@Param(name = "房间背景图Id",key="defBkgdId")})
    public AjaxResult updateDefBkgd(@PathVariable("defBkgdId") Long defBkgdId,@PathVariable("roomId") Long roomId)
    {
        return success(broadcastDefBkgdService.updateDefBkgd(defBkgdId,roomId));
    }


}
