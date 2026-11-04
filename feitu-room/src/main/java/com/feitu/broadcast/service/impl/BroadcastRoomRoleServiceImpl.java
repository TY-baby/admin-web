package com.feitu.broadcast.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastRoomRoleAuthority;
import com.feitu.broadcast.service.IBroadcastRoomRoleAuthorityService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastRoomRoleMapper;
import com.feitu.broadcast.domain.BroadcastRoomRole;
import com.feitu.broadcast.service.IBroadcastRoomRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import static com.feitu.broadcast.constant.BaseConstans.ROLE_MESS_1;
import static com.feitu.broadcast.constant.CURDConstant.DELETE;
import static com.feitu.common.constant.NumberConstant.ZERO;

/**
 * 房间角色Service业务层处理
 *
 * @author LJ
 * @date 2023-10-18
 */
@Service
public class BroadcastRoomRoleServiceImpl extends ServiceImpl<BroadcastRoomRoleMapper, BroadcastRoomRole> implements IBroadcastRoomRoleService {
    @Autowired
    private BroadcastRoomRoleMapper broadcastRoomRoleMapper;
    @Autowired
    private IBroadcastRoomRoleAuthorityService broadcastRoomRoleAuthorityService;

    /**
     * 查询房间角色
     *
     * @param roomRoleId 房间角色主键
     * @return 房间角色
     */
    @Override
    public BroadcastRoomRole selectBroadcastRoomRoleByRoomRoleId(Long roomRoleId) {
        return broadcastRoomRoleMapper.selectById(roomRoleId);

    }
    /**
     * 根据权限表示查看id
     *
     * @param roomRoleKey 房间角色主键
     * @return 房间角色
     */
    @Override
    public Long findByRoomRoleKey(String roomRoleKey) {
        BroadcastRoomRole one = broadcastRoomRoleMapper.selectOne(
                new LambdaQueryWrapper<BroadcastRoomRole>()
                        .eq(BroadcastRoomRole::getRoomRoleKey, roomRoleKey)
        );
        return one.getRoomRoleId();
    }

    /**
     * 查询房间角色列表
     *
     * @param broadcastRoomRole 房间角色
     * @return 房间角色
     */
    @Override
    public List<BroadcastRoomRole> selectBroadcastRoomRoleList(BroadcastRoomRole broadcastRoomRole) {
        LambdaQueryWrapper<BroadcastRoomRole> lambdaQueryWrapper = new LambdaQueryWrapper();
        lambdaQueryWrapper.eq(!StringUtils.isEmpty(broadcastRoomRole.getRoomStatus()), BroadcastRoomRole::getRoomStatus, broadcastRoomRole.getRoomStatus())
                .like(!StringUtils.isEmpty(broadcastRoomRole.getRoomRoleName()), BroadcastRoomRole::getRoomRoleName, broadcastRoomRole.getRoomRoleName());
        return broadcastRoomRoleMapper.selectList(lambdaQueryWrapper);
    }

    /**
     * 新增房间角色
     *
     * @param broadcastRoomRole 房间角色
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public int insertBroadcastRoomRole(BroadcastRoomRole broadcastRoomRole) {
        List<BroadcastRoomRoleAuthority> list=new ArrayList<>();
        broadcastRoomRole.setCreateBy(SecurityUtils.getUserId());
        int i=0;
        try {
            if(broadcastRoomRole.getRoomRoleId()!=null) ResultUtiles.resultNumber( broadcastRoomRoleAuthorityService.deleteByRoleId(broadcastRoomRole.getRoomRoleId()),DELETE);
            ResultUtiles.resultNumber( broadcastRoomRoleMapper.insert(broadcastRoomRole),String.format(ROLE_MESS_1,broadcastRoomRole.getRoomRoleKey()));
            broadcastRoomRole.getAuthorityIds().stream().forEach(authorityId->{
                list.add( new BroadcastRoomRoleAuthority(broadcastRoomRole.getRoomRoleId(),authorityId));
            });
          i= broadcastRoomRoleAuthorityService.addList(list);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 修改房间角色
     *
     * @param broadcastRoomRole 房间角色
     * @return 结果
     */
    @Override
    public int updateBroadcastRoomRole(BroadcastRoomRole broadcastRoomRole) {
        broadcastRoomRole.setUpdateBy(SecurityUtils.getUserId());
        broadcastRoomRoleAuthorityService.deleteByRoleId(broadcastRoomRole.getRoomRoleId());
        List<BroadcastRoomRoleAuthority> list=new ArrayList<>();
        broadcastRoomRole.getAuthorityIds().stream().forEach(authorityId->{
            list.add( new BroadcastRoomRoleAuthority(broadcastRoomRole.getRoomRoleId(),authorityId));
        });
        try {
            if (list.size()>ZERO)broadcastRoomRoleAuthorityService.addList(list);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return broadcastRoomRoleMapper.updateById(broadcastRoomRole);
    }

    /**
     * 批量删除房间角色
     *
     * @param roomRoleIds 需要删除的房间角色主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomRoleByRoomRoleIds(List<Long> roomRoleIds) {
        return broadcastRoomRoleMapper.deleteBatchIds(roomRoleIds);
    }

    /**
     * 删除房间角色信息
     *
     * @param roomRoleId 房间角色主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRoomRoleByRoomRoleId(Long roomRoleId) {
        return broadcastRoomRoleMapper.deleteBroadcastRoomRoleByRoomRoleId(roomRoleId);
    }
}
