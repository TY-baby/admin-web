package com.feitu.broadcast.controller;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import com.feitu.common.exception.base.BaseException;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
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
import com.feitu.broadcast.domain.BroadcastInvite;
import com.feitu.broadcast.service.IBroadcastInviteService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 主播邀约记录Controller
 * 
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/broadcast/invite")
public class BroadcastInviteController extends BaseController
{
    @Autowired
    private IBroadcastInviteService broadcastInviteService;

    /**
     * 查询主播邀约记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:list')")
    @GetMapping("/list")
    @ChackRoleAnnotation()
    public TableDataInfo list(BroadcastInvite broadcastInvite)
    {
        startPage();
        List<BroadcastInvite> list = broadcastInviteService.selectBroadcastInviteList(broadcastInvite);
        return getDataTable(list);
    }

    /**
     * 导出主播邀约记录列表
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:export')")
    @Log(title = "主播邀约记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ChackRoleAnnotation()
    public void export(HttpServletResponse response, BroadcastInvite broadcastInvite)
    {
        List<BroadcastInvite> list = broadcastInviteService.selectBroadcastInviteList(broadcastInvite);
        ExcelUtil<BroadcastInvite> util = new ExcelUtil<BroadcastInvite>(BroadcastInvite.class);
        util.exportExcel(response, list, "主播邀约记录数据");
    }

    /**
     * 获取主播邀约记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:query')")
    @GetMapping(value = "/{inviteId}")
    @ChackRoleAnnotation(1)
    public AjaxResult getInfo(@PathVariable("inviteId") Long inviteId,Long guildId)
    {
        return success(broadcastInviteService.selectBroadcastInviteByInviteId(inviteId,guildId));
    }

    /**
     * 新增主播邀约记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:add')")
    @Log(title = "主播邀约记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BroadcastInvite broadcastInvite)
    {
        Map<String, Object> map = broadcastInviteService.insertBroadcastInvite(broadcastInvite);
        int code = (int) map.get("code");
        if (code==500)throw new BaseException((String) map.get("mag"));
        return toAjax(code);
    }

    /**
     * 修改主播邀约记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:edit')")
    @Log(title = "主播邀约记录", businessType = BusinessType.UPDATE)
    @PutMapping
    @ChackRoleAnnotation()
    public AjaxResult edit(@RequestBody BroadcastInvite broadcastInvite)
    {
        return toAjax(broadcastInviteService.updateBroadcastInvite(broadcastInvite));
    }

    /**
     * 删除主播邀约记录
     */
    @PreAuthorize("@ss.hasPermi('broadcast:invite:remove')")
    @Log(title = "主播邀约记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{inviteIds}")
    @ChackRoleAnnotation(1)
    public AjaxResult remove(@PathVariable Long[] inviteIds,Long guildId)
    {
        return toAjax(broadcastInviteService.deleteBroadcastInviteByInviteIds(inviteIds,guildId));
    }

    /**
     * 主播申请审核
     */
    @Log(title = "主播申请审核", businessType = BusinessType.UPDATE)
    @PutMapping("/examineApply")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userId", value = "用户id", required = true),
            @ApiImplicitParam(name = "inviteId", value = "申请id", required = true),
            @ApiImplicitParam(name = "inviteStatus", value = "入会状态", required = true)
    })
    public AjaxResult examineApply(@RequestBody BroadcastInvite broadcastInvite)
    {
        return toAjax(broadcastInviteService.examineApply(broadcastInvite));
    }
}
