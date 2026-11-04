package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 房间角色Mapper接口
 * 
 * @author LJ
 * @date 2023-10-18
 */
public interface BroadcastRoomRoleMapper extends BaseMapper<BroadcastRoomRole>
{
    /**
     * 查询房间角色
     * 
     * @param roomRoleId 房间角色主键
     * @return 房间角色
     */
    public BroadcastRoomRole selectBroadcastRoomRoleByRoomRoleId(Long roomRoleId);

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
     * 删除房间角色
     * 
     * @param roomRoleId 房间角色主键
     * @return 结果
     */
    public int deleteBroadcastRoomRoleByRoomRoleId(Long roomRoleId);

    /**
     * 批量删除房间角色
     * 
     * @param roomRoleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomRoleByRoomRoleIds(Long[] roomRoleIds);
}
