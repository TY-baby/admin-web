package com.feitu.broadcast.app;

import com.feitu.broadcast.annotation.CheckRoomRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastMuted;
import com.feitu.broadcast.domain.vo.BroadcastMutedVo;
import com.feitu.broadcast.service.IBroadcastMutedService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 禁言记录Controller
 * 
 * @author LJ
 * @date 2023-12-26
 */
@RestController
@RequestMapping("/App/muted")
@Api(tags="禁言记录")
public class AppBroadcastMutedController extends BaseController
{
    @Autowired
    private IBroadcastMutedService broadcastMutedService;

    /**
     * 查询禁言记录列表
     */
    @ApiOperation(value="查询禁言列表")
    @CheckRoomRoleAnnotation()
    @GetMapping("/list")
    public AjaxResult list(BroadcastMuted broadcastMuted)
    {
        List<BroadcastMutedVo> list = broadcastMutedService.mutedList(broadcastMuted);
        return success(list);
    }

    /**
     * 添加禁言
     */
    @ApiOperation(value="添加禁言")
    @CheckRoomRoleAnnotation()
    @PostMapping
    public AjaxResult operation(@RequestBody BroadcastMuted broadcastMuted)
    {
        return toAjax(broadcastMutedService.operation(broadcastMuted));
    }
    /**
     * 根据用户id查看是否被禁言
     */
    @ApiOperation(value="根据用户id查看是否被禁言")
    @PostMapping ("/chackByUserId")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间id", required = true),
            @ApiImplicitParam(name = "debutLogId", value = "开播id", required = true),
            @ApiImplicitParam(name = "userId", value = "用户id", required = true)
    })
    public AjaxResult chackByUserId(@RequestBody BroadcastMuted broadcastMuted)
    {
        return success(broadcastMutedService.chackByUserId(broadcastMuted));
    }



}
