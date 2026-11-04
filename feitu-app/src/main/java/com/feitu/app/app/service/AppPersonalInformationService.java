package com.feitu.app.app.service;

import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.app.domain.dto.RoomByIdsList;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.common.core.domain.entity.SysUserInformation;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/10/26
 * \* Time: 16:41
 * \* Description:
 * \ app获取个人信息
 */
public interface AppPersonalInformationService {
    /***
     *	\* @param userId 用户id
     *	\* @return SysUserInformationDto
     *  \* @Date 2023/10/26 16:08
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取指定用户信息
     **/
    SysUserInformationDto getInformation(Long userId);

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    List<RoomByIdsList> getListById(Long[] ids);

    /***
     *	\* @param sysUserInformation 个人信息
     *	\* @return boolean
     *  \* @Date 2023/10/26 16:59
     *  \* @Author Predator
     *  \* @Description
     *  \* 修改个人信息
     **/
    Long updatePersonalInformation(SysUserInformationDto sysUserInformationDto);

    /***
     *	\* @param imgs 删除相册地址
     *	\* @return boolean
     *  \* @Date 2023/10/26 17:03
     *  \* @Author Predator
     *  \* @Description
     *  \*
     **/
    boolean deleteAlbum(String imgs);


    /***
     *	\* @return com.feitu.app.domain.dto.SysUserInformationDto
     *  \* @Date 2023/11/4 10:04
     *  \* @Author Predator
     *  \* @Description
     *  \*  刷新个人信息
     **/
    SysUserInformationDto refreshInformation();

    /***
     *	\* @param phoneNumber 手机号
     *	\* @return java.lang.String
     *  \* @Date 2023/12/18 11:25
     *  \* @Author Predator
     *  \* @Description
     *  \* 校验手机号
     **/
    String verifyAndModifyMobilePhone(String phoneNumber);

    /***
     *	\* @param modifyMobilePhoneDto 参数对象
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    boolean updatePhoneNumber(ModifyMobilePhoneDto modifyMobilePhoneDto);
}
