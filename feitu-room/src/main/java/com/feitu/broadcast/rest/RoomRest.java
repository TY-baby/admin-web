package com.feitu.broadcast.rest;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.feitu.broadcast.service.impl.FeituStreamServiceImpl;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StreamIdUtil;
import com.feitu.common.utils.zego.Rest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.feitu.common.constant.NumberConstant.STRING_138;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;
import static com.feitu.common.enums.ActionEnum.*;
import static com.feitu.common.enums.ZegoErrorEnum.RTC_104;
import static com.feitu.common.enums.ZegoProductEnum.RTC;
import static com.feitu.common.enums.ZegoProductEnum.ZIM;

/**
 * @author LJ
 * @date 2023/12/13
 */
@Component
@Slf4j
public class RoomRest {
    @Autowired
    private Rest rest;
    @Autowired
    private FeituStreamServiceImpl feituStreamService;
    //踢人

    /**
     * @param RoomId
     * @param userIds 最大支持5个人
     * @return
     */
    public String Kick(Long RoomId, Long... userIds) {
        log.info("踢人roomid：{}-userid：{}-czr", RoomId, Arrays.stream(userIds)
                .map(userId -> userId.toString())
                .collect(Collectors.joining(", ", "[", "]")));
        StringBuffer url = new StringBuffer();
        url.append("&RoomId=");
        url.append(RoomId);
        for (Long userId : userIds) {
            url.append("&UserId[]=");
            url.append(userId);
        }
        JSONObject json = rest.requestGet(RTC, KICKOUTUSER, url.toString());
        String code = json.get("Code").toString();
        if (!ZERO_STRING.equals(code)) return code;
        return kickoutRoomUser(RoomId, userIds);
    }

    /**
     * 获取房间用户列表
     *
     * @param roomId
     * @return
     */
    public List<JSONObject> roomStreamList(Long roomId) {
        log.info("获取房间用户列表roomid：{}-czr:{}", roomId, SecurityUtils.getUserId().toString());
        JSONObject json = rest.requestGet(RTC, DESCRIBEUSERLIST, "&RoomId=" + roomId);
        String userList = json.getString("Data");
        JSONObject jsonObject = JSON.parseObject(userList);
        List<JSONObject> list = (List<JSONObject>) jsonObject.get("UserList");
        return list;
    }

    /**
     * 创建房间流
     *
     * @param roomId
     * @param userId
     * @return
     */
    public String roomAddStream(Long roomId, Long userId) {
        log.info("上麦创建房间用户流roomid：{}-userid：{}-czr:{}", roomId, userId, SecurityUtils.getUserId().toString());
        JSONObject json = rest.requestGet(RTC, ADDSTREAM, "&RoomId=" + roomId + "&UserId=" + userId + "&StreamId=" + StreamIdUtil.getStreamId(roomId, userId));
        return json.get("Code").toString();
    }

    /**
     * 删除房间流
     *
     * @param roomId
     * @param userId
     * @return
     */

    public String deleteStreamT(Long roomId, Long userId){
        log.info("删除房间流roomid：{}-userid：{}-czr:{}", roomId, userId, SecurityUtils.getUserId().toString());
        JSONObject json = rest.requestGet(RTC, DELETESTREAM, "&RoomId=" + roomId + "&UserId=" + userId + "&StreamId=" + StreamIdUtil.getStreamId(roomId, userId));
        String code = json.get("Code").toString();
        if (!ZERO_STRING.equals(code) && !STRING_138.equals(code)) throw new TransactionalExcepion(json.toString());
        if (STRING_138.equals(code)) {
            code = this.Kick(roomId, userId);
        }
        return code;
    }

    public String deleteStream(Long roomId, Long userId) {
        log.info("删除房间流roomid：{}-userid：{}-czr:{}", roomId, userId, SecurityUtils.getUserId().toString());
        JSONObject json = rest.requestGet(RTC, DELETESTREAM, "&RoomId=" + roomId + "&UserId=" + userId + "&StreamId=" + StreamIdUtil.getStreamId(roomId, userId));
        String code = json.get("Code").toString();
        //判断是否没有房间流，没有就使用踢人功能
        if (RTC_104.getCode().equals(code)) {
            this.Kick(roomId, userId);
        }
        if (!ZERO_STRING.equals(code) && !STRING_138.equals(code)) throw new TransactionalExcepion(json.toString());
        if (STRING_138.equals(code)) {
            code = this.Kick(roomId, userId);
        }
        return code;
    }

