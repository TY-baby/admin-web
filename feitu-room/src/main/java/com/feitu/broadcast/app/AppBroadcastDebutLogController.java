package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.cache.CacheUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static com.feitu.broadcast.constant.CacheConstant.ROOM_LINK;
import static com.feitu.common.constant.NumberConstant.ONE;
import static com.feitu.common.constant.NumberConstant.ZERO;

/**
 * 开播时间记录表
 *@author LJ
 *@date 2023/11/1
 */
@RestController
@Api(tags = "开播时间记录")
@RequestMapping("/app/debutLog")
public class AppBroadcastDebutLogController extends BaseController {
    @Autowired
    private IBroadcastDebutLogService iBroadcastDebutLogService;
    @Autowired
    private CacheUtils cacheUtils;
    /**
     * 直播间回调
     */
    @ApiOperation(value = "直播结束")
    @Log(title = "直播结束", businessType = BusinessType.UPDATE)
    @PutMapping
//    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult edit(@RequestBody @Validated BroadcastDebutLog broadcastDebutLog) {
        cacheUtils.clears(ROOM_LINK);
        return toAjax(iBroadcastDebutLogService.updateEndTime(broadcastDebutLog));
    }

    /**
     * 根据roomId查看是否在开播
     */
    @ApiOperation(value = "获取房间在播状态")
    @GetMapping("/getLiveStatusByRoomId/{roomId}")
    public AjaxResult getLiveStatusByRoomId(@PathVariable Long roomId) {
        BroadcastDebutLog byRoomId = iBroadcastDebutLogService.findByRoomId(roomId);
        //0开播 1未播
       return success(  byRoomId ==null?ONE:ZERO );
    }


}
