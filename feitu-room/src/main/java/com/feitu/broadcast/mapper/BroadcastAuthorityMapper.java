package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastAuthority;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 公会权限Mapper接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface BroadcastAuthorityMapper extends BaseMapper<BroadcastAuthority>
{
    /**
     * 查询公会权限
     * 
     * @param authorityId 公会权限主键
     * @return 公会权限
     */
    public BroadcastAuthority selectBroadcastAuthorityByAuthorityId(Long authorityId);

    /**
     * 查询公会权限列表
     * 
     * @param broadcastAuthority 公会权限
     * @return 公会权限集合
     */
    public List<BroadcastAuthority> selectBroadcastAuthorityList(BroadcastAuthority broadcastAuthority);

    /**
     * 新增公会权限
     * 
     * @param broadcastAuthority 公会权限
     * @return 结果
     */
    public int insertBroadcastAuthority(BroadcastAuthority broadcastAuthority);

    /**
     * 修改公会权限
     * 
     * @param broadcastAuthority 公会权限
     * @return 结果
     */
    public int updateBroadcastAuthority(BroadcastAuthority broadcastAuthority);

    /**
     * 删除公会权限
     * 
     * @param authorityId 公会权限主键
     * @return 结果
     */
    public int deleteBroadcastAuthorityByAuthorityId(Long authorityId);

    /**
     * 批量删除公会权限
     * 
     * @param authorityIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastAuthorityByAuthorityIds(Long[] authorityIds);
    /**
     * 根据角色id获取权限数组
     */
    public List<BroadcastAuthority> findByRoleId(Long roleId);

}
