package com.feitu.app.app.service;

import com.feitu.app.app.domain.FeituFriend;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.common.core.domain.entity.SysUserInformation;

import java.util.List;

/**
* @author 淼宇
* @description 针对表【feitu_friend(用户关注表)】的数据库操作Service
* @createDate 2023-10-25 14:05:54
*/
public interface FeituFriendService extends IService<FeituFriend> {

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己关注的人
     **/
    List<SysUserInformation> getOthers();

    /***
     *  \* @param  userId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据UserId获取他关注的人
     **/
    List<SysUserInformation> getOthers(Long userId);

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注自己的人
     **/
    List<SysUserInformationDto> getOneself();

    /***
     *  \* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注id的人
     **/
    List<SysUserInformation> getOneself(Long friendId);

    /***
     *	\* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:21
     *  \* @Author Predator
     *  \* @Description
     *  \*  关注其他人
     **/
    boolean care(Long friendId);

    /**
     * \* @return com.feitu.common.core.domain.AjaxResult
     * \* @Date 2023/10/26 11:30
     * \* @Author Predator
     * \* @Description
     * \*  获取互关好友数据
     **/
    List<SysUserInformation> MutualAttention();

    /***
     *	\* @param friendId 用户id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/25 16:48
     *  \* @Author Predator
     *  \* @Description
     *  \* 删除粉丝
     **/
    boolean delFans(Long friendId);

    /**
     *  查询是否是好友
     * @param userId 自己id
     * @param friendId 好友id
     * @return 0没有 1关注
     */
    int information(Long userId, Long friendId);


    /***
     *	\* @param friendId 好友id
     *	\* @return boolean
     *  \* @Date 2023/11/28 15:40
     *  \* @Author Predator
     *  \* @Description
     *  \*  删除好友
     **/
    boolean DelMutualAttention(Long friendId);
}
