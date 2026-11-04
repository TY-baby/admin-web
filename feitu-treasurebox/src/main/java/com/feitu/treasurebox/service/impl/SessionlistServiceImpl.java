package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.mapper.SysBackConnectAppMapper;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.treasurebox.domain.RecipientVO;
import com.feitu.treasurebox.domain.SessionListDTO;
import com.feitu.treasurebox.domain.Sessionlist;
import com.feitu.treasurebox.domain.SysNocticeVO;
import com.feitu.treasurebox.mapper.SessionlistMapper;
import com.feitu.treasurebox.service.ISessionlistService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * 会话列表Service业务层处理
 *
 * @author feitu
 * @date 2023-12-19
 */
@Service
@Slf4j
public class SessionlistServiceImpl extends ServiceImpl<SessionlistMapper, Sessionlist> implements ISessionlistService {
    @Autowired
    private SessionlistMapper sessionlistMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    @Autowired
    private SysBackConnectAppMapper sysBackConnectAppMapper;
    @Autowired
    private SysUserInformationService sysUserInformationService;

    /**
     * 查询会话列表
     *
     * @param id 会话列表主键
     * @return 会话列表
     */
    @Override
    public Sessionlist selectSessionlistById(Long id) {
        return sessionlistMapper.selectSessionlistById(id);
    }

    /**
     * 查询会话列表列表
     *
     * @param sessionlist 会话列表
     * @return 会话列表
     */
    @Override
    public List<Sessionlist> selectSessionlistList(Sessionlist sessionlist) {
        return sessionlistMapper.selectSessionlistList(sessionlist);
    }

    /**
     * 新增会话列表
     *
     * @param sessionlist 会话列表
     * @return 结果
     */
    @Override
    public int insertSessionlist(Sessionlist sessionlist) {
        return sessionlistMapper.insertSessionlist(sessionlist);
    }

    /**
     * 修改会话列表
     *
     * @param sessionlist 会话列表
     * @return 结果
     */
    @Override
    public int updateSessionlist(Sessionlist sessionlist) {
        return sessionlistMapper.updateSessionlist(sessionlist);
    }

    /**
     * 批量删除会话列表
     *
     * @param ids 需要删除的会话列表主键
     * @return 结果
     */
    @Override
    public int deleteSessionlistByIds(Long[] ids) {
        return sessionlistMapper.deleteSessionlistByIds(ids);
    }

    /**
     * 删除会话列表信息
     *
     * @param id 会话列表主键
     * @return 结果
     */
    @Override
    public int deleteSessionlistById(Long id) {
        return sessionlistMapper.deleteSessionlistById(id);
    }

    /**
     * 查询当期用户所有会话
     *
     * @param userId 当前用户
     * @return 会话框信息
     */
    @Override
    public List<RecipientVO> getAllSessionList(Long userId) {
        List<Sessionlist> allSessionList = sessionlistMapper.getAllSessionList(userId);
        List<RecipientVO> recipientVOS = new ArrayList<>();
        SysNocticeVO nocticeVO = sessionlistMapper.selectNoticeByTime();
        RecipientVO vo = new RecipientVO();
        vo.setNickName(nocticeVO.getSysUser().getNickName());
        vo.setMessage(nocticeVO.getNoticeContent().replaceAll("<[^>]*>", ""));
        vo.setStamp(nocticeVO.getUpdateTime().getTime());
        vo.setRecipientPortrait(nocticeVO.getSysUser().getAvatar());
        vo.setIsment(1);
        recipientVOS.add(vo);
        if (CollectionUtils.isEmpty(allSessionList)) {
            return recipientVOS;
        }
        SysUserInformation userInformation = sysUserInformationMapper.selectOne(new QueryWrapper<SysUserInformation>().eq("id", userId));
        List<Long> recipientIds = allSessionList.stream().map(Sessionlist::getRecipientId).collect(toList());
        List<SysUserInformation> recipients = sysUserInformationService.listByIds(recipientIds);
        Map<Long, SysUserInformation> recipientMap = recipients.stream().collect(Collectors.toMap(SysUserInformation::getId, Function.identity(), (k1, k2) -> k1));
        for (Sessionlist sessionlist : allSessionList) {
            SysUserInformation selectRecipientId = recipientMap.get(sessionlist.getRecipientId());
            if(Objects.isNull(selectRecipientId)) continue;
            RecipientVO recipientVO = new RecipientVO();
            recipientVO.setType(sessionlist.getType());
            recipientVO.setRecipientId(String.valueOf(sessionlist.getRecipientId()));
            recipientVO.setRecipientPortrait(selectRecipientId.getAvatar());
            recipientVO.setConversationId(sessionlist.getConversationId());
            recipientVO.setStamp(sessionlist.getSaveTime().getTime());
            recipientVO.setUnreadMessageCount(sessionlist.getUnreadMessageCount());
            recipientVO.setMessage(sessionlist.getMessage());
            recipientVO.setNickName(selectRecipientId.getNickName());
            recipientVO.setUserPortrait(userInformation.getAvatar());
            recipientVOS.add(recipientVO);
        }
        return recipientVOS;

    }

