package com.feitu.broadcast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.broadcast.domain.BroadcastRoomRoleAuthority;
import com.feitu.broadcast.mapper.BroadcastRoomRoleAuthorityMapper;
import com.feitu.broadcast.service.IBroadcastRoomRoleAuthorityService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.TransactionalExcepion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.feitu.broadcast.constant.CURDConstant.DELETE;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;

/**
 * @author LJ
 * @date 2023/11/10
 */
@Service
public class BroadcastRoomRoleAuthorityServiceImpl extends ServiceImpl<BroadcastRoomRoleAuthorityMapper, BroadcastRoomRoleAuthority> implements IBroadcastRoomRoleAuthorityService {
    @Autowired
    BroadcastRoomRoleAuthorityMapper broadcastRoomRoleAuthorityMapper;
    /**
     * 根据roleId删除权限
     *
     * @param roomRoleId
     * @return 结果
     */
    @Override
    public int deleteByRoleId(Long roomRoleId) {
        LambdaQueryWrapper<BroadcastRoomRoleAuthority> lambda= new LambdaQueryWrapper<> ();
        lambda.eq(BroadcastRoomRoleAuthority::getRoleId,roomRoleId);
        return broadcastRoomRoleAuthorityMapper.delete(lambda);
    }

    @Override
    public int addList(List<BroadcastRoomRoleAuthority> list) throws TransactionalExcepion {
        return ResultUtiles.resultNumber(broadcastRoomRoleAuthorityMapper.addList(list),INSERT);
    }
}