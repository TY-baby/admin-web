package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.vo.BroadcastMutedVo;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastMutedMapper;
import com.feitu.broadcast.domain.BroadcastMuted;
import com.feitu.broadcast.service.IBroadcastMutedService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.feitu.broadcast.constant.BaseConstans.MUTED_MESS_0;
import static com.feitu.broadcast.enums.NobleEnum.HD;
import static com.feitu.common.constant.NumberConstant.ONE_STRING;

/**
 * 禁言记录Service业务层处理
 *
 * @author LJ
 * @date 2023-12-26
 */
@Service
public class BroadcastMutedServiceImpl extends ServiceImpl<BroadcastMutedMapper, BroadcastMuted> implements IBroadcastMutedService {
    @Autowired
    private BroadcastMutedMapper broadcastMutedMapper;
    @Autowired
    private SysUserInformationService sysUserInformationService;


    /**
     * 查询禁言记录
     *
     * @param mutedId 禁言记录主键
     * @return 禁言记录
     */
    @Override
    public BroadcastMuted selectBroadcastMutedByMutedId(Long mutedId) {
        return broadcastMutedMapper.selectBroadcastMutedByMutedId(mutedId);
    }

    /**
     * 查询禁言记录列表
     *
     * @param broadcastMuted 禁言记录
     * @return 禁言记录
     */
    @Override
    public List<BroadcastMuted> selectBroadcastMutedList(BroadcastMuted broadcastMuted) {
        return broadcastMutedMapper.selectBroadcastMutedList(broadcastMuted);
    }

    /**
     * 查询禁言记录列表
     *
     * @param broadcastMuted 禁言记录
     * @return 禁言记录集合
     */
    public List<BroadcastMutedVo> mutedList(BroadcastMuted broadcastMuted) {
        return broadcastMutedMapper.mutedList(broadcastMuted);
    }

    /**
     * 新增禁言记录
     *
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    @Override
    public int insertBroadcastMuted(BroadcastMuted broadcastMuted) {
        return broadcastMutedMapper.insertBroadcastMuted(broadcastMuted);
    }

    /**
     * 修改禁言记录
     *
     * @param broadcastMuted 禁言记录
     * @return 结果
     */
    @Override
    public int updateBroadcastMuted(BroadcastMuted broadcastMuted) {
        return broadcastMutedMapper.updateBroadcastMuted(broadcastMuted);
    }

    /**
     * 批量删除禁言记录
     *
     * @param mutedIds 需要删除的禁言记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastMutedByMutedIds(Long[] mutedIds) {
        return broadcastMutedMapper.deleteBroadcastMutedByMutedIds(mutedIds);
    }

    /**
     * 删除禁言记录信息
     *
     * @param mutedId 禁言记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastMutedByMutedId(Long mutedId) {
        return broadcastMutedMapper.deleteBroadcastMutedByMutedId(mutedId);
    }

    /**
     * 操作禁言
     */
    public Integer operation(BroadcastMuted broadcastMuted) {
        //判断用户是否有防禁言功能
        SysUserInformation byId = sysUserInformationService.getById(broadcastMuted.getUserId());
        if (HD.getCode().equals(byId.getNobleId()))
            throw new BaseException(MUTED_MESS_0);
        LambdaQueryWrapper<BroadcastMuted> eq = new LambdaQueryWrapper<BroadcastMuted>()
                .eq(BroadcastMuted::getRoomId, broadcastMuted.getRoomId())
                .eq(BroadcastMuted::getDebutLogId, broadcastMuted.getDebutLogId())
                .eq(BroadcastMuted::getUserId, broadcastMuted.getUserId());
        BroadcastMuted one = broadcastMutedMapper.selectOne(eq);
        if (one == null) {
            broadcastMuted.setCreateBy(SecurityUtils.getUserId());
            return broadcastMutedMapper.insert(broadcastMuted);
        }
        broadcastMuted.setMutedId(one.getMutedId());
        broadcastMuted.setUpdateBy(SecurityUtils.getUserId());
        return broadcastMutedMapper.updateById(broadcastMuted);
    }
    /**
     * 根据用户id查看是否被禁言
     */
    public BroadcastMuted chackByUserId(BroadcastMuted broadcastMuted){
        LambdaQueryWrapper<BroadcastMuted> eq = new LambdaQueryWrapper<BroadcastMuted>()
                .eq(BroadcastMuted::getRoomId, broadcastMuted.getRoomId())
                .eq(BroadcastMuted::getDebutLogId, broadcastMuted.getDebutLogId())
                .eq(BroadcastMuted::getUserId, broadcastMuted.getUserId());
        BroadcastMuted bm = broadcastMutedMapper.selectOne(eq);
        if (bm==null || ONE_STRING.equals(bm.getMutedStatus()))return null;
        return bm;
    }
    /**
     * 根据开播清除禁言表
     * @return
     */
    public int clearByDebutLogId(Long debutLogId){
        return broadcastMutedMapper.clearByDebutLogId(debutLogId);
    }
}
