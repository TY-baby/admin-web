package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastRoomRoleAuthority;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 角色权限Mapper接口
 * 
 * @author feitu
 * @date 2023-10-21
 */
public interface BroadcastRoomRoleAuthorityMapper extends BaseMapper<BroadcastRoomRoleAuthority>
{
    /**
     * 查询角色权限
     * 
     * @param roleAuthorityId 角色权限主键
     * @return 角色权限
     */
    public BroadcastRoomRoleAuthority selectBroadcastRoomRoleAuthorityByRoleAuthorityId(Long roleAuthorityId);

    /**
     * 查询角色权限列表
     * 
     * @param broadcastRoomRoleAuthority 角色权限
     * @return 角色权限集合
     */
    public List<BroadcastRoomRoleAuthority> selectBroadcastRoomRoleAuthorityList(BroadcastRoomRoleAuthority broadcastRoomRoleAuthority);

    /**
     * 新增角色权限
     * 
     * @param broadcastRoomRoleAuthority 角色权限
     * @return 结果
     */
    public int insertBroadcastRoomRoleAuthority(BroadcastRoomRoleAuthority broadcastRoomRoleAuthority);

    /**
     * 修改角色权限
     * 
     * @param broadcastRoomRoleAuthority 角色权限
     * @return 结果
     */
    public int updateBroadcastRoomRoleAuthority(BroadcastRoomRoleAuthority broadcastRoomRoleAuthority);

    /**
     * 删除角色权限
     * 
     * @param roleAuthorityId 角色权限主键
     * @return 结果
     */
    public int deleteBroadcastRoomRoleAuthorityByRoleAuthorityId(Long roleAuthorityId);

    /**
     * 批量删除角色权限
     * 
     * @param roleAuthorityIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRoomRoleAuthorityByRoleAuthorityIds(Long[] roleAuthorityIds);
    /**
     * 批量添加角色权限
     *
     * @param list 需要删除的数据主键集合
     * @return 结果
     */
    public int addList(List<BroadcastRoomRoleAuthority> list);
}
