package com.feitu.app.service.impl;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.app.domain.FeituFriend;
import com.feitu.app.app.mapper.FeituFriendMapper;
import com.feitu.app.domain.FeituUserLogOff;
import com.feitu.app.mapper.FeituUserLogOffMapper;
import com.feitu.app.service.IFeituUserLogOffService;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.feitu.broadcast.mapper.BroadcastGuildMapper;
import com.feitu.broadcast.mapper.BroadcastInviteMapper;
import com.feitu.broadcast.mapper.BroadcastRoleArrangeMapper;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.service.ISysUserService;
import com.feitu.system.service.SysBackConnectAppService;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户个人信息Service业务层处理
 *
 * @author feitu
 * @date 2024-01-15
 */
@Service
public class FeituUserLogOffServiceImpl extends ServiceImpl<FeituUserLogOffMapper, FeituUserLogOff> implements IFeituUserLogOffService {

    @Autowired
    private SysBackConnectAppService sysBackConnectAppService;

    @Autowired
    private AppTokenService appTokenService;

    @Autowired
    private ISysUserService iSysUserService;

    //申请公会
    @Autowired
    private BroadcastInviteMapper broadcastInviteMapper;

    //公会长处理
    @Autowired
    private BroadcastGuildMapper broadcastGuildMapper;

    //房间管理
    @Autowired
    private BroadcastRoleArrangeMapper broadcastRoleArrangeMapper;

    //好友
    @Autowired
    private FeituFriendMapper feituFriendMapper;

    //个人信息
    @Autowired
    private SysUserInformationService sysUserInformationService;

    /**
     * 查询注销用户
     *
     * @param id 用户个人信息主键
     * @return 用户个人信息
     */
    @Override
    public FeituUserLogOff selectFeituUserById(Long id) {
        return this.baseMapper.selectFeituUserById(id);
    }

    /**
     * 查询注销用户
     *
     * @param feituUser 用户个人信息
     * @return 用户个人信息
     */
    @Override
    public List<FeituUserLogOff> selectFeituUserList(FeituUserLogOff feituUser) {
        return this.baseMapper.selectFeituUserList(feituUser);
    }


    /**
     * 审核注销
     *
     * @param status 状态
     * @param userId 用户id
     * @return 结果
     */
    @Override
    @Transactional
    public int updateFeituUser(String status, Long userId) {
        //判断参数异常
        if (CharSequenceUtil.isEmpty(status)) {
            throw new BaseException("参数异常！");
        }

        //处理
        switch (status) {
            case "0": //拒绝审核
                break;
            case "1": //审核通过
                //删除用户id
                removeUserBack(userId);
                sysBackConnectAppService.removeTrends(userId);
                sysBackConnectAppService.removeComment(userId);
                sysBackConnectAppService.removeRepliy(userId);
                break;
            default: //异常参数
                throw new BaseException("参数异常！");
        }

        //TODO：收益判断

        return this.baseMapper.updateFeituUser(status, userId);

    }

    /**
     * @param userId app用户id
     * @Date 2024/1/15 17:22
     * @Author Predator
     * @Description 删除后台用户
     **/
    @Async
    protected void removeUserBack(Long userId) {
        //查询关联用户
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppService.getOne(new LambdaQueryWrapper<SysBackConnectApp>()
                .eq(SysBackConnectApp::getUserAppId, userId));

        //公会长注销公会 处理 判断
        if (ObjectUtil.isNotEmpty(sysBackConnectApp)) {
            //注销app用户后同时维护注销 back关联app表
            sysBackConnectAppService.removeById(sysBackConnectApp.getId());

            //逻辑删除后台用户
            iSysUserService.removeById(sysBackConnectApp.getUserId());

            BroadcastGuild broadcastGuild = broadcastGuildMapper.checkbyUserId(userId);
            //判断用户公会创建 注销处理
            if (ObjectUtil.isNotEmpty(broadcastGuild)) {
                //审核中  未通过  的删除
                if ("2".equals(broadcastGuild.getGuildType()) || "3".equals(broadcastGuild.getGuildType())) {
                    //（逻辑删除）删除公会
                    broadcastGuildMapper.deleteById(broadcastGuild.getGuildId());
                } else {
                    throw new BaseException("用户存在审核中/运营中公会未处理！");
                }
            }

        }

        //删除正在申请的公会
        broadcastInviteMapper.deleteUserId(userId);

        //删除账号所在房间管理
        broadcastRoleArrangeMapper.delete(new LambdaQueryWrapper<BroadcastRoleArrange>()
                .eq(BroadcastRoleArrange::getUserId, userId));

        //用户好友管理
        deleteFriend(userId);

        //删除token  注销
        appTokenService.delLoginUser(SecurityUtils.getLoginUser().getToken(), userId);
    }

    /**
     * @param userId app用户id
     * @Date 2024/1/15 18:28
     * @Author Predator
     * @Description 删除用户好友数据
     **/
    protected void deleteFriend(Long userId) {
        //获取并删除 自己关注的人
        List<FeituFriend> feituFriends = feituFriendMapper
                .selectList(new LambdaQueryWrapper<FeituFriend>().eq(FeituFriend::getUserId, userId));

        if (ObjectUtil.isNotEmpty(feituFriends)) {

            List<Long> friends = feituFriends.stream().map(FeituFriend::getFriendId).collect(Collectors.toList());

            sysUserInformationService.update(new LambdaUpdateWrapper<SysUserInformation>()
                    .setSql("fans = fans -1").in(SysUserInformation::getId, friends));

            //删除个人好友信息数据
            sysUserInformationService.update(new LambdaUpdateWrapper<SysUserInformation>()
                    .eq(SysUserInformation::getId,userId).set(SysUserInformation::getFans,0));

            //删除好有关系表数据
            feituFriendMapper.delete(new LambdaQueryWrapper<FeituFriend>().eq(FeituFriend::getUserId, userId));
        }

        //获取并删除 关注自己的人
        List<FeituFriend> feituUserIds = feituFriendMapper
                .selectList(new LambdaQueryWrapper<FeituFriend>().eq(FeituFriend::getFriendId, userId));

        if (ObjectUtil.isNotEmpty(feituUserIds)) {

            List<Long> userIds = feituUserIds.stream().map(FeituFriend::getUserId).collect(Collectors.toList());

            sysUserInformationService.update(new LambdaUpdateWrapper<SysUserInformation>()
                    .setSql("care = care -1").in(SysUserInformation::getId, userIds));

            //删除个人好友信息数据
            sysUserInformationService.update(new LambdaUpdateWrapper<SysUserInformation>()
                    .eq(SysUserInformation::getId,userId).set(SysUserInformation::getCare,0));

            //删除好有关系表数据
            feituFriendMapper.delete(new LambdaQueryWrapper<FeituFriend>().eq(FeituFriend::getFriendId, userId));
        }

    }



}
