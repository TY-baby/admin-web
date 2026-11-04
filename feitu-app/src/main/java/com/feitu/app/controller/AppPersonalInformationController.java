package com.feitu.app.controller;

import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.app.service.AppPersonalInformationService;
import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.app.domain.dto.RoomByIdsList;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/17 11:36
 * \* Description:
 * \  app个人信息
 */
@Api(tags = "app个人信息")
@RestController
@RequestMapping("/feitu/personal")
public class AppPersonalInformationController extends BaseController {

    @Autowired
    private AppPersonalInformationService appPersonalInformationService;


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/17 11:37
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取个人信息
     **/
    @ApiOperation("获取个人信息")
    @GetMapping("/achieve")
    public AjaxResult getPersonalInformation() {
        clearPage();
        SysUserInformationDto sysUserInformationDto = appPersonalInformationService.getInformation(null);
        return ObjectUtils.isEmpty(sysUserInformationDto) ? error(MessageUtils.message("app.information.error"))
                : success(sysUserInformationDto);
    }


    /***
     *	\* @param  userId 其他人的id
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/25 17:05
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取其他人的个人信息
     **/
    @GetMapping("/other")
    public AjaxResult getOtherInformation(Long userId) {
        clearPage();
        SysUserInformationDto sysUserInformationDto = appPersonalInformationService.getInformation(userId);
        return ObjectUtils.isEmpty(sysUserInformationDto) ? error(MessageUtils.message("app.information.error"))
                : success(sysUserInformationDto);
    }

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    @GetMapping("/listById")
    public AjaxResult getListById(Long[] ids) {
        List<RoomByIdsList> roomByIdsLists = appPersonalInformationService.getListById(ids);
        return ObjectUtils.isEmpty(roomByIdsLists) ? error(MessageUtils.message("app.information.error"))
                : success(roomByIdsLists);
    }


    /***
     *	\* @param SysUserInformation 修改的个人信息
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/23 13:05
     *  \* @Author Predator
     *  \* @Description
     *  \* 修改用户个人信息
     **/
    @ApiOperation(value = "修改用户个人信息")
    @ApiImplicitParam(name = "sysUserInformationDto", value = "对象", required = true, dataType = "SysUserInformationDto", dataTypeClass = SysUserInformationDto.class)
    @PostMapping("/modify")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult updatePersonalInformation(@RequestBody SysUserInformationDto sysUserInformationDto) {
        return ObjectUtil.isNotEmpty(appPersonalInformationService.updatePersonalInformation(sysUserInformationDto))
                ? success(MessageUtils.message("app.information.update.success"))
                : error(MessageUtils.message("app.information.update.error"));
    }


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/23 13:05
     *  \* @Author Predator
     *  \* @Description
     *  \* 删除相册图片
     **/
    @PostMapping("/modify/delete")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult deleteAlbum(String imgs) {
        boolean result = appPersonalInformationService.deleteAlbum(imgs);
        return result ? success(MessageUtils.message("app.album.update.success"))
                : error(MessageUtils.message("app.album.update.error"));
    }

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/4 10:02
     *  \* @Author Predator
     *  \* @Description
     *  \*  刷新个人信息
     **/
    @PostMapping("/refresh")
    public AjaxResult refreshInformation() {
        SysUserInformationDto sysUserInformationDto = appPersonalInformationService.refreshInformation();
        return ObjectUtils.isEmpty(sysUserInformationDto) ? error(MessageUtils.message("app.information.refresh.error"))
                : success(sysUserInformationDto);
    }


    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/11 13:49
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取自己手机号
     **/
    @GetMapping("/getPhoneNumber")
    public AjaxResult getPhoneNumber() {
        return success().
                put("phoneNumber", DesensitizedUtil.fixedPhone(SecurityUtils.getUsername()));
    }

    /**
     * \* @param  phoneNumber 校验手机号
     * \* @return com.feitu.common.core.domain.AjaxResult
     * \* @Date 2023/12/18 11:22
     * \* @Author Predator
     * \* @Description
     * \*  校验手机号
     **/
    @PostMapping("/verifyAndModifyMobilePhone")
    public AjaxResult verifyAndModifyMobilePhone(String phoneNumber) {
        String uuid = appPersonalInformationService.verifyAndModifyMobilePhone(phoneNumber);
        return StringUtils.isNotEmpty(uuid) ? success().put("uuid", uuid) : error("请正确输入原手机号！");
    }

    /***
     *	\* @param modifyMobilePhoneDto 修改对象
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    @PostMapping("/updatePhoneNumber")
    public AjaxResult updatePhoneNumber(ModifyMobilePhoneDto modifyMobilePhoneDto) {
        return appPersonalInformationService.updatePhoneNumber(modifyMobilePhoneDto) ? success() : error();
    }

}

