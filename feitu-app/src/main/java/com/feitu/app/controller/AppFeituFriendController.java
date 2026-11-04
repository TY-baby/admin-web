package com.feitu.app.controller;

import com.feitu.app.app.service.FeituFriendService;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.MessageUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/25 14:10
 * \* Description:
 * \ 关注好友接口 获取关系详情接口
 */
@RestController
@RequestMapping("/feitu/friend")
@Api(tags = "关注")
public class AppFeituFriendController extends BaseController {

    @Autowired
    private FeituFriendService feituFriendService;

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己关注的人
     **/
    @Log(title = "获取自己关注的人", businessType = BusinessType.OTHER)
    @GetMapping("/getOthers")
    @ApiOperation("获取自己关注的人")
    public AjaxResult getOthers() {
        List<SysUserInformation> others = feituFriendService.getOthers();
        return ObjectUtils.isEmpty(others) ? error(MessageUtils.message("app.friend.not.exists"))
                : success(others);
    }

    /***
     *  \* @param  userId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据UserId获取他关注的人
     **/
    @Log(title = "根据UserId获取他关注的人", businessType = BusinessType.OTHER)
    @ApiOperation("根据UserId获取他关注的人")
    @ApiImplicitParam(name = "userId",value = "获取id关注的人",dataType="Long",required = true)
    @GetMapping("/item/getOthers")
    public AjaxResult getOthers(Long userId) {
        List<SysUserInformation> others = feituFriendService.getOthers(userId);
        return ObjectUtils.isEmpty(others) ? error(MessageUtils.message("app.friend.not.exists"))
                : success(others);
    }


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注自己的人
     **/
    @Log(title = "获取关注自己的人", businessType = BusinessType.OTHER)
    @ApiOperation("获取关注自己的人")
    @GetMapping("getOneself")
    public AjaxResult getOneself() {
        List<SysUserInformationDto> others = feituFriendService.getOneself();
        return ObjectUtils.isEmpty(others) ? error(MessageUtils.message("app.fans.not.exists"))
                : success(others);
    }

    /***
     *  \* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:12
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取关注id的人
     **/
    @Log(title = "获取关注id的人", businessType = BusinessType.OTHER)
    @ApiOperation("获取关注id的人")
    @ApiImplicitParam(name = "friendId",value = "获取关注id的人",dataType="Long",required = true)
    @GetMapping("/item/getOneself")
    public AjaxResult getOneself(Long friendId) {
        List<SysUserInformation> others = feituFriendService.getOneself(friendId);
        return ObjectUtils.isEmpty(others) ? error(MessageUtils.message("app.fans.not.exists"))
                : success(others);
    }

    /***
     *	\* @param  friendId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 14:21
     *  \* @Author Predator
     *  \* @Description
     *  \*  关注其他人
     **/
    @Log(title = "关注/取消关注其他人", businessType = BusinessType.OTHER)
    @ApiOperation("关注/取消关注")
    @ApiImplicitParam(name = "friendId",value = "关注or取消关注人id",dataType="Long",required = true)
    @PostMapping("/care")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult care(Long friendId) {
        return feituFriendService.care(friendId) ? success()
                : error(MessageUtils.message("app.care.error"));
    }


    /***
     *	\* @param friendId 用户id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/25 16:48
     *  \* @Author Predator
     *  \* @Description
     *  \* 删除粉丝
     **/
    @Log(title = "删除粉丝", businessType = BusinessType.OTHER)
    @ApiOperation("删除粉丝")
    @ApiImplicitParam(name = "friendId",value = "删除关注我的id",dataType="String",required = true)
    @PostMapping("/delFans")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult delFans(String friendId) {
        return feituFriendService.delFans(Long.valueOf(friendId)) ? success()
                : error(MessageUtils.message("app.not.del.fans"));
    }

    /**
     * \* @return com.feitu.common.core.domain.AjaxResult
     * \* @Date 2023/10/26 11:30
     * \* @Author Predator
     * \* @Description
     * \*  获取互关好友数据
     **/
    @Log(title = "获取互关好友数据", businessType = BusinessType.OTHER)
    @ApiOperation("获取互关好友数据")
    @GetMapping("/MutualAttention")
    public AjaxResult MutualAttention() {
        List<SysUserInformation> others = feituFriendService.MutualAttention();
        return ObjectUtils.isEmpty(others) ? error(MessageUtils.message("app.not.friend"))
                : success(others);
    }


    /***
     *	\* @param friendId 好友id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/28 15:38
     *  \* @Author Predator
     *  \* @Description
     *  \*  删除好友
     **/
    @Log(title = "删除好友长度", businessType = BusinessType.OTHER)
    @ApiOperation("删除好友")
    @ApiImplicitParam(name = "friendId",value = "删除好友",dataType="String",required = true)
    @PostMapping("/DelMutualAttention")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult DelMutualAttention(String friendId) {
        return feituFriendService.DelMutualAttention(Long.valueOf(friendId)) ? success()
                :error(MessageUtils.message("app.not.del.friend"));
    }


}
