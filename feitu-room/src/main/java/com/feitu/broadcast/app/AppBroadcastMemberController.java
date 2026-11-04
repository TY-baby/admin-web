package com.feitu.broadcast.app;

import com.feitu.broadcast.annotation.ChackRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.annotation.Log;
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
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 公会成员Controller
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Validated
@RestController
@Api(tags = "公会成员")
@RequestMapping("/app/member")
public class AppBroadcastMemberController extends BaseController
{
    @Autowired
    private IBroadcastMemberService broadcastMemberService;

    /**
     * 查询公会成员列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "查看公会成员")
    public AjaxResult list(@NotNull(message = "请回传公会Id") Long guildId)
    {
        BroadcastMember broadcastMember = new BroadcastMember();
        broadcastMember.setGuildId(guildId);
        List<BroadcastMember> list = broadcastMemberService.selectBroadcastMemberList(broadcastMember);
        return success(list);
    }




}
