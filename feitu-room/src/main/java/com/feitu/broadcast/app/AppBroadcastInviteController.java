package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastInvite;
import com.feitu.broadcast.domain.vo.GuildHistoryVo;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastInviteService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.NumberConstant.THREE_STRING;

/**
 * 主播邀约记录Controller
 *
 * @author feitu
 * @date 2023-11-11
 */
@RestController
@RequestMapping("/app/invite")
@Api(tags = "主播邀约")
public class AppBroadcastInviteController extends BaseController {
    @Autowired
    private IBroadcastInviteService broadcastInviteService;
    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    /**
     * @param guildId 工会id
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/5 17:34
     * @Author Predator
     * @Description 工会查看申请加入工会信息
     **/
    @GetMapping("/getInviteList")
    public AjaxResult getInviteList(Long guildId){
        return success(broadcastInviteService.selectBroadcastInviteList(new BroadcastInvite(guildId, THREE_STRING)));
    }

    //废弃
    @ApiOperation(value = "主播确认邀请")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "inviteId", value = "邀请Id", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "inviteStatus", value = "确认状态", required = true, dataType = "String", paramType = "path", dataTypeClass = String.class),
    })
    @GetMapping("/ack")
    public AjaxResult ackInviteStatus(BroadcastInvite broadcastInvite) {
        return success(broadcastInviteService.ackInviteStatus(broadcastInvite));
    }

    /**
     * 查看邀约主播的公会列表
     */
    @ApiOperation(value = "查看邀约主播的公会列表")
    @ApiImplicitParam(name = "userId", value = "用户ID", required = true, dataType = "int", paramType = "path", dataTypeClass = Integer.class)
    @GetMapping("/findByUserId/{userId}")
    public AjaxResult findByUserId(@PathVariable Long userId) {
        BroadcastInvite broadcastInvite = new BroadcastInvite();
        broadcastInvite.setUserId(userId);
        broadcastInvite.setInviteStatus(ZERO_STRING);
        return success(broadcastInviteService.findByUserId(broadcastInvite));
    }

    /**
     * 同意（拒绝）加入
     */
    @ApiOperation(value = "（同意：1-拒绝：2）加入公会")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "inviteId", value = "邀约id", required = true, dataType = "int", paramType = "path", dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "inviteStatus", value = "入会状态", required = true, dataType = "int", paramType = "path", dataTypeClass = Integer.class)
    })
    @PostMapping("/decision")
    public AjaxResult decision(@RequestBody BroadcastInvite broadcastInvite) {
        return toAjax(broadcastInviteService.decision(broadcastInvite));
    }

    /**
     * 申请公会
     */
    @GetMapping("/applyGuild/{guildId}")
    @ApiOperation(value = "申请公会")
    @ApiImplicitParam(name = "guildId", value = "公会id", required = true)
    public AjaxResult applyGuild(@PathVariable("guildId") Long guildId) {
        Map<String, Object> map = broadcastInviteService.applyGuild(guildId);
        int code = Integer.valueOf(map.get("code").toString());
        if (code == 500) throw new BaseException((String) map.get("mag"));
        return toAjax(code);
    }

    /**
     * 获取申请记录
     */
    @PostMapping("/findJoinLog")
    @ApiOperation(value = "获取申请记录")
    public AjaxResult findJoinLog() {
        //判断是否为公会会长
        BroadcastGuild byUserId = broadcastGuildService.checkbyUserId(SecurityUtils.getUserId());
        if (byUserId != null && byUserId.getGuildType().equals(ONE_STRING)) {
            //公会会长返回处理数据列表
            BroadcastInvite broadcastInvite = new BroadcastInvite();
            Long guildId = byUserId.getGuildId();
            broadcastInvite.setGuildId(guildId);
            List<BroadcastInvite> arr = broadcastInviteService.selectBroadcastInviteList(broadcastInvite);
            List<GuildHistoryVo> list = broadcastGuildService.selectExitList(guildId);

            List<BroadcastInvite> collect = Stream.concat(list.stream().map(g -> {
                        BroadcastInvite b = new BroadcastInvite();
                        b.setAvatar(g.getAvatar());
                        b.setUserId(g.getUserId());
                        b.setUserName(g.getNickName());
                        b.setInviteNotes(g.getUserReason());
                        b.setInviteStatus(g.getStatus().equals("1")?"4":"5");
                        b.setUpdateTime(g.getTime());
                        return b;
                    }), arr.stream())
                    .sorted(Comparator.comparing(BroadcastInvite::getUpdateTime).reversed())
                    .collect(Collectors.toList());

            return success(collect);

        }
        //不为会长返回申请记录
        BroadcastInvite broadcastInvite = new BroadcastInvite();
        broadcastInvite.setUserId(SecurityUtils.getUserId());
        return success(broadcastInviteService.selectBroadcastInviteList(broadcastInvite));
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
    @ApiOperation(value = "主播申请审核")
    public AjaxResult examineApply(@RequestBody BroadcastInvite broadcastInvite) {
        return toAjax(broadcastInviteService.examineApply(broadcastInvite));
    }

    /**
     * 新增主播邀约
     */
    @Log(title = "主播邀约", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "主播邀约")
    public AjaxResult add(@Validated @RequestBody BroadcastInvite broadcastInvite) {
        Map<String, Object> map = broadcastInviteService.insertBroadcastInvite(broadcastInvite);
        int code = Integer.valueOf(map.get("code").toString());
        if (code == 500) throw new BaseException((String) map.get("mag"));
        return toAjax(code);
    }
}
