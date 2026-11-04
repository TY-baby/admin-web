package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastAuthority;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 公会权限Service接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastAuthorityService extends IService<BroadcastAuthority>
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
     * 批量删除公会权限
     * 
     * @param authorityIds 需要删除的公会权限主键集合
     * @return 结果
     */
    public int deleteBroadcastAuthorityByAuthorityIds(Long[] authorityIds);

    /**
     * 删除公会权限信息
     * 
     * @param authorityId 公会权限主键
     * @return 结果
     */
    public int deleteBroadcastAuthorityByAuthorityId(Long authorityId);
    /**
     * 根据角色id获取权限数组
     */
    public AjaxResult findByRoleId(Long roleId);

}

