package com.feitu.broadcast.app;

import com.feitu.broadcast.annotation.CheckRoomRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastBlacklist;
import com.feitu.broadcast.domain.vo.BroadcastBlacklistVo;
import com.feitu.broadcast.service.IBroadcastBlacklistService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.utils.redis.RedisUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

import static com.feitu.common.constant.NumberConstant.NEGATIVE_ONE;
import static com.feitu.common.constant.RedisKeyConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.ROOM_PEOPLE_INFO;

/**
 * 房间黑名单Controller
 *
 * @author LJ
 * @date 2023-12-26
 */
@RestController
@RequestMapping("/app/blacklist")
@Api(tags = "房间黑名单")
public class AppBroadcastBlacklistController extends BaseController {
    @Autowired
    private IBroadcastBlacklistService broadcastBlacklistService;
    @Autowired
    private RedisUtils redisUtils;

    /**
     * 查询房间黑名单列表
     */
    @ApiOperation(value = "查询房间黑名单列表")
    @GetMapping("/list")
    @CheckRoomRoleAnnotation()
    public AjaxResult blacklistList(BroadcastBlacklist broadcastBlacklist) {
        List<BroadcastBlacklistVo> list = broadcastBlacklistService.blacklistList(broadcastBlacklist);
        return success(list);
    }


    /**
     * 新增房间黑名单
     */
    @ApiOperation(value = "新增房间黑名单")
    @CheckRoomRoleAnnotation()
    @PostMapping
    public AjaxResult add(@RequestBody BroadcastBlacklist broadcastBlacklist) {
        //在线人数减一
        redisUtils.hiset(String.format(ROOM_COUNT, broadcastBlacklist.getDebutLogId()), String.format(REAL_NUMBER, broadcastBlacklist.getSex()), NEGATIVE_ONE);
        redisUtils.hdel(String.format(ROOM_NUMBER,broadcastBlacklist.getDebutLogId()),String.format(ROOM_PEOPLE_INFO,broadcastBlacklist.getUserId()));
        return toAjax(broadcastBlacklistService.insertBroadcastBlacklist(broadcastBlacklist));
    }


    /**
     * 删除房间黑名单
     */
    @ApiOperation(value = "删除房间黑名单")
    @CheckRoomRoleAnnotation("1")
    @DeleteMapping("/{blacklistIds}/{roomId}")
    public AjaxResult remove(@PathVariable Long[] blacklistIds, @PathVariable Long roomId) {
        return toAjax(broadcastBlacklistService.deleteBroadcastBlacklistByBlacklistIds(blacklistIds));
    }

    /**
     * 查看用户是否被当前房间拉黑
     */
    @ApiOperation(value = "查看用户是否被当前房间拉黑")
    @GetMapping("/checkUserInRoom")
    public AjaxResult checkUserInRoom(@RequestParam("roomId") Long roomId, @RequestParam("userId") Long userId) {
        return success(broadcastBlacklistService.checkUserInRoom(roomId, userId));
    }
}
