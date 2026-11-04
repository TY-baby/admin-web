package com.feitu.broadcast.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.constant.NumberConstant;
import com.feitu.broadcast.domain.BroadcastRoomRoleAuthority;
import com.feitu.broadcast.mapper.BroadcastRoomRoleAuthorityMapper;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastAuthorityMapper;
import com.feitu.broadcast.domain.BroadcastAuthority;
import com.feitu.broadcast.service.IBroadcastAuthorityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.CURDConstant.INSERT;

/**
 * 公会权限Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
public class BroadcastAuthorityServiceImpl extends ServiceImpl<BroadcastAuthorityMapper, BroadcastAuthority> implements IBroadcastAuthorityService {
    @Autowired
    private BroadcastAuthorityMapper broadcastAuthorityMapper;
    @Autowired
    private BroadcastRoomRoleAuthorityMapper broadcastRoomRoleAuthorityMapper;

    /**
     * 查询公会权限
     *
     * @param authorityId 公会权限主键
     * @return 公会权限
     */
    @Override
    public BroadcastAuthority selectBroadcastAuthorityByAuthorityId(Long authorityId) {
        return broadcastAuthorityMapper.selectBroadcastAuthorityByAuthorityId(authorityId);
    }

    /**
     * 查询公会权限列表
     *
     * @param broadcastAuthority 公会权限
     * @return 公会权限
     */
    @Override
    public List<BroadcastAuthority> selectBroadcastAuthorityList(BroadcastAuthority broadcastAuthority) {
        return broadcastAuthorityMapper.selectBroadcastAuthorityList(broadcastAuthority);
    }

    /**
     * 新增公会权限
     *
     * @param broadcastAuthority 公会权限
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public int insertBroadcastAuthority(BroadcastAuthority broadcastAuthority) {
        int i=0;
        try {
            broadcastAuthority.setCreateBy(SecurityUtils.getUserId());
            ResultUtiles.resultNumber(broadcastAuthorityMapper.insert(broadcastAuthority),INSERT);
            BroadcastRoomRoleAuthority broadcastRoomRoleAuthority = new BroadcastRoomRoleAuthority(NumberConstant.ONE_LONG, broadcastAuthority.getAuthorityId());
            i=ResultUtiles.resultNumber(broadcastRoomRoleAuthorityMapper.insert(broadcastRoomRoleAuthority),INSERT);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 修改公会权限
     *
     * @param broadcastAuthority 公会权限
     * @return 结果
     */
    @Override
    public int updateBroadcastAuthority(BroadcastAuthority broadcastAuthority) {
        broadcastAuthority.setUpdateBy(SecurityUtils.getUserId());
        return broadcastAuthorityMapper.updateBroadcastAuthority(broadcastAuthority);
    }

    /**
     * 批量删除公会权限
     *
     * @param authorityIds 需要删除的公会权限主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastAuthorityByAuthorityIds(Long[] authorityIds) {
        return broadcastAuthorityMapper.deleteBroadcastAuthorityByAuthorityIds(authorityIds);
    }

    /**
     * 删除公会权限信息
     *
     * @param authorityId 公会权限主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastAuthorityByAuthorityId(Long authorityId) {
        return broadcastAuthorityMapper.deleteBroadcastAuthorityByAuthorityId(authorityId);
    }

    /**
     * 根据角色id获取权限数组
     */
    public AjaxResult findByRoleId(Long roleId) {
        AjaxResult ajax = AjaxResult.success();
        List<BroadcastAuthority> broadcastAuthorities = broadcastAuthorityMapper.selectList(new LambdaQueryWrapper<>());
        ajax.put("authorityList", broadcastAuthorities);
        if (roleId != null) {
            List<BroadcastAuthority> byRoleId = broadcastAuthorityMapper.findByRoleId(roleId);
            ajax.put("authorityIds", byRoleId.stream().map(BroadcastAuthority::getAuthorityId).collect(Collectors.toList()));
        }
        return ajax;
    }


}
