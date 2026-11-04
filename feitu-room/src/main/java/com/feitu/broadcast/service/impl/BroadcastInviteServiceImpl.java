package com.feitu.broadcast.service.impl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.enums.CheckJoinEnum;
import com.feitu.broadcast.enums.InviteEnum;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.broadcast.utils.ParamUtiles;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.enums.RealAuthStatus;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastInviteMapper;
import com.feitu.broadcast.domain.BroadcastInvite;
import com.feitu.broadcast.service.IBroadcastInviteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.broadcast.constant.CURDConstant.*;
import static com.feitu.common.constant.NumberConstant.*;

/**
 * 主播邀约记录Service业务层处理
 *
 * @author LJ
 * @date 2023-11-11
 */

@Service
public class BroadcastInviteServiceImpl extends ServiceImpl<BroadcastInviteMapper, BroadcastInvite> implements IBroadcastInviteService {
    @Autowired
    private BroadcastInviteMapper broadcastInviteMapper;
    @Autowired
    private IBroadcastMemberService broadcastMemberService;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    /**
     * 查询主播邀约记录
     *
     * @param inviteId 主播邀约记录主键
     * @return 主播邀约记录
     */
    @Override
    public BroadcastInvite selectBroadcastInviteByInviteId(Long inviteId, Long guildId) {
        return broadcastInviteMapper.selectBroadcastInviteByInviteId(inviteId, guildId);
    }

    /**
     * 查询主播邀约记录列表
     *
     * @param broadcastInvite 主播邀约记录
     * @return 主播邀约记录
     */
    @Override
    public List<BroadcastInvite> selectBroadcastInviteList(BroadcastInvite broadcastInvite) {
        return broadcastInviteMapper.selectBroadcastInviteList(broadcastInvite);
    }

    /**
     * 新增主播邀约记录
     *
     * @param broadcastInvite 主播邀约记录
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public Map<String, Object> insertBroadcastInvite(BroadcastInvite broadcastInvite) {
        //判断主播是否存在
        if (sysUserInformationService.getById(broadcastInvite.getUserId()) == null)
            throw new BaseException(String.format(INVITE_MESS_6, broadcastInvite.getUserId()));
        //当前逻辑是主播只能入驻一个公会，如若需要修改为主播需要入驻多个工会
        //添加查询条件inviteExclusive!=0

        //邀约人是否拥有公会
        BroadcastGuild byUserId = broadcastGuildService.checkbyUserId(SecurityUtils.getUserId());
        if (byUserId == null) throw new BaseException(INVITE_MESS_4);
        broadcastInvite.setGuildId(byUserId.getGuildId());
        broadcastInvite.setCreateTime(LocalDateTime.now());
        broadcastInvite.setUpdateTime(LocalDateTime.now());

        //判断主播是否确认公会
        BroadcastMember broadcastMember = broadcastMemberService.checkByUserId(broadcastInvite.getUserId());
        if (broadcastMember != null)
            throw new BaseException(String.format(InviteEnum.getName(ONE_STRING), broadcastInvite.getUserId()));
        //判断在邀约表中的唯一性
        broadcastInvite.setCreateBy(SecurityUtils.getUserId());
        LambdaQueryWrapper<BroadcastInvite> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastInvite::getUserId, broadcastInvite.getUserId());
        lambda.eq(BroadcastInvite::getGuildId, broadcastInvite.getGuildId());
        BroadcastInvite br = broadcastInviteMapper.selectOne(lambda);

        if (br != null && !TWO_STRING.equals(br.getInviteStatus()))
            throw new BaseException(String.format(InviteEnum.getName(br.getInviteStatus()), broadcastInvite.getUserId()));
        // 验证是否实名，验证姓名是否一致
        RealAuthStatus realAuthStatus = sysUserInformationService.selectRealAuthenticationStatus(broadcastInvite.getUserId(), broadcastInvite.getUserName());
        int i = 0;
        try {
            if (realAuthStatus.getValue() != ONE) {
                broadcastInvite.setInviteNotes(realAuthStatus.getMsg());
                broadcastInvite.setInviteStatus(TWO_STRING);
                if (br == null) {
                    broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                } else {
                    broadcastInvite.setInviteId(br.getInviteId());
                    broadcastInviteMapper.insertLog(br);
                    broadcastInviteMapper.updateById(broadcastInvite);
                }
                return ParamUtiles.getParam(STRING_500, RealAuthStatus.getName(realAuthStatus.getValue()));
            }

            if (br == null) {
                broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                return ParamUtiles.getParam(ONE_STRING, "");
            }
            //判断用户是否已签约其他公司
            if (!br.getGuildId().equals(broadcastInvite.getGuildId())) {
                broadcastInvite.setInviteStatus(TWO_STRING);
                broadcastInvite.setInviteNotes(String.format(INVITE_MESS_0, broadcastInvite.getUserId()));
                broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                return ParamUtiles.getParam(STRING_500, String.format(INVITE_MESS_0, broadcastInvite.getUserId()));
            }

            //向日志表添加数据
            broadcastInviteMapper.insertLog(br);
            //更该日子记录表
            broadcastInvite.setInviteStatus(ZERO_STRING);
            broadcastInvite.setInviteNotes(null);
            broadcastInvite.setAckTime(null);
            i = ResultUtiles.resultNumber(broadcastInviteMapper.update(broadcastInvite, new UpdateWrapper<BroadcastInvite>().lambda()
                    .set(BroadcastInvite::getInviteNotes, null)
                    .eq(BroadcastInvite::getInviteId, br.getInviteId())), UPDATE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return ParamUtiles.getParam(ONE_STRING, "");
    }

    /**
     * 修改主播邀约记录
     *
     * @param broadcastInvite 主播邀约记录
     * @return 结果
     */
    @Override
    public int updateBroadcastInvite(BroadcastInvite broadcastInvite) {
        return broadcastInviteMapper.updateBroadcastInvite(broadcastInvite);
    }

