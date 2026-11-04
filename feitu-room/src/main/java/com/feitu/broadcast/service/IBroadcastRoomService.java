package com.feitu.broadcast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.BroadcastSerialRequest;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.feitu.broadcast.domain.count.PeopleInRoom;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 房间（直播间）Service接口
 *
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastRoomService extends IService<BroadcastRoom>
{
    /**
     * 查询房间（直播间）
     *
     * @param roomId 房间（直播间）主键
     * @return 房间（直播间）
     */
    public BroadcastRoom selectBroadcastRoomByRoomId(Long roomId);
    /**
     * 获取在线的直播间
     */
    public List<BroadcastRoom> getActiveRoom(Long guild);
    /**
     * 房间详情（直播间）
     *
     * @param roomId 房间（直播间）主键
     * @return 房间（直播间）
     */
    public BroadcastRoomVo findRoomInfo(Long roomId,Long guildId);
    /**
     * 查看是否有房间(新版)
     */
    public BroadcastRoomVo checkRoomNow();
    /**
     * 查看是否有房间(旧版)
     */
    public BroadcastRoomVo checkRoom();
    /**
     * 根据房间类型获取房间详情
     */
    public BroadcastRoomVo findByRoomType(String roomType);

    /**
     * 验证房间是否存在，是否绑定靓号
     *
     * @param roomId 靓号管理
     * @return 结果
     */
    public BroadcastRoom saveRoomOne(Long roomId,BroadcastSpecial bs);

    /**
     * 查询房间（直播间）列表
     *
     * @param broadcastRoomDto 房间（直播间）
     * @return 房间（直播间）集合
     */
    public List<BroadcastRoomVo> selectBroadcastRoomList(BroadcastRoomDto broadcastRoomDto);

    /**
     * 新增房间（直播间）
     *
     * @param broadcastRoomDto 房间（直播间）（旧版）
     * @return 结果
     */
    public Long insertBroadcastRoom(BroadcastRoomDto broadcastRoomDto);
    /**
     * 新增房间（直播间）
     *
     * @param broadcastRoomDto 房间（直播间）(现在)
     * @return 结果
     */
    public Map<String,Object> insertBroadcastRoomNow(BroadcastRoomDto broadcastRoomDto);
    /**
     * 修改房间（直播间）
     *
     * @param broadcastRoom 房间（直播间）
     * @return 结果
     */
    public int updateBroadcastRoom(BroadcastRoom broadcastRoom);
    /**
     * 审核
     */
    public int roomExamine(BroadcastRoom broadcastRoom);
    /**
     * 修改状态
     */
    public int changeStatus(BroadcastRoom broadcastRoom);

    /**
     * 批量删除房间（直播间）
     *
     * @param roomIds 需要删除的房间（直播间）主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomByRoomIds(Long[] roomIds,Long guildId);

    /**
     * 删除房间（直播间）信息
     *
     * @param roomId 房间（直播间）主键
     * @return 结果
     */
    public int deleteBroadcastRoomByRoomId(Long roomId);

    /**
     * 多条件查询正在直播的房间
     *
     * @param broadcastRoom 房间（直播间）
     * @return 房间（直播间）集合
     */
    public List<BroadcastRoomVo>  findByList(BroadcastRoomDto broadcastRoom);
    /**
     * 修改房间公告
     *
     * @param  broadcastRoomDto（直播间）
     * @return 结果
     */
    public int updateRoomNotice(BroadcastRoomDto broadcastRoomDto);
    /**
     * 查询总收礼数和当前直播开始多长时间
     */
    Map<String, Object> findByTotalAndTime(Long roomId);
    /**
     * 修改热门状态为热门
     * @param roomActive
     * @return
     */
    public int changeState(Long roomId,String roomActive);

    /**
     * 当前人数
     */
    public int flow( PeopleInRoom peopleInRoom) ;
    /**
     * 修改房间使用人
     */
    public int updeteByOccupant(Long roomId, Long  userId);

    /**
     * 访客退房清理申请表、麦序表
     */
    public String checkOut(BroadcastSerialRequest broadcastSerialRequest);
    /**
     * 根据用户id查看用户是否在直播（开房或麦上的主播）
     */
    public List<BroadcastRoomVo>  getLiveStatus(Long[] userIds);
    /**
     * 获取房间用户列表
     */
    public List<BroadcastRoomVo> getUsersByRoomId( Long roomId) ;

    /**
     * 获取有多少使用热门卡的房间
     */
    public int countByActive();

    /**
     * 根据标签随机返回一个房间
     */
    public BroadcastRoomVo randomRoomByLabel(Long labelId);
    /**
     * 根据房主性别随机返回一个房间
     */
    public BroadcastRoomVo randomRoomBySex(int sex);
    /**
     * 从即枸获取在线人数
     */
    public int getRealNumberZego(BroadcastRoomVo roomInfo);

    /**
     * 获取房间人数在线人数
     */
    public Map<String,Long> getRealNumber();

    /**
     * 根据roomId从cache中拿去房间标题
     */
    public String getRoomTitle(Long roomId);


//    boolean titleUser(Long userId);
    boolean titleUser();
}
