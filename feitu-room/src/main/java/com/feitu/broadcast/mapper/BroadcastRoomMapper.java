package com.feitu.broadcast.mapper;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.feitu.broadcast.domain.BroadcastRoom;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import org.apache.ibatis.annotations.Param;

/**
 * 房间（直播间）Mapper接口
 *
 * @author LJ
 * @date 2023-10-14
 */
public interface BroadcastRoomMapper extends BaseMapper<BroadcastRoom> {


    /**
     * 查询房间（直播间）列表
     *
     * @param broadcastRoom 房间（直播间）
     * @return 房间（直播间）集合
     */
    public List<BroadcastRoomVo> selectBroadcastRoomList(BroadcastRoomDto broadcastRoom);

    /**
     * 房间详情（直播间）
     *
     * @param broadcastRoomDto
     * @return 房间（直播间）
     */
    public BroadcastRoomVo findRoomInfo(BroadcastRoomDto broadcastRoomDto);
    /**
     * 多条件查询正在直播的房间
     *
     * @param broadcastRoomDto 房间（直播间）
     * @return 房间（直播间）集合
     */
    public List<BroadcastRoomVo>  findByList(BroadcastRoomDto broadcastRoomDto);
    /**
     * 验证绑定
     *
     * @param roomId 房间（直播间）
     * @return 房间（直播间）集合
     */
    public BroadcastRoom checkBind( Long roomId);

    /**
     * 新增房间（直播间）
     *
     * @param broadcastRoomDto 房间（直播间）
     * @return 结果
     */
    public int insertBroadcastRoom(BroadcastRoomDto broadcastRoomDto);

    /**
     * 修改房间（直播间）
     *
     * @param broadcastRoom 房间（直播间）
     * @return 结果
     */
    public int updateBroadcastRoom(BroadcastRoom broadcastRoom);

    /**
     * 删除房间（直播间）
     *
     * @param roomId 房间（直播间）主键
     * @return 结果
     */
    public int deleteBroadcastRoomByRoomId(Long roomId);

    /**
     * 批量删除房间（直播间）
     *
     * @param roomIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomByRoomIds(@Param("roomIds") Long[] roomIds,@Param("guildId")Long guildId);
    /**
     * 查询总收礼数和当前直播开始多长时间
     */
    public Map<String,Object> findByTotalAndTime(@Param("roomId") Long roomId);

    /**
     * 修改热门状态为热门
     * @param
     * @return
     */
    public int changeState(@Param("roomId")Long roomId,@Param("roomActive") String roomActive);
    /**
     * 验证用户是否属于该房间的房主或管理
     * @param
     * @return
     */
    public Long   checkRole(@Param("roomId")Long roomId,@Param("userId") Long userId,@Param("roomRoleKey") String roomRoleKey);
    /**
     * 根据用户id查看用户是否在直播（开房或麦上的主播）
     */
    public List<BroadcastRoomVo> getLiveStatus(@Param("userIds")Long[] userIds);
    /**
     * 根据用户id集合获取用户头像和头饰
     */
    public List<BroadcastRoomVo>  getUserInfo(@Param("userIds")List<String> userIds);

    /**
     * 获取有多少使用热门卡的房间
     */
    public int countByActive();

    int roomRole(@Param("roomId") Long roomId,@Param("userId") Long userId);

    int updateByIdDTO(BroadcastRoomDto broadcastRoomDto);

}
