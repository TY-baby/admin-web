package com.feitu.app.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.app.domain.FeituFriend;
import com.feitu.app.app.mapper.FeituFriendMapper;
import com.feitu.app.app.service.FeituFriendService;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.app.utils.AppRefreshTokenUtils;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 淼宇
 * @description 针对表【feitu_friend(用户关注表)】的数据库操作Service实现
 * @createDate 2023-10-25 14:05:54
 */
@Service
public class FeituFriendServiceImpl extends ServiceImpl<FeituFriendMapper, FeituFriend>
        implements FeituFriendService {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private AppRefreshTokenUtils appRefreshTokenUtils;


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己关注的人
     **/
    @Override
    public List<SysUserInformation> getOthers() {
        List<Long> othersByUserId = getOthersByUserId(SecurityUtils.getUserId());
        return ObjectUtils.isEmpty(othersByUserId) ? null :
                sysUserInformationService.listByIds(othersByUserId);
    }

    /***
     *  \* @param  userId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据UserId获取他关注的人
     **/
    @Override
    public List<SysUserInformation> getOthers(Long userId) {
        List<Long> othersByUserId = getOthersByUserId(userId);
        return ObjectUtils.isEmpty(othersByUserId) ? null :
                sysUserInformationService.listByIds(othersByUserId);
    }


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注自己的人
     **/
    @Override
    public List<SysUserInformationDto> getOneself() {
        Long userId = SecurityUtils.getUserId();
        List<Long> oneselfByFriendId = getOneselfByFriendId(userId);

        if (ObjectUtils.isEmpty(oneselfByFriendId)) {
            return null;
        }
        List<SysUserInformation> sysUserInformations = sysUserInformationService.listByIds(oneselfByFriendId);
        List<Long> othersByUserId = getOthersByUserId(userId);

        return sysUserInformations.stream().map(s -> {
            SysUserInformationDto sysUserInformationDto = new SysUserInformationDto();
            BeanUtils.copyProperties(s, sysUserInformationDto, SysUserInformationDto.class);
            if(othersByUserId.contains(s.getId())){
                sysUserInformationDto.setFriendStatus(1);
            }else {
                sysUserInformationDto.setFriendStatus(0);
            }
            return sysUserInformationDto;
        }).collect(Collectors.toList());
    }

    /***
     *  \* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取其他id关注他的人
     **/
    @Override
    public List<SysUserInformation> getOneself(Long friendId) {
        List<Long> oneselfByFriendId = getOneselfByFriendId(friendId);
        return ObjectUtils.isEmpty(oneselfByFriendId) ? null :
                sysUserInformationService.listByIds(oneselfByFriendId);
    }

    /***
     *	\* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:21
     *  \* @Author Predator
     *  \* @Description
     *  \*  关注其他人
     **/
    @Override
    @Transactional
    public boolean care(Long friendId) {
        //获取用户id
        Long userId = SecurityUtils.getUserId();
        //判断不能关注自己
        if (ObjectUtils.nullSafeEquals(userId, friendId)) {
            throw new BaseException("不能关注自己！");
        }

        //排除不存在的数据
        if (ObjectUtils.isEmpty(sysUserInformationService.getById(friendId))) {
            throw new BaseException("对方状态异常！");
        }

        //查询是否存在逻辑删除的数据
        FeituFriend result = this.baseMapper.existUserId(userId, friendId);

        boolean bool;
        //查询是否已经关注
        if (ObjectUtils.isEmpty(result)) {
            this.baseMapper.insertBy(userId, friendId);
            //个人关注+1 对方粉丝+1
            bool = sysUserInformationService.incrCare(userId, friendId);
        } else { //判断是否存在被逻辑删除的重复关注
            Integer delFlag = result.getDelFlag();
            if (1 == delFlag) { //存在逻辑删除数据，添加数据
                //个人关注+1 对方粉丝+1
                sysUserInformationService.incrCare(userId, friendId);
            } else { //已经存在关注关系，则就是取关操作
                //个人关注-1 对方粉丝-1
                sysUserInformationService.decrCare(userId, friendId);
            }
            //数据状态
            bool = this.baseMapper.updateStatus(result.getId(), delFlag);
        }

        //刷新token操作
        if (bool) {
            appRefreshTokenUtils.refreshToken(userId);
            return true;
        }
        return false;
    }


    /***
     *	\* @param friendId 用户id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/25 16:48
     *  \* @Author Predator
     *  \* @Description
     *  \* 删除粉丝
     **/
    @Override
    @Transactional
    public boolean delFans(Long friendId) {
        Long userId = SecurityUtils.getUserId();
        //逻辑删除好友表中数据
        if (baseMapper.delete(new LambdaQueryWrapper<FeituFriend>()
                .eq(FeituFriend::getUserId, friendId)
                .eq(FeituFriend::getFriendId, userId)) > 0 &&
                //修改用户好友统计数据
                sysUserInformationService.decrCare(friendId, userId)) {

            //刷新token
            appRefreshTokenUtils.refreshToken(userId);
            return true;

        }
        return false;
    }

    /**
     * \* @return com.feitu.common.core.domain.AjaxResult
     * \* @Date 2023/10/26 11:30
     * \* @Author Predator
     * \* @Description
     * \*  获取互关好友数据
     **/
    @Override
    public List<SysUserInformation> MutualAttention() {
        List<Long> result = baseMapper.MutualAttention(SecurityUtils.getUserId());
        return ObjectUtils.isEmpty(result) ? null : sysUserInformationService.listByIds(result);
    }


    /**
     * 查询是否是好友
     *
     * @param userId   自己id
     * @param friendId 好友id
     * @return 0没有 1关注
     */
    @Override
    public int information(Long userId, Long friendId) {
        return ObjectUtils.isEmpty(baseMapper.selectOne(new LambdaQueryWrapper<FeituFriend>()
                .eq(FeituFriend::getUserId, userId)
                .eq(FeituFriend::getFriendId, friendId))) ? 0 : 1;
    }

    /***
     *	\* @param friendId 好友id
     *	\* @return boolean
     *  \* @Date 2023/11/28 15:40
     *  \* @Author Predator
     *  \* @Description
     *  \*  删除好友
     **/
    @Override
    @Transactional
    public boolean DelMutualAttention(Long friendId) {
        Long userId = SecurityUtils.getUserId();
        if (baseMapper.DelMutualAttention(userId, friendId)) {

            sysUserInformationService.decrCare(userId, friendId);
            sysUserInformationService.decrCare(friendId, userId);

            //刷新token
            appRefreshTokenUtils.refreshToken(userId);
            return true;
        }
        return false;
    }


    /***
     *	\* @param userId user_id
     *	\* @return java.util.List<java.lang.Long>
     *  \* @Date 2023/10/26 11:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据userid获取自己关注的人
     **/
    public List<Long> getOthersByUserId(Long userId) {
        return this.baseMapper.selectList(new LambdaQueryWrapper<FeituFriend>()
                        .eq(FeituFriend::getUserId, userId)).
                stream().map(FeituFriend::getFriendId).collect(Collectors.toList());
    }

    /***
     *  \* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注id的人
     **/
    public List<Long> getOneselfByFriendId(Long friendId) {
        return this.baseMapper.selectList(new LambdaQueryWrapper<FeituFriend>()
                        .eq(FeituFriend::getFriendId, friendId)).
                stream().map(FeituFriend::getUserId).collect(Collectors.toList());
    }

}




