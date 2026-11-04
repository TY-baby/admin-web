package com.feitu.broadcast.app;


import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.domain.count.PeopleInRoom;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.enums.CRUDEnum;
import com.feitu.broadcast.enums.ErrorEnum;
import com.feitu.broadcast.producer.EsMQSend;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.enums.ZegoErrorEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.feitu.common.constant.ESconstant.BROADCAST_ROOM;
import static com.feitu.common.constant.NumberConstant.ONE;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 房间（直播间）Controller
 *
 * @author LJ
 * @date 2023-10-14
 */
@Validated
@RestController
@Api(tags = "房间")
@RequestMapping("/app/room")
public class AppBroadcastRoomController extends BaseController {
    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    @Autowired
    private IBroadcastSerialService broadcastSerialService;

    /**
     * 房间详细信息
     */
    @ApiOperation(value = "房间详细信息")
    @ApiImplicitParam(name = "roomId", value = "房间Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
    @GetMapping(value = "/findRoomInfo/{roomId}")
//    @Cacheable(value = "ROOM_INFO", key = "'ROOM_INFO'+#roomId")
    public AjaxResult findRoomInfo(@PathVariable("roomId") Long roomId) {
        //查看用户是否在麦序上
//        BroadcastSerial bs = broadcastSerialService.checkSerialIdByUserId(SecurityUtils.getUserId());
//        if (bs!=null && bs.getRoomId().longValue()!= roomId.longValue())
//            throw new BaseException(String.format(SERIAL_MESS_2,bs.getRoomId()));
        return success(broadcastRoomService.findRoomInfo(roomId, null));
    }

    /**
     * 查看当前用户是否有房间
     */
    @ApiOperation(value = "查看当前用户是否有房间")
    @GetMapping(value = "/checkRoom")
    public AjaxResult checkRoom() {
        BroadcastRoomVo broadcastRoomVo = broadcastRoomService.checkRoomNow();
        if (broadcastRoomVo != null) return success(broadcastRoomVo);

        return success(new HashMap<>());
    }

    /**
     * 根据房间类型获取房间详情
     */
    @ApiOperation(value = "根据房间类型获取房间详情")
    @ApiImplicitParam(name = "roomType", value = "房间Id", defaultValue = "952717", required = true, dataType = "String", paramType = "path", dataTypeClass = String.class)
    @GetMapping(value = "/findByRoomType/{roomType}")
    @Cacheable(value = "ROOM_LABEL", key = "'ROOM_LABEL'+#roomType")
    public AjaxResult findByRoomType(@PathVariable("roomType") String roomType) {
        return success(broadcastRoomService.findByRoomType(roomType));
    }

    /**
     * 新增房间（直播间）
     */
    @Log(title = "房间（直播间）", businessType = BusinessType.INSERT)
    @PostMapping
    @ApiOperation(value = "新增房间")
    @RepeatSubmit
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult add(@RequestBody @Validated BroadcastRoomDto broadcastRoomDto, HttpServletResponse response) {
        Map<String,Object> map = broadcastRoomService.insertBroadcastRoomNow(broadcastRoomDto);
       int code = (Integer) map.get("code");
        if ( code!= ErrorEnum.MESS_200.getCode())
            return AjaxResult.error(ErrorEnum.MESS_201.getCode(), String.format(ErrorEnum.getName(code),map.get("roomId")));
        return AjaxResult.success(map.get("roomId"));
    }


    /**
     * 房间列表
     */
    @ApiOperation(value = "房间列表")
    @GetMapping("/findByCondition")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomType", value = "房间类型（0：个播厅-1：直播厅）", required = true),
            @ApiImplicitParam(name = "labelId", value = "房间标签", required = false),
            @ApiImplicitParam(name = "roomActive", value = "热门（0：不是-1：是）", required = true)
    })
    @Cacheable(value = "ROOM_LIST", key = "'ROOM_LIST:'+ #broadcastRoom.roomType+ ':' +#broadcastRoom.roomActive+ ':' + (null == #broadcastRoom.labelId ? '' : #broadcastRoom.labelId)",
            unless = "#result['code'] != 200")
    public AjaxResult findByCondition(BroadcastRoomDto broadcastRoom) {
        List<BroadcastRoomVo> byList = broadcastRoomService.findByList(broadcastRoom);
        return success(byList);
    }

    /**
     * 房间公告修改
     */
    @ApiOperation(value = "房间公告修改")
    @GetMapping("/updateRoomNotice")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roomId", value = "房间Id", required = true),
            @ApiImplicitParam(name = "roomNotice", value = "房间公告", required = true)
    })
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult updateRoomNotice(BroadcastRoomDto broadcastRoomDto) {
        int i = broadcastRoomService.updateRoomNotice(broadcastRoomDto);
        //发送异步消息向es中插入数据
        new EsMQSend().sendMsg(BROADCAST_ROOM, broadcastRoomDto.getRoomId(), CRUDEnum.UPDATE);
        return toAjax(i);
    }

    /**
     * 当前人数
     */
    @ApiOperation(value = "累计人数")
    @PostMapping("/flow")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "debutLogId", value = "开播id", required = true),
            @ApiImplicitParam(name = "number", value = "人数", required = true),
            @ApiImplicitParam(name = "sex", value = "房主性别（0男 1女）", required = true)
    })
    public AjaxResult flow(@RequestBody PeopleInRoom peopleInRoom) {
        return toAjax(broadcastRoomService.flow(peopleInRoom));
    }

    /**
     * 访客退房清理申请表、麦序表
     */
    @ApiOperation(value = "退房(new)")
    @PostMapping("/checkOut")
    @CacheEvict(value = {"ROOM_LIST","ROOM_INFO","ROOM_LABEL"}, allEntries = true )
    public AjaxResult checkOut(@RequestBody BroadcastSerialRequest broadcastSerialRequest) {
        String code = broadcastRoomService.checkOut(broadcastSerialRequest);
        if (ZERO_STRING.equals(code)) return toAjax(ONE);
           return AjaxResult.error(code,ZegoErrorEnum.getNameByCode(code));
    }

    /**
     * 根据用户id查看用户是否在直播（开房或麦上的主播）
     */
    @ApiOperation(value = "获取直播状态")
    @GetMapping("/getLiveStatus")
    public AjaxResult getLiveStatus(@NotEmpty(message = "请回传用户id") Long[] userIds) {
        return success(broadcastRoomService.getLiveStatus(userIds));
    }

    /**
     * 获取房间用户列表
     */
    @ApiOperation(value = "获取房间用户列表")
    @GetMapping("/getUsersByRoomId")
    @RepeatSubmit(interval = 1500)
    @ApiImplicitParam(name = "roomId", value = "房间Id", required = true)
    public AjaxResult getUsersByRoomId(@NotNull(message = "请回传房间Id") Long roomId) {
        return success(broadcastRoomService.getUsersByRoomId(roomId));
    }
    /**
     * 根据标签随机返回一个房间
     */

    @GetMapping("/randomRoomByLabel/{labelId}")
    @ApiOperation(value = "根据标签随机返回一个房间")
    @ApiImplicitParam(name = "labelId", value = "标签id", required = true, dataTypeClass = String.class)
    @RepeatSubmit
    public AjaxResult randomRoomByLabel(@PathVariable @NotNull(message = "请回传标签id")Long labelId) {
        return success(broadcastRoomService.randomRoomByLabel(labelId));
    }
    /**
     * 根据房主性别随机返回一个房间
     */
    @GetMapping("/randomRoomBySex/{sex}")
    @ApiOperation(value = "根据房主性别随机返回一个房间")
    @ApiImplicitParam(name = "sex", value = "性别（0男 1女 2全部）", required = true, dataTypeClass = String.class)
    @RepeatSubmit(interval = 1000)
    public AjaxResult randomRoomBySex(@PathVariable @NotNull(message = "请回传房主性别") int sex) {
        return success(broadcastRoomService.randomRoomBySex(sex));
    }
    /**
     * 从即枸获取在线人数
     */
    @PostMapping("/getRealNumberZego")
    @ApiOperation(value = "从即枸获取在线人数")
    @ApiImplicitParam(name = "sex", value = "性别（0男 1女 2全部）", required = true, dataTypeClass = String.class)
    @RepeatSubmit(interval = 100)
    @ApiImplicitParams({
            @ApiImplicitParam(name = "debutLogId", value = "开播id", required = true),
            @ApiImplicitParam(name = "roomId", value = "房间id", required = true)
    })
    public AjaxResult getRealNumberZego(@RequestBody BroadcastRoomVo roomInfo){
        return success(broadcastRoomService.getRealNumberZego(roomInfo));
    }

    /**
     * 获取房间人数在线人数
     */
    @ApiOperation(value = "获取房间人数在线人数")
    @GetMapping("/getRealNumber")
    public AjaxResult getRealNumber() {
        return success(broadcastRoomService.getRealNumber());
    }

    @GetMapping("/adfs")
    public AjaxResult adfs(){
        return success(broadcastRoomService.titleUser());
    }

}