    /**
     * 查询当期用户系统消息会话
     *
     * @param userId 当前用户
     * @return 会话框信息
     */
    @Override
    public List<RecipientVO> getSysSessionList(Long userId) {
        RestAssert.nonNull(userId, "发送人不能为空!");
        List<RecipientVO> recipientVOS = new ArrayList<>();
        SysNocticeVO nocticeVO = sessionlistMapper.selectNoticeByTime();
        RecipientVO vo = new RecipientVO();
        vo.setNickName(nocticeVO.getSysUser().getNickName());
        vo.setMessage(nocticeVO.getNoticeContent().replaceAll("<[^>]*>", ""));
        vo.setStamp(nocticeVO.getUpdateTime().getTime());
        vo.setRecipientPortrait(nocticeVO.getSysUser().getAvatar());
        vo.setIsment(1);
        recipientVOS.add(vo);
        return recipientVOS;
    }

    /**
     * 查询当期用户好友消息会话
     *
     * @param userId 当前用户
     * @return 会话框信息
     */
    @Override
    public List<RecipientVO> getFriendSessionList(Long userId) {
        RestAssert.nonNull(userId, "发送人不能为空!");
        List<Sessionlist> friendSessionList = baseMapper.getFriendSessionList(userId);
        return generateVO(userId, friendSessionList);
    }

    /**
     * 查询当期陌生人所有会话
     *
     * @param userId 当前用户
     * @return 会话框信息
     */
    @Override
    public List<RecipientVO> getStrangerSessionList(Long userId) {
        RestAssert.nonNull(userId, "发送人不能为空!");
        List<Sessionlist> strangerSessionList = baseMapper.getStrangerSessionList(userId);
        return generateVO(userId, strangerSessionList);
    }

    /**
     * 构建会话框公共方法
     *
     * @param userId       发送者id
     * @param sessionlists 会话s
     * @return 会话框信息
     * @see com.feitu.treasurebox.service.impl.SessionlistServiceImpl#getStrangerSessionList(Long userId)
     * @see com.feitu.treasurebox.service.impl.SessionlistServiceImpl#getFriendSessionList(Long userId)
     */
    private List<RecipientVO> generateVO(Long userId, List<Sessionlist> sessionlists) {
        if (CollectionUtils.isEmpty(sessionlists)) {
            return Collections.emptyList();
        }
        List<Long> recipientIds = sessionlists.stream().map(Sessionlist::getRecipientId).collect(toList());
        List<SysUserInformation> recipients = sysUserInformationService.listByIds(recipientIds);
        Map<Long, SysUserInformation> recipientMap = recipients.stream().collect(Collectors.toMap(SysUserInformation::getId, Function.identity(), (k1, k2) -> k1));
        SysUserInformation user = sysUserInformationService.getById(userId);
        return sessionlists.stream().map(m -> {
            RecipientVO vo = new RecipientVO();
            SysUserInformation recipient = recipientMap.get(m.getRecipientId());
            BeanUtils.copyProperties(m, vo, RecipientVO.class);
            vo.setRecipientId(String.valueOf(m.getRecipientId()));
            vo.setRecipientPortrait(recipient.getAvatar());
            vo.setNickName(recipient.getNickName());
            vo.setUserPortrait(user.getAvatar());
            vo.setStamp(m.getSaveTime().getTime());
            return vo;
        }).collect(toList());
    }

