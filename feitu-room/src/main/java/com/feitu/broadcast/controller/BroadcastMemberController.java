package com.feitu.broadcast.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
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
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 公会成员Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@RestController
@RequestMapping("/broadcast/member")
public class BroadcastMemberController extends BaseController
{
    @Autowired
    private IBroadcastMemberService broadcastMemberService;

    /**
     * 查询公会成员列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation()
    public TableDataInfo list(BroadcastMember broadcastMember)
    {
        startPage();
        List<BroadcastMember> list = broadcastMemberService.selectBroadcastMemberList(broadcastMember);
        return getDataTable(list);
    }

    /**
     * 导出公会成员列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:export')")
    @Log(title = "公会成员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation()
    public void export(BroadcastMember broadcastMember,HttpServletResponse response)
    {
        List<BroadcastMember> list = broadcastMemberService.selectBroadcastMemberList(broadcastMember);
        ExcelUtil<BroadcastMember> util = new ExcelUtil<BroadcastMember>(BroadcastMember.class);
        util.exportExcel(response, list, "公会成员数据");
    }

    /**
     * 获取公会成员详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:query')")
    @GetMapping(value = "/{memberId}")
    @ChackRoleAnnotation(1)
    public AjaxResult getInfo(@PathVariable("memberId") Long memberId,Long guildId)
    {
        return success(broadcastMemberService.selectBroadcastMemberByMemberId(memberId,guildId));
    }
    /**
     * 获取房间所有成员信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:getRoomInfo')")
    @GetMapping(value = "/getRoomInfo")
    @ChackRoleAnnotation()
    public TableDataInfo getRoomInfo(BroadcastMember broadcastMember)
    {
        List<BroadcastMember>  roomInfo= broadcastMemberService.getRoomInfo(broadcastMember);
        return getDataTable(roomInfo);
    }

    /**
     * 新增公会成员
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:add')")
    @Log(title = "公会成员", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastMember broadcastMember)
    {
        return toAjax(broadcastMemberService.insertBroadcastMember(broadcastMember));
    }

    /**
     * 修改公会成员
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:edit')")
    @Log(title = "公会成员", businessType = BusinessType.UPDATE)
    @PutMapping
    @ChackRoleAnnotation()
    public AjaxResult edit(@RequestBody BroadcastMember broadcastMember)
    {

        return toAjax(broadcastMemberService.updateBroadcastMember(broadcastMember));
    }

    /**
     * 删除公会成员
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:remove')")
    @Log(title = "公会成员", businessType = BusinessType.DELETE)
	@DeleteMapping("/{memberIds}")
    @ChackRoleAnnotation(1)
    public AjaxResult remove(@PathVariable List<Long> memberIds,Long guildId)
    {
        return toAjax(broadcastMemberService.deleteBroadcastMemberByMemberIds(memberIds,guildId));
    }
    /**
     * 取消房间绑定
     */
    @PreAuthorize("@ss.hasPermi('broadcast:member:remove')")
    @Log(title = "取消房间绑定", businessType = BusinessType.UPDATE)
    @PutMapping("/cancel")
    @ChackRoleAnnotation(1)
    public AjaxResult cancel(@RequestBody Long memberId,Long guildId)
    {
        return toAjax(broadcastMemberService.cancel(memberId,guildId));
    }

}
