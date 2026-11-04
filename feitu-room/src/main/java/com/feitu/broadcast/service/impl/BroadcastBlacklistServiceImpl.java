package com.feitu.broadcast.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.vo.BroadcastBlacklistVo;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastBlacklistMapper;
import com.feitu.broadcast.domain.BroadcastBlacklist;
import com.feitu.broadcast.service.IBroadcastBlacklistService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.feitu.broadcast.constant.BaseConstans.BLACKLIST_MESS_0;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 房间黑名单Service业务层处理
 *
 * @author LJ
 * @date 2023-12-26
 */
@Service
public class BroadcastBlacklistServiceImpl extends ServiceImpl<BroadcastBlacklistMapper, BroadcastBlacklist> implements IBroadcastBlacklistService {
    @Autowired
    private BroadcastBlacklistMapper broadcastBlacklistMapper;

    /**
     * 查询房间黑名单
     *
     * @param blacklistId 房间黑名单主键
     * @return 房间黑名单
     */
    @Override
    public BroadcastBlacklist selectBroadcastBlacklistByBlacklistId(Long blacklistId) {
        return broadcastBlacklistMapper.selectBroadcastBlacklistByBlacklistId(blacklistId);
    }

    /**
     * 查询房间黑名单列表
     *
     * @param broadcastBlacklist 房间黑名单
     * @return 房间黑名单
     */
    @Override
    public List<BroadcastBlacklist> selectBroadcastBlacklistList(BroadcastBlacklist broadcastBlacklist) {
        return broadcastBlacklistMapper.selectBroadcastBlacklistList(broadcastBlacklist);
    }
    /**
     * 查询房间黑名单列表
     */
    public  List<BroadcastBlacklistVo>  blacklistList(BroadcastBlacklist broadcastBlacklist){
        return broadcastBlacklistMapper.blacklistList(broadcastBlacklist);
    }
    /**
     * 新增房间黑名单
     *
     * @param broadcastBlacklist 房间黑名单
     * @return 结果
     */
    @Override
    public int insertBroadcastBlacklist(BroadcastBlacklist broadcastBlacklist) {
        BroadcastBlacklist one = broadcastBlacklistMapper.selectOne(
                new LambdaQueryWrapper<BroadcastBlacklist>()
                        .eq(BroadcastBlacklist::getUserId, broadcastBlacklist.getUserId())
                        .eq(BroadcastBlacklist::getRoomId, broadcastBlacklist.getRoomId()));
        if (one!=null){
            if (!one.getDelFlag())throw new BaseException(BLACKLIST_MESS_0);
            else {
                one.setDelFlag(!one.getDelFlag());
                one.setUpdateTime(LocalDateTime.now());
                one.setUpdateBy(SecurityUtils.getUserId());
                return  broadcastBlacklistMapper.updateById(one);
            }

        }
        broadcastBlacklist.setCreateBy(SecurityUtils.getUserId());
        return broadcastBlacklistMapper.insertBroadcastBlacklist(broadcastBlacklist);
    }

    /**
     * 修改房间黑名单
     *
     * @param broadcastBlacklist 房间黑名单
     * @return 结果
     */
    @Override
    public int updateBroadcastBlacklist(BroadcastBlacklist broadcastBlacklist) {
        return broadcastBlacklistMapper.updateBroadcastBlacklist(broadcastBlacklist);
    }

    /**
     * 批量删除房间黑名单
     *
     * @param blacklistIds 需要删除的房间黑名单主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastBlacklistByBlacklistIds(Long[] blacklistIds) {
        return broadcastBlacklistMapper.deleteBroadcastBlacklistByBlacklistIds(blacklistIds);
    }

    /**
     * 删除房间黑名单信息
     *
     * @param blacklistId 房间黑名单主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastBlacklistByBlacklistId(Long blacklistId) {
        return broadcastBlacklistMapper.deleteBroadcastBlacklistByBlacklistId(blacklistId);
    }
    /**
     * 查看用户是否被当前房间拉黑
     */
    public BroadcastBlacklist checkUserInRoom( Long roomId, Long userId){
      return  broadcastBlacklistMapper.selectOne(
                new LambdaQueryWrapper<BroadcastBlacklist>()
                        .eq(BroadcastBlacklist::getUserId,userId)
                        .eq(BroadcastBlacklist::getRoomId,roomId));
    }
}