    /**
     * 批量删除主播邀约记录
     *
     * @param inviteIds 需要删除的主播邀约记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastInviteByInviteIds(Long[] inviteIds, Long guildId) {
        return broadcastInviteMapper.deleteBroadcastInviteByInviteIds(inviteIds, guildId);
    }

    /**
     * 删除主播邀约记录信息
     *
     * @param inviteId 主播邀约记录主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastInviteByInviteId(Long inviteId) {
        return broadcastInviteMapper.deleteBroadcastInviteByInviteId(inviteId);
    }

    /**
     * 主播确认邀请
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public int ackInviteStatus(BroadcastInvite br) {
        if (ZERO_STRING.equals(br.getInviteStatus())) new BaseException(INVITE_MESS_2);
        BroadcastInvite broadcastInvite = null;
        int i = 0;
        try {
            //主播拒绝邀请
            if (THREE_STRING.equals(br.getInviteStatus())) {
                br.setInviteNotes(INVITE_MESS_3);
                return ResultUtiles.resultNumber(broadcastInviteMapper.updateById(br), UPDATE);
            }
            ;
            broadcastInvite = broadcastInviteMapper.selectBroadcastInviteByInviteId(br.getInviteId(), null);
            //往公会成员表添加主播
            BroadcastMember broadcastMember = new BroadcastMember();
            BeanUtils.copyProperties(broadcastInvite, broadcastMember);
            broadcastMember.setCreateTime(LocalDateTime.now());
            ResultUtiles.resultNumber(broadcastMemberService.insertBroadcastMember(broadcastMember), INSERT);
            //修改状态
            broadcastInvite.setInviteStatus(ONE_STRING);
            broadcastInvite.setAckTime(LocalDateTime.now());
            i = ResultUtiles.resultNumber(broadcastInviteMapper.updateById(broadcastInvite), UPDATE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 查看邀约主播的公会列表
     */

    public List<BroadcastInvite> findByUserId(BroadcastInvite broadcastInvite) {
        return broadcastInviteMapper.findByUserId(broadcastInvite);
    }

