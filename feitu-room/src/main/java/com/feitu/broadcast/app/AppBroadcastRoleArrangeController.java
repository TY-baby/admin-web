package com.feitu.broadcast.app;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.feitu.broadcast.service.IBroadcastRoomRoleService;
import io.swagger.annotations.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.feitu.broadcast.service.IBroadcastRoleArrangeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主持人管理Controller
 *
 * @author LJ
 * @date 2023-11-14
 */
@RestController
@RequestMapping("/app/arrange")
@Api(tags = "主持人操作")
public class AppBroadcastRoleArrangeController extends BaseController {
    @Autowired
    private IBroadcastRoleArrangeService broadcastRoleArrangeService;
    @Autowired
    private IBroadcastRoomRoleService broadcastRoomRoleService;

    /**
     * 获取房间角色列表
     */
    @ApiOperation("获取房间角色列表")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastRoomRole broadcastRoomRole) {
        List<BroadcastRoomRole> list = broadcastRoomRoleService.selectBroadcastRoomRoleList(broadcastRoomRole);
        return getDataTable(list);
    }

    /**
     * 查询角色管理列表
     */
    @ApiOperation("查询角色管理列表")
    @GetMapping("/findByRoleId/{roomRoleKey}/{roomId}")
            @ApiImplicitParam(name = "roomId", value = "房间Id")
    public TableDataInfo findByRoleId(@PathVariable("roomRoleKey") String roomRoleKey, @PathVariable("roomId") Long roomId) {
        List<BroadcastRoleArrange> list = broadcastRoleArrangeService.findByRoleId(roomRoleKey, roomId);
        return getDataTable(list);
    }


    /**
     * 操作主持人(设置或取消主持人)
     */

    @ApiOperation("操作主持人(设置或取消主持人)")
    @GetMapping("/operateRole")
    public AjaxResult operateRole(@Validated BroadcastRoleArrange broadcastRoleArrange) {
        return success(broadcastRoleArrangeService.operateRole(broadcastRoleArrange));
    }


}
