package com.feitu.broadcast.mapper;

import cn.hutool.db.meta.JdbcType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.utils.ResultUtiles;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;

import java.util.List;

/**
 * 麦序
 *
 * @author LJ
 * @date 2023-10-19
 */
@Mapper
public interface BroadcastSerialMapper extends BaseMapper<BroadcastSerial> {
    /**
     * 获取房间相应麦序列表
     * @param roomId
     * @return
     */
    public List<BroadcastSerial> findByRoomId(@Param("roomId") Long roomId,@Param("debutLogId") Long debutLogId);

    public Long getCharmSum(@Param("debutLogId") Long debutLogId,@Param("userId") Long userId);

    /**
     * 创建房间麦序
     * @param roomId
     * @return
     */
    public int addAll(@Param("roomId") Long roomId);

    /**
     * 根据麦序Id初始化麦序状态
     * @param broadcastSerial
     * @return
     */
    public int updateBySerialId(BroadcastSerial broadcastSerial);

    /**
     * 根据麦序Id锁麦解麦
     * @param broadcastSerial
     * @return
     */
    public int lockAndUnlockBySerialId(BroadcastSerial broadcastSerial);

    /**
     * 根据房间id初始化麦序状态
     * @param broadcastSerial
     * @return
     */
    public int updateByRoomId(BroadcastSerial broadcastSerial);

    /**
     * 根据用户Id和房间id初始化麦序状态
     * broadcastSerialRequest
     * @return
     */
    public int  updateByUserIdAndRoomId(BroadcastSerialRequest broadcastSerialRequest);
    /**
     * 判断用户是否在麦上
     * @param userId
     * @return BroadcastSerial
     */
    public BroadcastSerial checkMaishang(Long userId);

    //获取空位麦序
    public BroadcastSerial getUsable(Long roomId);
    //将用户加入麦序表
//    Integer updateByRoomIdAndUserId(BroadcastSerial broadcastSerial);
    /**
     *     <update id="updateByRoomIdAndUserId" parameterType="BroadcastSerial">
     *         UPDATE broadcast_serial set user_id=#{userId},serial_status=#{serialStatus}
     *         <if test="mikeStatus != null and mikeStatus != ''">, mike_status=#{mikeStatus}</if>
     *         where room_id=#{roomId}
     *         and serial_id = #{serialId}
     *         ORDER BY serial_value
     *         LIMIT 1
     *     </update>
     */
    Integer updateByRoomIdAndUserId(BroadcastSerial broadcastSerial);
    //获取一行数据
    BroadcastSerial findOne(BroadcastSerial broadcastSerial);
    //根据麦序id 修改麦克风状态
    Integer  updateMikeStatus(BroadcastSerial broadcastSerial);

    Integer updateSerial(BroadcastSerial broadcastSerial);

    BroadcastSerial findSerialStatus(@Param("roomId") Long roomId,@Param("serialValue") String serialValue);
}