    /**
     * createTime（拒绝）加入
     */
    @Transactional
    public int decision(BroadcastInvite broadcastInvite) {
        Long userid = SecurityUtils.getUserId();
        //判断是否已加入公会
        BroadcastMember broadcastMember = broadcastMemberService.checkByUserId(userid);
        //判断是否同意
        BroadcastInvite br = broadcastInviteMapper.selectById(broadcastInvite.getInviteId());
        int i = 0;
        try {
            if (TWO_STRING.equals(broadcastInvite.getInviteStatus()) || broadcastMember != null) {
                //拒绝写入数据到日志表
                broadcastInvite.setInviteNotes(broadcastMember == null ? INVITE_MESS_5 : String.format(INVITE_MESS_0, userid));
                broadcastInvite.setInviteStatus(TWO_STRING);
                broadcastInvite.setInviteId(br.getInviteId());
                if (!ZERO_STRING.equals(br.getInviteStatus())) broadcastInviteMapper.insertLog(br);
                //修改状态
                return ResultUtiles.resultNumber(broadcastInviteMapper.updateById(broadcastInvite), UPDATE);
            }
            BroadcastMember bm = new BroadcastMember();
            bm.setUserId(SecurityUtils.getUserId());
            bm.setGuildId(br.getGuildId());
            bm.setAnchorType(br.getAnchorType());
            bm.setInviteExclusive(br.getInviteExclusive());

            //写入数据到成员表
            ResultUtiles.resultNumber(broadcastMemberService.insertBroadcastMember(bm), INSERT);
            //写入数据到日志表
            br.setInviteStatus(ONE_STRING);
            br.setInviteId(br.getInviteId());
            br.setInviteNotes(INVITE_MESS_7);
            ResultUtiles.resultNumber(broadcastInviteMapper.insertLog(br), INSERT);
            //将其他邀请写入日志
            broadcastInviteMapper.insertLogByUserId(userid,
                    String.format(INVITE_MESS_0, userid), broadcastInvite.getInviteId());
            i = ResultUtiles.resultNumber(broadcastInviteMapper.deleteUserId(userid), DELETE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        //删除当前申请表
        return i;
    }

    /**
     * 同意（拒绝）申请
     */
    @Transactional
    public int examineApply(BroadcastInvite broadcastInvite) {
        Long userid = broadcastInvite.getUserId();
        //判断是否已加入公会
        BroadcastMember broadcastMember = broadcastMemberService.checkByUserId(userid);
        //判断是否同意
        BroadcastInvite br = broadcastInviteMapper.selectById(broadcastInvite.getInviteId());
        int i = 0;
        try {
            if (FIVE_STRING.equals(broadcastInvite.getInviteStatus()) || broadcastMember != null) {
                //拒绝写入数据到日志表
                broadcastInvite.setInviteNotes(broadcastMember == null ? broadcastInvite.getInviteNotes() == null ? INVITE_MESS_9 : broadcastInvite.getInviteNotes() : String.format(INVITE_MESS_0, userid));
                broadcastInvite.setInviteStatus(FIVE_STRING);
                broadcastInvite.setInviteId(br.getInviteId());
                if (!THREE_STRING.equals(br.getInviteStatus())) broadcastInviteMapper.insertLog(br);
                //修改状态
                return ResultUtiles.resultNumber(broadcastInviteMapper.updateById(broadcastInvite), UPDATE);
            }
            BroadcastMember bm = new BroadcastMember();
            bm.setUserId(broadcastInvite.getUserId());
            bm.setGuildId(br.getGuildId());
            bm.setAnchorType(br.getAnchorType());
            bm.setInviteExclusive(br.getInviteExclusive());
            //写入数据到成员表
            ResultUtiles.resultNumber(broadcastMemberService.insertBroadcastMember(bm), INSERT);
            //写入数据到日志表
            br.setInviteStatus(FOUR_STRING);
            br.setInviteId(br.getInviteId());
            br.setInviteNotes(INVITE_MESS_7);
            br.setAckTime(LocalDateTime.now());
            ResultUtiles.resultNumber(broadcastInviteMapper.insertLog(br), INSERT);
            //将其他邀请写入日志
            broadcastInviteMapper.insertLogByUserId(userid,
                    String.format(INVITE_MESS_0, userid), broadcastInvite.getInviteId());
            i = ResultUtiles.resultNumber(broadcastInviteMapper.deleteUserId(userid), DELETE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        //删除当前申请表
        return i;
    }

    ;

    /**
     * 申请公会
     */
    @Transactional
    public Map<String, Object> applyGuild(Long guildId) {
        int i = 0;
        try {
            Long userId = SecurityUtils.getUserId();
            BroadcastInvite broadcastInvite = new BroadcastInvite();
            broadcastInvite.setGuildId(guildId);
            broadcastInvite.setCreateTime(LocalDateTime.now());
            broadcastInvite.setUpdateTime(LocalDateTime.now());
            broadcastInvite.setUserId(userId);
            broadcastInvite.setCreateBy(userId);
            //默认非独家
            broadcastInvite.setInviteExclusive(ZERO_STRING);
            //默认公会交友主播
            broadcastInvite.setAnchorType(ZERO_STRING);

            //判断用户是否加入公会/已申请加入
            int checkJoin = broadcastInviteMapper.checkInfo(guildId, userId);
            if (checkJoin != ZERO) {
                return ParamUtiles.getParam(STRING_500, CheckJoinEnum.getName(checkJoin));
            }
            //判断申请唯一性
            LambdaQueryWrapper<BroadcastInvite> lambda = new LambdaQueryWrapper<>();
            lambda.eq(BroadcastInvite::getUserId, broadcastInvite.getUserId());
            lambda.eq(BroadcastInvite::getGuildId, broadcastInvite.getGuildId());
            BroadcastInvite br = broadcastInviteMapper.selectOne(lambda);
            //判断用户是否实名认证
            boolean b = sysUserInformationService.selectRealAuth(userId);
            if (!b) {
                //拒绝写入数据到日志表
                broadcastInvite.setInviteNotes(INVITE_MESS_8);
                broadcastInvite.setInviteStatus(FIVE_STRING);
                //写入日志
                if (br == null) {
                    broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                    return ParamUtiles.getParam(STRING_500, INVITE_MESS_10);
                }
                if (!ZERO_STRING.equals(br.getInviteStatus())) broadcastInviteMapper.insertLog(br);
                //修改状态
                broadcastInviteMapper.updateById(broadcastInvite);
                return ParamUtiles.getParam(STRING_500, INVITE_MESS_8);

            }
            //修改状态为申请
            broadcastInvite.setInviteStatus(THREE_STRING);
            //创建申请数据
            if (br == null) {
                i = broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                return ParamUtiles.getParam(ONE_STRING, "");
            }
            //判断用户是否已签约其他公司
            if (!br.getGuildId().equals(broadcastInvite.getGuildId())) {
                broadcastInvite.setInviteStatus(TWO_STRING);
                broadcastInvite.setInviteNotes(String.format(INVITE_MESS_0, broadcastInvite.getUserId()));
                broadcastInviteMapper.insertBroadcastInvite(broadcastInvite);
                return ParamUtiles.getParam(STRING_500, INVITE_MESS_11);
            }

            //向日志表添加数据
            broadcastInviteMapper.insertLog(br);
            //更该日志记录表
            broadcastInvite.setInviteStatus(THREE_STRING);
            broadcastInvite.setInviteNotes(null);
            broadcastInvite.setAckTime(null);
            i = ResultUtiles.resultNumber(broadcastInviteMapper.update(broadcastInvite, new UpdateWrapper<BroadcastInvite>().lambda()
                    .set(BroadcastInvite::getInviteNotes, null)
                    .eq(BroadcastInvite::getInviteId, br.getInviteId())), UPDATE);
        } catch (BaseException e) {
            e.printStackTrace();
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return ParamUtiles.getParam(ONE_STRING, "");
    }

}