    /**
     * 发送者删除聊天记录
     *
     * @return
     */
    @Override
    public int deRecipientlUser(String conversationId) {
        Sessionlist sessionlist = sessionlistMapper.selectByConversationId(conversationId);
        sessionlist.setUserDel(1);
        sessionlist.setUnreadMessageCount(0L);
        return sessionlistMapper.updateSessionlist(sessionlist);
    }

    /**
     * 发送消息保存至会话列表
     *
     * @param dto:conversationId：会话id userId：发送人id
     *                                recipientId：接收人id
     *                                message：消息
     *                                type：类型：0礼物，1图片，2文本
     * @return
     */
    @Override
    public RecipientVO saveInSessionList(SessionListDTO dto) {
        Sessionlist sessionSend = new Sessionlist();
        Sessionlist sessionRecipient = new Sessionlist();
        RecipientVO recipientVO = new RecipientVO();
        Long userId2 = Long.valueOf(dto.getUserId());
        Long recipientId2 = Long.valueOf(dto.getRecipientId());
        String userId = dto.getUserId();
        String recipientId = dto.getRecipientId();
        String RecipientConversationId = recipientId + userId;
        SysUserInformation selectUserId = sysUserInformationMapper.selectOne(new QueryWrapper<SysUserInformation>().eq("id", userId2));
        SysUserInformation selectRecipientId = sysUserInformationMapper.selectOne(new QueryWrapper<SysUserInformation>().eq("id", recipientId2));
        Sessionlist sessionExample = sessionlistMapper.selectByUserIdAndRecipientId(userId2, recipientId2);
        Sessionlist sessionrecipientIdExample = sessionlistMapper.selectByConversationId(RecipientConversationId);
        if (sessionlistMapper.selectByUserIdAndRecipientId(Long.valueOf(dto.getUserId()), Long.valueOf(dto.getRecipientId())) != null) {
            sessionExample.setUserDel(0);
            sessionrecipientIdExample.setUserDel(0);
            sessionExample.setMessage(dto.getMessage());
            sessionrecipientIdExample.setMessage(dto.getMessage());
            sessionExample.setSaveTime(new Date());
            sessionrecipientIdExample.setSaveTime(new Date());
            Long recipientMessageCount = sessionrecipientIdExample.getUnreadMessageCount();
            sessionrecipientIdExample.setUnreadMessageCount(++recipientMessageCount);
            sessionExample.setType(dto.getType());
            sessionrecipientIdExample.setType(dto.getType());
            sessionlistMapper.updateSessionlist(sessionExample);
            sessionlistMapper.updateSessionlist(sessionrecipientIdExample);
            recipientVO.setRecipientId(dto.getRecipientId());
            recipientVO.setConversationId(dto.getConversationId());
            return recipientVO;
        } else {
            // 发送者构建
            sessionSend.setType(dto.getType());
            sessionSend.setMessage(dto.getMessage());
            sessionSend.setUserId(Long.valueOf(dto.getUserId()));
            sessionSend.setRecipientId(Long.valueOf(dto.getRecipientId()));
            sessionSend.setConversationId(dto.getConversationId());
//            SysUserInformation user = sysUserInformationMapper.selectOne(new QueryWrapper<SysUserInformation>().eq("id", userId2));
//            sessionSend.setUserPortrait(selectUserId.getAvatar());
//            sessionSend.setRecipientPortrait(selectRecipientId.getAvatar());
//            sessionSend.setConversationName(selectRecipientId.getNickName());
            sessionSend.setUserDel(0);
            sessionSend.setRecipientDel(0);
            sessionSend.setSaveTime(new Date());
            sessionSend.setUnreadMessageCount(0l);
            sessionSend.setRecipientMessageCount(0l);
            sessionlistMapper.insertSessionlist(sessionSend);
            // 接收者作为发送者构建(接收者作为发送者构建时，发送id和接收id是反过来的)
//            String userId = dto.getUserId();
//            String recipientId = dto.getRecipientId();
//            String RecipientConversationId = recipientId + userId;
            sessionRecipient.setConversationId(RecipientConversationId);
            sessionRecipient.setSaveTime(new Date());
            sessionRecipient.setRecipientId(Long.valueOf(dto.getUserId()));
            sessionRecipient.setUserId(Long.valueOf(dto.getRecipientId()));
            sessionRecipient.setMessage(dto.getMessage());
//            sessionRecipient.setUserPortrait(selectRecipientId.getAvatar());
//            sessionRecipient.setRecipientPortrait(selectUserId.getAvatar());
//            sessionRecipient.setConversationName(selectUserId.getNickName());
            sessionRecipient.setUserDel(0);
            sessionRecipient.setRecipientDel(0);
            sessionRecipient.setType(dto.getType());
            sessionRecipient.setUnreadMessageCount(1l);
            sessionRecipient.setRecipientMessageCount(0l);
            sessionlistMapper.insertSessionlist(sessionRecipient);
//            recipientVO.setRecipientPortrait(dto.getRecipientPortrait());
            recipientVO.setRecipientId(dto.getRecipientId());
            recipientVO.setConversationId(dto.getConversationId());
            return recipientVO;
        }
    }

