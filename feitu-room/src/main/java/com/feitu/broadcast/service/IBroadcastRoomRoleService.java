package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 房间角色Service接口
 * 
 * @author LJ
 * @date 2023-10-18
 */
public interface IBroadcastRoomRoleService extends IService<BroadcastRoomRole>
{
    /**
     * 查询房间角色
     * 
     * @param roomRoleId 房间角色主键
     * @return 房间角色
     */
    public BroadcastRoomRole selectBroadcastRoomRoleByRoomRoleId(Long roomRoleId);
    /**
     * 根据权限表示查看id
     *
     * @param roomRoleKey 房间角色主键
     * @return 房间角色
     */
    public Long findByRoomRoleKey(String roomRoleKey);

    /**
     * 查询房间角色列表
     * 
     * @param broadcastRoomRole 房间角色
     * @return 房间角色集合
     */
    public List<BroadcastRoomRole> selectBroadcastRoomRoleList(BroadcastRoomRole broadcastRoomRole);

    /**
     * 新增房间角色
     * 
     * @param broadcastRoomRole 房间角色
     * @return 结果
     */
    public int insertBroadcastRoomRole(BroadcastRoomRole broadcastRoomRole);

    /**
     * 修改房间角色
     * 
     * @param broadcastRoomRole 房间角色
     * @return 结果
     */
    public int updateBroadcastRoomRole(BroadcastRoomRole broadcastRoomRole);

    /**
     * 批量删除房间角色
     * 
     * @param roomRoleIds 需要删除的房间角色主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomRoleByRoomRoleIds(List<Long>  roomRoleIds);

    /**
     * 删除房间角色信息
     * 
     * @param roomRoleId 房间角色主键
     * @return 结果
     */
    public int deleteBroadcastRoomRoleByRoomRoleId(Long roomRoleId);
}
