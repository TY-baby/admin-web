package com.feitu.broadcast.controller;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

import static com.feitu.common.constant.NumberConstant.ONE_STRING;
import static com.feitu.common.constant.NumberConstant.TWO_STRING;
import static com.feitu.common.enums.BusinessType.EXPORT;

/**
 * 房间（直播间）Controller
 *
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/room")
@Api(tags = "后台房间接口")
public class BroadcastRoomController extends BaseController {
    @Autowired
    private IBroadcastRoomService broadcastRoomService;

    /**
     * 查询房间（直播间）列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation
    public TableDataInfo list(BroadcastRoomDto broadcastRoomDto) {
        startPage();
        if (ONE_STRING.equals(broadcastRoomDto.getRoomType()))
            broadcastRoomDto.setRoomInspect(ONE_STRING);
        List<BroadcastRoomVo> list = broadcastRoomService.selectBroadcastRoomList(broadcastRoomDto);
        return getDataTable(list);
    }

    /**
     * 查询房间（直播间）列表(未审核)
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:audit_list')")
    @GetMapping("/auditList")
    @ChackRoleAnnotation
    public TableDataInfo auditList(BroadcastRoomDto broadcastRoomDto) {
        startPage();
        broadcastRoomDto.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        broadcastRoomDto.setRoomInspect(TWO_STRING);
        List<BroadcastRoomVo> list = broadcastRoomService.selectBroadcastRoomList(broadcastRoomDto);
        return getDataTable(list);
    }

    /**
     * 导出房间（直播间）列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:export')")
    @Log(title = "房间（直播间）", businessType = EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation
    public void export(HttpServletResponse response, BroadcastRoomDto broadcastRoomDto) {
        List<BroadcastRoomVo> list = broadcastRoomService.selectBroadcastRoomList(broadcastRoomDto);
        ExcelUtil<BroadcastRoomVo> util = new ExcelUtil<BroadcastRoomVo>(BroadcastRoomVo.class);
        util.exportExcel(response, list, "房间（直播间）数据");
    }

    /**
     * 获取房间（直播间）详细信息
     */
    @ApiImplicitParam(name = "roomId", value = "房间Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('broadcast:room:query')")
    @GetMapping(value = "/{roomId}")
    public AjaxResult getInfo(@PathVariable("roomId") Long roomId) {
        return success(broadcastRoomService.selectBroadcastRoomByRoomId(roomId));
    }

    /**
     * 获取在线的直播间
     */
    @ApiImplicitParam(name = "guild", value = "公会Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('broadcast:room:query')")
    @GetMapping(value = "/getActiveRoom/{guild}")
    public AjaxResult getActiveRoom(@PathVariable("guild") Long guild) {
        return success(broadcastRoomService.getActiveRoom(guild));
    }

    /**
     * 房间详细信息
     */
    @ApiOperation("房间详细信息")
    @ApiImplicitParam(name = "roomId", value = "房间Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @GetMapping(value = "/findRoomInfo/{roomId}")
    @ChackRoleAnnotation(1)
    public AjaxResult findRoomInfo(@PathVariable("roomId") Long roomId,Long guildId) {
        return success(broadcastRoomService.findRoomInfo(roomId,guildId));
    }

    /**
     * 新增房间（直播间）
     */
//    @PreAuthorize("@ss.hasPermi('broadcast:room:add')")
    @Log(title = "房间（直播间）", businessType = BusinessType.INSERT)
    @PostMapping
    @ChackRoleAnnotation
    public AjaxResult add(@RequestBody @Validated BroadcastRoomDto broadcastRoomDto) {
        return success(broadcastRoomService.insertBroadcastRoomNow(broadcastRoomDto));
    }

    /**
     * 修改房间（直播间）
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:edit')")
    @Log(title = "房间（直播间）", businessType = BusinessType.UPDATE)
    @PutMapping
    @ChackRoleAnnotation
    public AjaxResult edit(@RequestBody BroadcastRoom broadcastRoom) {
        return toAjax(broadcastRoomService.updateBroadcastRoom(broadcastRoom));
    }
    /**
     * 审核
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:roomExamine')")
    @Log(title = "房间（直播间）", businessType = BusinessType.UPDATE)
    @PutMapping("/roomExamine")
    @ChackRoleAnnotation
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomInspect", value = "审核状态"),
            @ApiImplicitParam(name = "roomId", value = "房间Id"),
            @ApiImplicitParam(name = "roomType", value = "房间类型"),
    })
    public AjaxResult roomExamine(@RequestBody BroadcastRoom broadcastRoom) {
        return toAjax(broadcastRoomService.roomExamine(broadcastRoom));
    }


    @PreAuthorize("@ss.hasPermi('broadcast:room:changeStatus')")
    @Log(title = "房间（直播间）修改状态", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    @ChackRoleAnnotation
    public AjaxResult changeStatus(@RequestBody BroadcastRoom broadcastRoom) {
        return toAjax(broadcastRoomService.changeStatus(broadcastRoom));
    }

    /**
     * 删除房间（直播间）
     */
    @PreAuthorize("@ss.hasPermi('broadcast:room:remove')")
    @Log(title = "房间（直播间）", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roomIds}")
    @ChackRoleAnnotation(1)
    public AjaxResult remove(@PathVariable Long[] roomIds,Long guildId) {
        return toAjax(broadcastRoomService.deleteBroadcastRoomByRoomIds(roomIds,guildId));
    }

    /**
     * 热门房间（直播间）
     */
    @GetMapping("/findByActive")
    @ChackRoleAnnotation()
    public TableDataInfo findByActive(BroadcastRoomDto broadcastRoom) {
        broadcastRoom.setRoomActive(ONE_STRING);
        return getDataTable(broadcastRoomService.findByList(broadcastRoom));
    }

    /**
     * 在播房间列表
     */
    @GetMapping("/findByCondition")
    @ApiImplicitParam(name = "roomType", value = "房间类型（0：个播厅-1：直播厅）", required = true, dataTypeClass = String.class)
    @ChackRoleAnnotation()
    public TableDataInfo findByCondition(BroadcastRoomDto broadcastRoom) {
        return getDataTable(broadcastRoomService.findByList(broadcastRoom));
    }


}
