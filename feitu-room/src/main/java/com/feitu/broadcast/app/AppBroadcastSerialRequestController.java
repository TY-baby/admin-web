package com.feitu.broadcast.app;

import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
 * 麦序申请
 *
 *@author LJ
 *@date 2023/11/3
 */
@RestController
@RequestMapping("/app/serialRequest")
@Api(tags="麦序申请")
public class AppBroadcastSerialRequestController extends BaseController {
    @Autowired
    public IBroadcastSerialRequestService iBroadcastSerialRequestService;

/**
 *申请麦序
 */
@ApiOperation(value="申请麦序(new)")
@PostMapping
//@CacheEvict(value = "SERIAL_REQUES",key = "'SERIAL_REQUES:'+#broadcastSerialRequest.roomId+':'+#broadcastSerialRequest.debutLogId")
public AjaxResult saveRequest(@Validated BroadcastSerialRequest broadcastSerialRequest) {
    return toAjax(iBroadcastSerialRequestService.saveRequest(broadcastSerialRequest));
}

/**
 *获取申请麦序列表
 */
@ApiOperation(value="获取申请麦序列表(new)")
@ApiImplicitParam(name = "roomId", value = "房间Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
@GetMapping("/{roomId}/{debutLogId}")
//@Cacheable(value = "SERIAL_REQUES",key = "'SERIAL_REQUES:'+#roomId+':'+#debutLogId")
public AjaxResult findByRoomId(@PathVariable("roomId") Long roomId,@PathVariable("debutLogId") Long debutLogId) {
    return success(iBroadcastSerialRequestService.findByRoomId(null,roomId));
}
/**
 * 用户取消申请
 */
@ApiOperation(value="用户取消申请（new）")
@ApiImplicitParam(name = "roomId", value = "房间Id", defaultValue = "952717", required = true, dataType = "Long", paramType = "path", dataTypeClass = Long.class)
@PostMapping("/removeByUserId")
@ApiImplicitParams({
        @ApiImplicitParam(name ="roomId",value = "房间id",required = true),
        @ApiImplicitParam(name ="debutLogId",value = "开播id",required = true)
})
//@CacheEvict(value = "SERIAL_REQUES",key = "'SERIAL_REQUES:'+#broadcastSerialRequest.roomId+':'+#broadcastSerialRequest.debutLogId")
public AjaxResult removeByUserId(@RequestBody BroadcastSerialRequest broadcastSerialRequest){
    broadcastSerialRequest.setUserId(SecurityUtils.getUserId());
     iBroadcastSerialRequestService.removeByUserId(broadcastSerialRequest);
    return toAjax(true);
}



}
