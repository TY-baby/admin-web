package com.feitu.broadcast.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastMemberMapper;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.BaseConstans.MEMBER_MESS_2;
import static com.feitu.broadcast.constant.BaseConstans.MEMBER_MESS_5;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.common.constant.NumberConstant.ONE_LONG;

/**
 * 公会成员Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
public class BroadcastMemberServiceImpl extends ServiceImpl<BroadcastMemberMapper, BroadcastMember> implements IBroadcastMemberService {
    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;

    /**
     * 查询公会成员
     *
     * @param memberId 公会成员主键
     * @return 公会成员
     */
    @Override
    public BroadcastMember selectBroadcastMemberByMemberId(Long memberId, Long guildId) {
        return broadcastMemberMapper.selectBroadcastMemberByMemberId(memberId, guildId);
    }

    /**
     * 获取房间所有成员信息
     */
    @Override
    public List<BroadcastMember> getRoomInfo(BroadcastMember broadcastMember) {
        return broadcastMemberMapper.getRoomInfo(broadcastMember);
    }

    /**
     * 查询公会成员列表
     *
     * @param broadcastMember 公会成员
     * @return 公会成员
     */
    @Override
    public List<BroadcastMember> selectBroadcastMemberList(BroadcastMember broadcastMember) {
        return broadcastMemberMapper.selectBroadcastMemberList(broadcastMember);
    }

    /**
     * 新增公会成员
     *
     * @param broadcastMember 公会成员
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public int insertBroadcastMember(BroadcastMember broadcastMember) {
       if (broadcastMember.getUserId()==null)broadcastMember.setUserId(SecurityUtils.getUserId());
        int i = 0;
        try {
            broadcastMember.setCreateTime(LocalDateTime.now());
            i =broadcastMemberMapper.insertBroadcastMember(broadcastMember);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 修改公会成员
     *
     * @param broadcastMember 公会成员
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBroadcastMember(BroadcastMember broadcastMember) {
        LambdaQueryWrapper<BroadcastMember> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastMember::getGuildId, broadcastMember.getGuildId())
                .eq(BroadcastMember::getRoomId, broadcastMember.getRoomId());
        BroadcastMember br = broadcastMemberMapper.selectOne(lambda);
        if (br != null) throw new BaseException(String.format(MEMBER_MESS_5, broadcastMember.getRoomTitle()));
        int i = 0;
        try {
            ResultUtiles.resultNumber(broadcastMemberMapper.update(broadcastMember,
                    new LambdaQueryWrapper<BroadcastMember>()
                            .eq(BroadcastMember::getMemberId, broadcastMember.getMemberId())
                            .eq(BroadcastMember::getGuildId, broadcastMember.getGuildId())
            ), UPDATE);
            i = ResultUtiles.resultNumber(broadcastRoomService.updeteByOccupant(broadcastMember.getRoomId(), broadcastMember.getUserId()), UPDATE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 根据公会族长id查看公会所有成员
     *
     * @param userId 公会成员
     * @return 结果
     */
    @Override
    public List<BroadcastMember> findByUserId(Long userId) {

        return broadcastMemberMapper.findByUserId(userId);
    }

    /**
     * 判断用户是否加入公会
     *
     * @param userId 公会成员
     * @return 结果
     */
    public BroadcastMember checkByUserId(Long userId) {
        return broadcastMemberMapper.checkByUserId(userId);
    }

    ;

    /**
     * 根据公会id查看公会所有成员
     */
    @Override
    public List<BroadcastMember> findByGuildId(Long guildId) {

        return broadcastMemberMapper.findByGuildId(guildId);
    }

    /**
     * 批量删除公会成员
     *
     * @param memberIds 需要删除的公会成员主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastMemberByMemberIds(List<Long> memberIds, Long guildId) {
        Stream stream = memberIds.stream();
        memberIds.stream().forEach(me -> {
            if (me == ONE_LONG) throw new BaseException(MEMBER_MESS_2);
        });
        Long[] objects = (Long[]) stream.toArray(String[]::new);
        return broadcastMemberMapper.deleteBroadcastMemberByMemberIds(objects, guildId);
    }

    /**
     * 取消房间绑定
     */
    public int cancel(Long memberId, Long guildId) {
        return broadcastMemberMapper.cancel(memberId, guildId);
    }

    /**
     * 删除公会成员信息
     *
     * @param memberId 公会成员主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastMemberByMemberId(Long memberId) {
        if (memberId == ONE_LONG) throw new BaseException(MEMBER_MESS_2);
        return broadcastMemberMapper.deleteBroadcastMemberByMemberId(memberId);
    }

    /**
     * 判断用户是否是公会成员
     *
     * @param userId 公会成员主键
     * @return TRUE是公会成员, FALSE是非公会成员
     */
    public BroadcastMember judgeByUserId(Long userId) {
        LambdaQueryWrapper<BroadcastMember> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastMember::getUserId, userId);
        return broadcastMemberMapper.selectOne(lambda);
    }

}