    /**
     * 清除未读计数器
     *
     * @return
     */
    @Override
    public int clearUnreadMessageCount(String conversationId) {
        Sessionlist sessionlist = sessionlistMapper.selectByConversationId(conversationId);
        if (sessionlist == null) {
            return 0;
        } else {
            sessionlist.setUnreadMessageCount(0l);
            return sessionlistMapper.updateSessionlist(sessionlist);
        }
    }

    /**
     * 删除全部
     *
     * @param userId
     * @return
     */
    @Override
    public int clearAllMessage(String userId) {
        Long newUserId = Long.valueOf(userId);
        List<Sessionlist> sessionlists = sessionlistMapper.selelctAllByUserId(newUserId);
        for (Sessionlist sessionlist : sessionlists) {
            sessionlist.setUserDel(1);
            sessionlist.setUnreadMessageCount(0L);
            sessionlistMapper.updateSessionlist(sessionlist);
        }
        return 0;
    }

    /**
     * 根据用户名模糊查询
     *
     * @param nickName
     * @return
     */
    @Override
    public List<RecipientVO> getUserByNickName(String nickName) {
        List<SysUserInformation> sysUserInformations = sessionlistMapper.getUseByNickName(nickName);
        Long loginUserId = SecurityUtils.getUserId();
//        Long loginUserId = 613911l;
        // 查询维护表中的user中的客服真实id
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppMapper.selectOne(new LambdaQueryWrapper<SysBackConnectApp>().eq(SysBackConnectApp::getUserId, loginUserId));
        // 通过真实id查询用户信息表中的当前用户的信息
        SysUserInformation loginUser = sysUserInformationMapper.selectOne(new LambdaQueryWrapper<SysUserInformation>().eq(SysUserInformation::getId, sysBackConnectApp.getUserAppId()));
        RecipientVO recipientVO = new RecipientVO();
        List<RecipientVO> vos = new ArrayList<>();
        for (SysUserInformation information : sysUserInformations) {
            String id = information.getId().toString();
            String conversationId = loginUser.getId().toString() + id;
            Sessionlist sessionlist = sessionlistMapper.selectByConversationId(conversationId);
            if (sessionlist != null) {
                recipientVO.setConversationId(conversationId);
                recipientVO.setNickName(information.getNickName());
                recipientVO.setRecipientPortrait(information.getAvatar());
                recipientVO.setType(sessionlist.getType());
                recipientVO.setMessage(sessionlist.getMessage());
                recipientVO.setRecipientId(id);
                recipientVO.setUserPortrait(loginUser.getAvatar());
                recipientVO.setStamp(sessionlist.getSaveTime().getTime());
                recipientVO.setIsment(0);
                recipientVO.setUnreadMessageCount(sessionlist.getUnreadMessageCount());
                vos.add(recipientVO);
            }
        }
        return vos;
    }

    /**
     * 全部已读
     *
     * @param userId 用户id
     * @return 是否成功
     */
    @Override
    public boolean readAll(Long userId) {
        RestAssert.nonNull(userId, "用户id不能为空");
        super.update(Wrappers.<Sessionlist>lambdaUpdate().eq(Sessionlist::getUserId, userId).set(Sessionlist::getUnreadMessageCount, 0L));
        return true;
    }
}
