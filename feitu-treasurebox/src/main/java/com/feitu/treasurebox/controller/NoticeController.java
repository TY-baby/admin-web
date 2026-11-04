package com.feitu.treasurebox.controller;

import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.treasurebox.service.IMagicrecordService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 系统消息全员推送
 */
@RestController
@RequestMapping("/treasurebox/notice")
public class NoticeController extends BaseController {

    @Autowired
    private IMagicrecordService iMagicrecordService;

    /**
     * 消息列表展示系统消息
     * 暂时弃用
     * @return
     */
    @GetMapping("/getSysNotifications")
    @ApiOperation(value = "获取系统通知")
    public AjaxResult selectOneNow() {
        return success(iMagicrecordService.selectOneNow());
    }

    /**
     * 点击查看系统消息详情
     * @return
     */
    @GetMapping("/clickGetDetails")
    @ApiOperation(value = "点击获取系统通知")
    public TableDataInfo clickGetDetails() {
        return getDataTable(iMagicrecordService.clickGetDetails());
    }
}

//
//    private List<List<Long>> splitIdList(List<Long> ids, int sizeOfEachBatch) {
//        List<List<Long>> batches = new ArrayList<>();
//        for (int start = 0; start < ids.size(); start += sizeOfEachBatch) {
//            int end = Math.min(start + sizeOfEachBatch, ids.size());
//            batches.add(new ArrayList<>(ids.subList(start, end)));
//        }
//        return batches;
//    }
//
//    @PostMapping
//    public AjaxResult sendNotice(@RequestBody SysNotice sysNotice) {
//        List<Long> ids = feituSysUserAppMapper.listId();
//        List<List<Long>> batches = splitIdList(ids, 100);
//        LoginUser loginUser = SecurityUtils.getLoginUser();
//        Long userId = loginUser.getUserId();
//        List<UserInfo> user = new ArrayList<>();
//        UserInfo userInfo = new UserInfo();
//        userInfo.setUserId(String.valueOf(userId));
//        user.add(userInfo);
//        Map<String, Object> mapUser = new HashMap<>();
//        mapUser.put("UserInfo", user);
////        String s = rest.requestPost(ZIM, ActionEnum.USERREGISTER, mapUser);
////        System.out.println(s + "=================================================");
//        SendPeerMessageVO sendPeerMessageVO = iSystemMessage.getSendPeerMessageVO(sysNotice);
//        for (List<Long> batch : batches) {
//            Long[] idsArray = batch.toArray(new Long[0]);
//            String[] stringIdsArray = new String[idsArray.length];
//            for (int i = 0; i < idsArray.length; i++) {
//                stringIdsArray[i] = String.valueOf(idsArray[i]);
//            }
//            HashMap<String, Object> map = new HashMap<>();
////            Long myId = 613911l;
//            stringIdsArray[0] = String.valueOf(613911);
//            map.put("FromUserId", sendPeerMessageVO.getFromUserId());
//            map.put("ToUserId", stringIdsArray);
//            map.put("MessageType", 1);
//            map.put("Priority", 3);
//            map.put("MessageBody", sendPeerMessageVO.getMessageBody());
//            map.put("SubMsgType",sendPeerMessageVO.getSubMsgType());
//            map.put("SearchedContent",sendPeerMessageVO.getSearchedContent());
//            map.put("SenderUnaware",sendPeerMessageVO.getSenderUnaware());
//            String result = rest.requestPost(ZIM, ActionEnum.SENDPEERMESSAGE, map);
//            System.out.println(result + "=================================================");
//        }
//        return success();
//    }

//    @PostMapping
//    public AjaxResult sendNotic2e(@RequestBody SysNotice sysNotice) {
//        UserInfo userInfo = new UserInfo();
//        List<UserInfo> user = new ArrayList<>();
//        LoginUser loginUser = SecurityUtils.getLoginUser();
//        Long userId = loginUser.getUserId();
//        userInfo.setUserId(String.valueOf(userId));
//        user.add(userInfo);
//        Map<String, Object> mapUser = new HashMap<>();
//        mapUser.put("UserInfo", user);
//        // 当期登录用户(管理员)注册SDK
//        String res = rest.requestPost(ZIM, ActionEnum.USERREGISTER, mapUser);
//        System.out.println(res);
//        JSONObject jsonObject = JSON.parseObject(res);
//        Object javaObject = jsonObject.toJavaObject(Object.class);
//        System.out.println(javaObject);
//        RequestParamVO requestParamVO = iSystemMessage.getRequestParamVO(sysNotice);
//        HashMap<String, Object> map = new HashMap<>();
//        map.put("FromUserId", requestParamVO.getFromUserId());
//        map.put("MessageType", requestParamVO.getMessageType());
//        map.put("MessageBody", requestParamVO.getMessageBody());
//        map.put("SubMsgType", requestParamVO.getSubMsgType());
//        map.put("PushType", requestParamVO.getPushType());
//        // 全员消息推送
//        String result = rest.requestPost(ZIM, ActionEnum.SENDMESSAGETOALLUSERS, map);
//        System.out.println(result + "========================================================");
//        return success(result);
//    }

