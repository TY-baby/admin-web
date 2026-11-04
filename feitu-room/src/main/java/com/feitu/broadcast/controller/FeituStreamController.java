package com.feitu.broadcast.controller;

import com.alibaba.fastjson2.JSONObject;
import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.callback.*;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.broadcast.service.IFeituStreamService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/feiTu")
public class FeituStreamController {

    @Autowired
    private IFeituStreamService feituStreamService;

    @Autowired
    private ZimWebClientUtils zimWebClientUtils;
    @Autowired
    private IBroadcastDebutLogService broadcastDebutLogService;

    @PostMapping("/streamCreate")
    public void streamCreate(@RequestBody CreateAndCloseStream createStream) {
        System.out.println("创建流");
        feituStreamService.streamCreate(createStream);
    }

    @PostMapping("/streamClose")
    public void streamClose(@RequestBody CreateAndCloseStream closeStream) {
        if (closeStream.getType().equals("4")) {
//            zimWebClientUtils.sendPeerMessage("846931", Arrays.asList(closeStream.getUser_id()),1,3,);
        }
        System.out.println("关闭流");
        feituStreamService.streamClose(closeStream);
    }

    @PostMapping("/roomLogin")
    public void roomLogin(@RequestBody LoginAndLoginOutRoom loginRoom) {
        System.out.println("登录房间");
        feituStreamService.roomLogin(loginRoom);
    }

    @PostMapping("/roomLoginOut")
    public void roomLoginOut(@RequestBody LoginAndLoginOutRoom loginOutRoom) {
        System.out.println("退出房间");
        feituStreamService.roomLoginOut(loginOutRoom);
    }

    @PostMapping("/roomCreate")
    public void roomCreate(@RequestBody CreateAndCloseRoom createRoom) {
        System.out.println("创建房间");
        feituStreamService.roomCreate(createRoom);
    }

    @PostMapping("/roomClose")
    public void roomClose(@RequestBody CreateAndCloseRoom closeRoom) {
        System.out.println("关闭房间");
        feituStreamService.roomClose(closeRoom);
        List<Long> rooms = broadcastDebutLogService.selectAllRoom();
        // 880906 236394 464452 675882 696354 652673 880391 426837 217747 253292
//        List<Integer> list = Arrays.asList(880906, 236394, 464452, 675882, 696354, 652673, 880391, 426837, 217747, 253292);
        if (rooms.contains(closeRoom.getRoom_id().intValue())) {
            System.out.println("===================假厅数据================");
        } else {
            if (closeRoom.getRoom_id().equals("")) {
                BroadcastDebutLog byRoomId = broadcastDebutLogService.findByRoomId(closeRoom.getRoom_id());
                if (Objects.nonNull(byRoomId) && Objects.isNull(byRoomId.getEndTime())) {
                    BroadcastDebutLog broadcastDebutLog = new BroadcastDebutLog();
                    broadcastDebutLog.setDebutActivePop(0);
                    broadcastDebutLog.setDebutBarrage(0);
                    broadcastDebutLog.setDebutLogId(byRoomId.getDebutLogId());
                    broadcastDebutLog.setRoomId(closeRoom.getRoom_id());
                    broadcastDebutLog.setRoomType(byRoomId.getRoomType());
                    broadcastDebutLogService.updateEndTime(broadcastDebutLog);
                }
            }
        }
    }

    /**
     * 登录登出
     */
    @PostMapping("/communicateLoginOrLoginOut")
    public void communicateLogin(@RequestBody LoginAndLoginOutCallback loginAndLoginOutCallback) {
        System.out.println("ZIM登录登出");
        System.out.println(loginAndLoginOutCallback);
        feituStreamService.communicateLogin(loginAndLoginOutCallback);
    }

    /**
     * 呼叫创建
     *
     * @param callCreate
     */
    @PostMapping("/callCreate")
    public void callCreate(@RequestBody CallCallback callCreate) {
        System.out.println(callCreate);
        System.out.println("呼叫创建");
        // 加入列表
        feituStreamService.insertCall(callCreate);
    }

    /**
     * 呼叫取消
     *
     * @param callCancel
     */
    @PostMapping("/callCancel")
    public void callCancel(@RequestBody CallCallback callCancel) {
        System.out.println(callCancel);
        feituStreamService.updateCall(callCancel);
        //CallCallback(id=null, event=call_accept, appid=2018407450, timestamp=1703048689, nonce=7314538426753850000, signature=1447cce16f78592d239f2ae451e25571e0be546f, call_id=14494012690443126421, user_ids=null, reason=null, create_time=null, payload=null, caller=null, user_id=259183, status=null)
        //呼叫接受
        //CallCallback(id=null, event=call_cancel, appid=2018407450, timestamp=1703048706, nonce=7314538499644899466, signature=da4249374b06d092d70a5fdb59d541f019ad96be, call_id=11152413570755829292, user_ids=[829238], reason=caller_cancel, create_time=null, payload=xxxx, caller=null, user_id=null, status=null)
        //呼叫取消
        System.out.println("呼叫取消");
    }

    /**
     * 呼叫接受
     *
     * @param callAccept
     */
    @PostMapping("/callAccept")
    public void callAccept(@RequestBody CallCallback callAccept) {
        System.out.println(callAccept);
        //CallCallback(id=null, event=call_accept, appid=2018407450, timestamp=1703050665, nonce=7314546910249622150, signature=002755716c1717e7507648e54e2ca02b704edeec, call_id=17065494265681373027, user_ids=null, reason=null, create_time=null, payload=null, caller=null, nickName=null, avatar=null, user_id=829238, status=null)
        //呼叫接受
        feituStreamService.updateCallAccept(callAccept);
        System.out.println("呼叫接受");
    }

    /**
     * 呼叫拒绝
     *
     * @param callReject
     */
    @PostMapping("/callReject")
    public void callReject(@RequestBody CallCallback callReject) {
        System.out.println(callReject);
        feituStreamService.updateCallReject(callReject);
        System.out.println("呼叫拒绝");
    }

    /**
     * 呼叫超时
     *
     * @param callTimeOut
     */
    @PostMapping("/callTimeOut")
    public void callTimeOut(@RequestBody CallCallback callTimeOut) {
        System.out.println(callTimeOut);
        feituStreamService.updateCallTimeOut(callTimeOut);
        System.out.println("呼叫超时");
    }

    /**
     * 通话接听列表
     *
     * @return
     */
    @GetMapping("/getCallList")
    public AjaxResult getCallList() {
        return AjaxResult.success(feituStreamService.getCallList(SecurityUtils.getUserId()));
    }

    @PostMapping("/hangUp")
    public AjaxResult hangUp(@RequestBody String callId) {
        JSONObject object = JSONObject.parseObject(callId);
        return feituStreamService.hangUp(object.getString("callId")) ? AjaxResult.success() : AjaxResult.error();
    }

    @GetMapping("/close")
    public void close() {
        feituStreamService.updateCallAll(SecurityUtils.getUserId());
    }
}