    /**
     * 获取简易流列表
     *
     * @param roomId
     * @return
     */
    public String describeSimpleStreamList(Long roomId) {
        log.info("获取简易流列表roomid：{}-czr:{}", roomId, SecurityUtils.getUserId().toString());
        JSONObject json = rest.requestGet(RTC, DESCRIBESIMPLESTREAMLIST, "&RoomId=" + roomId);
        String code = json.get("Code").toString();
        if (!ZERO_STRING.equals(code) && !STRING_138.equals(code)) throw new TransactionalExcepion(json.toString());
        String userList = json.getString("Data");
        JSONObject jsonObject = JSON.parseObject(userList);
        String str = jsonObject.get("StreamList").toString();
        return str;
    }

    /**
     * 关闭房间
     *
     * @param roomId
     * @return
     */
    public String closeRoom(Long roomId,Long createBy) {
        log.info("关闭房间流roomid：{}--czr:{}", roomId,createBy.toString());
        JSONObject json = rest.requestGet(RTC, CLOSEROOM, "&RoomId=" + roomId + "&CustomReason=clear&RoomCloseCallback=true");
        String code = json.get("Code").toString();
        //判断是否没有房间流，没有就使用踢人功能
        if (RTC_104.getCode().equals(code)) {
            List<Long> userIds = feituStreamService.roomUserStream(roomId);
            int groupSize = 5; // 每组包含的元素个数
            List<Long[]> result = new ArrayList<>();
            for (int i = 0; i < userIds.size(); i++) {
                int endIndex = Math.min(i + groupSize, userIds.size());
                Long[] group = userIds.subList(i, endIndex).toArray(new Long[0]);
                result.add(group);
            }
            for (Long[] userId : result) {
                this.Kick(roomId, userId);
            }
        }
//        if (!ZERO_STRING.equals(code) && !STRING_138.equals(code)) throw new TransactionalExcepion(json.toString());
        destroyRoom(roomId,createBy);
        return json.getString("Code");
    }

    /**
     * 销毁房间
     *
     * @param roomId
     * @return
     */
    public String destroyRoom(Long roomId,Long createBy) {
        log.info("销毁房间roomid：{}--czr:{}", roomId, createBy);
        JSONObject json = rest.requestGet(ZIM, DESTROYROOM, "&RoomId=" + roomId);
        return json.get("Code").toString();
    }


    /**
     * 获取房间人数
     *
     * @param roomIds 房间id数组
     * @return List<String> 人数集合
     */
    public List<Integer> describeUserNum(Long... roomIds) {
        log.info("获取房间人数roomid：{}--czr:{}", Arrays.stream(roomIds)
                .map(userId -> userId.toString())
                .collect(Collectors.joining(", ", "[", "]")), SecurityUtils.getUserId().toString());
        StringBuffer str = new StringBuffer();
        for (Long l : roomIds) {
            str.append("&RoomId[]=");
            str.append(l);
        }
        JSONObject json = rest.requestGet(RTC, DESCRIBEUSERNUM, str.toString());
        String code = json.get("Code").toString();
        if (!ZERO_STRING.equals(code) && !STRING_138.equals(code)) throw new TransactionalExcepion(json.toString());
        String roomIdList = json.getString("Data");
        JSONObject jsonObject = JSON.parseObject(roomIdList);
        List<JSONObject> userCountList = (List<JSONObject>) jsonObject.get("UserCountList");
        List<Integer> result = new ArrayList<>();
        for (JSONObject o : userCountList) {
            int userCount = o.getIntValue("UserCount");
            result.add(userCount);
        }
        return result;
    }

    /**
     * 移除房间成员
     *
     * @param roomId  房间id数组
     * @param userIds 用戶id集合
     * @return List<String> 人数集合
     */
    public String kickoutRoomUser(Long roomId, Long... userIds) {

        log.info("移除房间成员，房间id为roomid：{}--用户id为:{}", roomId, Arrays.stream(userIds)
                .map(userId -> userId.toString())
                .collect(Collectors.joining(", ", "[", "]")));
        StringBuffer str = new StringBuffer();
        str.append("&RoomId=");
        str.append(roomId);
        for (Long l : userIds) {
            str.append("&UserId[]=");
            str.append(l);
        }
        JSONObject json = rest.requestGet(ZIM, KICKOUTROOMUSER, str.toString());
        String code = json.get("Code").toString();
//        if (!ZERO_STRING.equals(code))   throw new TransactionalExcepion(json.toString());
        return code;
    }
    /**
     * 发送房间系统消息
     */
    public void sendRoomSysMsg(Long roomId, Long fromUserId, Map<String, Object> map){
        log.info("发送房间消息,roomId:{},userId:{};",roomId,fromUserId);
        rest.requestPost(ZIM,SENDROOMMESSAGE,map);
    }


}
