package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.service.IBroadcastAuthorityService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.feitu.broadcast.service.IBroadcastRoomRoleService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 房间角色Controller
 *
 * @author LJ
 * @date 2023-10-18
 */
@RestController
@RequestMapping("/broadcast/role")
public class BroadcastRoomRoleController extends BaseController {
    @Autowired
    private IBroadcastRoomRoleService broadcastRoomRoleService;
    @Autowired
    private IBroadcastAuthorityService broadcastAuthorityService;

    /**
     * 查询房间角色列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:list')")
    @GetMapping("/list")
    public TableDataInfo list(BroadcastRoomRole broadcastRoomRole) {
        startPage();
        List<BroadcastRoomRole> list = broadcastRoomRoleService.selectBroadcastRoomRoleList(broadcastRoomRole);
        return getDataTable(list);
    }

    /**
     * 导出房间角色列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:export')")
    @Log(title = "房间角色", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BroadcastRoomRole broadcastRoomRole) {
        List<BroadcastRoomRole> list = broadcastRoomRoleService.selectBroadcastRoomRoleList(broadcastRoomRole);
        ExcelUtil<BroadcastRoomRole> util = new ExcelUtil<BroadcastRoomRole>(BroadcastRoomRole.class);
        util.exportExcel(response, list, "房间角色数据");
    }

    /**
     * 获取房间角色详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:query')")
    @GetMapping(value = {"/", "/{roomRoleId}"})
    public AjaxResult getInfo(@PathVariable(value = "roomRoleId", required = false) Long roomRoleId) {
        AjaxResult byRoleId = broadcastAuthorityService.findByRoleId(roomRoleId);
        if (roomRoleId != null) {
            BroadcastRoomRole broadcastRoomRole = broadcastRoomRoleService.selectBroadcastRoomRoleByRoomRoleId(roomRoleId);
            byRoleId.put(AjaxResult.DATA_TAG, broadcastRoomRole);
        }
        return byRoleId;
    }

    /**
     * 新增房间角色
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:add')")
    @Log(title = "房间角色", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastRoomRole broadcastRoomRole) {
        return toAjax(broadcastRoomRoleService.insertBroadcastRoomRole(broadcastRoomRole));
    }

    /**
     * 修改房间角色
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:edit')")
    @Log(title = "房间角色", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BroadcastRoomRole broadcastRoomRole) {
//        if (broadcastRoomRole.getRoomRoleId()== NumberConstant.ONE || broadcastRoomRole.getRoomRoleId()==NumberConstant.TWO)
//            throw new BaseException(MEMBER_MESS_4);
        return toAjax(broadcastRoomRoleService.updateBroadcastRoomRole(broadcastRoomRole));
    }

    /**
     * 删除房间角色
     */
    @PreAuthorize("@ss.hasPermi('broadcast:role:remove')")
    @Log(title = "房间角色", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roomRoleIds}")
    public AjaxResult remove(@PathVariable List<Long> roomRoleIds) {
//        roomRoleIds.stream().forEach(roomRoleId->{
//            if (roomRoleId== NumberConstant.ONE || roomRoleId==NumberConstant.TWO)
//                throw new BaseException(MEMBER_MESS_3);
//        });
        return toAjax(broadcastRoomRoleService.deleteBroadcastRoomRoleByRoomRoleIds(roomRoleIds));
    }
}
