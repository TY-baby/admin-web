package com.feitu.broadcast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.BroadcastRoomRoleAuthority;
import com.feitu.common.exception.base.TransactionalExcepion;

import java.util.List;

/**
 *
 *@author LJ
 *@date 2023/11/10
 */
public interface IBroadcastRoomRoleAuthorityService extends IService<BroadcastRoomRoleAuthority> {
    /**
     * 根据roleId删除权限
     *
     * @param roomRoleId
     * @return 结果
     */
    public int deleteByRoleId(Long roomRoleId);
    /**
     * 批量添加
     *
     * @param list
     * @return 结果
     */
    public int addList(List<BroadcastRoomRoleAuthority> list) throws TransactionalExcepion;
}
