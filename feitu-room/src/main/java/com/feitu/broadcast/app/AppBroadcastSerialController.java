package com.feitu.broadcast.app;

import com.feitu.broadcast.annotation.CheckRoomRoleAnnotation;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.common.annotation.Param;
import com.feitu.common.annotation.ParamCheck;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.redis.RedisUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.feitu.common.constant.NumberConstant.NEGATIVE_ONE;
import static com.feitu.common.constant.RedisKeyConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.ROOM_PEOPLE_INFO;

/**
 * 麦序
 *
 * @author LJ
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/app/serial")
@Api(tags = "麦序")
public class AppBroadcastSerialController extends BaseController {
    @Autowired
    private IBroadcastSerialService iBroadcastSerialService;
    @Autowired
    private RedisUtils redisUtils;


    @ApiOperation(value = "麦序列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间Id", required = true),
            @ApiImplicitParam(name = "debutLogId", value = "开播id", required = true)
    })
    @GetMapping("/list/{roomId}/{debutLogId}")
//    @Cacheable(value = "SERIAL_LIST",key = "'SERIAL_LIST'+#roomId")
    public AjaxResult list(@PathVariable Long roomId, @PathVariable Long debutLogId) {
        List<BroadcastSerial> list = iBroadcastSerialService.findByRoomId(roomId, debutLogId);
        return success(list);
    }

    @ApiOperation(value = "上麦(new)")
    @GetMapping("/saveInfo")
    @CacheEvict(value = {"ROOM_LIST", "ROOM_INFO", "ROOM_LABEL"}, allEntries = true)
//    @CacheEvict(value ="SERIAL_LIST",key="'SERIAL_LIST'+#broadcastSerial.roomId")
    @RepeatSubmit(interval = 100)
    public AjaxResult saveInfo(@Validated BroadcastSerial broadcastSerial) {
        return success(iBroadcastSerialService.updateStatus(broadcastSerial));
    }

//    public String saveInfo(@Validated BroadcastSerial broadcastSerial) {
//        return success(iBroadcastSerialService.updateStatus(broadcastSerial));
//    }

    @ApiOperation(value = "下麦，锁麦(new)")
    @GetMapping("/downMike")
    @CacheEvict(value = {"ROOM_LIST", "ROOM_INFO", "ROOM_LABEL"}, allEntries = true)
//    @CacheEvict(value ="SERIAL_LIST",key="'SERIAL_LIST'+#broadcastSerial.roomId")
    public AjaxResult downMike(@Validated BroadcastSerial broadcastSerial) {
        return success(iBroadcastSerialService.downMike(broadcastSerial));
    }

    /**
     * 踢人
     */
    @ApiOperation(value = "踢人")
    @PostMapping("/kickoutUser")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间Id", required = true),
            @ApiImplicitParam(name = "userId", value = "用户id", required = true),
            @ApiImplicitParam(name = "debutLogId", value = "开播id", required = true)
    })
    @CheckRoomRoleAnnotation()
    public AjaxResult kickoutUser(@RequestBody BroadcastSerial broadcastSerial) {
        String s = iBroadcastSerialService.kickoutUser(broadcastSerial);
        //在线人数减一
        redisUtils.hiset(String.format(ROOM_COUNT, broadcastSerial.getDebutLogId()), String.format(REAL_NUMBER, broadcastSerial.getSex()), NEGATIVE_ONE);
        redisUtils.hdel(String.format(ROOM_NUMBER,broadcastSerial.getDebutLogId()),String.format(ROOM_PEOPLE_INFO,broadcastSerial.getUserId()));
        return success(s);
    }

    //根据麦序id 修改麦克风状态
    @ApiOperation(value = "修改麦克风状态")
    @PostMapping("/updateMikeStatus")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mikeStatus", value = "麦克风状态", required = true),
            @ApiImplicitParam(name = "serialId", value = "麦序id", required = true)
    })
    public AjaxResult updateMikeStutas(@RequestBody BroadcastSerial broadcastSerial) {
        return toAjax(iBroadcastSerialService.updateMikeStatus(broadcastSerial));
    }



}
