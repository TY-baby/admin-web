package com.feitu.app.utils.userinformation;

import cn.hutool.core.util.RandomUtil;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.utils.SnowFlakeUtil;

/**
 * \* @author: Predator
 * \* Date: 2023/11/23 19:49
 * \* Description:
 * \ 用户注册和第一次登录时 => 构建用户信息表
 */
public class InitializationInformationUtils {

    /***
     *	\* @param username 手机号码
     *	\* @return com.feitu.common.core.domain.entity.SysUserApp
     *  \* @Date 2023/11/23 19:51
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据手机号码构建信息
     **/
    public static SysUserApp getSysUserApp(String username) {
        SysUserApp sysUserApp = new SysUserApp();
        SysUserInformation sysUserInformation = new SysUserInformation();
        sysUserApp.setSysUserInformation(sysUserInformation);

        //TODO: 生成邀请二维码
//        Long invitationIsPoliteId;
        //判断随机生成邀请码是否已经存在并循环创建查询
//        while (!ObjectUtils.isEmpty(
//                invitationIsPoliteService.getById(
//                        invitationIsPoliteId = InvitationIdUtils.getRandom()))) ;

        //TODO: 邀请二维码占定
//        InvitationIsPolite invitationIsPolite = new InvitationIsPolite();
//        invitationIsPolite.setId(invitationIsPoliteId);
        //根据邀请码生成二维码

//        invitationIsPolite.setUrl(Constants.HTTP + "IP:80/images/username.jpg");
//        invitationIsPoliteService.save(invitationIsPolite);
//
//        sysUserInformation.setInvitationIsPoliteId(invitationIsPoliteId.toString());

        //添加用户手机号信息
        sysUserApp.setUserName(username);
        sysUserApp.setPhonenumber(username);
        //获取id
        Long id = snowFlakeId();
        sysUserApp.setUserId(id);
        //添加随机昵称
        sysUserInformation.setNickName("兔子" + getRandom(id));
        //添加默认 头像
//        sysUserInformation.setAvatar(AvatarUtils.defaultAvatar());
        //个人信息id添加
        sysUserInformation.setId(id);

        return sysUserApp;
    }

    /**
     * @param userId 用户id
     * @return java.lang.Long
     * @Date 2024/2/21 11:06
     * @Author Predator
     * @Description 随机四位数取userID的个数
     **/
    private static String getRandom(Long userId) {
        StringBuilder stringBuilder = new StringBuilder();
        String s = userId.toString();
        for (int i = 0; i < 6; i++) {
            stringBuilder.append(s.charAt(RandomUtil.randomInt(0, 9)));
        }
        return stringBuilder.toString();
    }

    /***
     *	\* @return java.lang.Long
     *  \* @Date 2023/12/11 14:19
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取用户id  排除开头id为0的情况
     **/
    private static Long snowFlakeId() {
        //雪花生成id，到倒置取9位
        String reverse = new StringBuilder(String.valueOf(SnowFlakeUtil.getSnowFlakeId())).reverse().substring(0, 9);
        //对比Ascll码值   0 字符（48）
        if (48 == reverse.charAt(0)) {
            reverse = new StringBuilder(String.valueOf(SnowFlakeUtil.getSnowFlakeId())).reverse().substring(0, 9);
        }

        return Long.parseLong(reverse);
    }
}
