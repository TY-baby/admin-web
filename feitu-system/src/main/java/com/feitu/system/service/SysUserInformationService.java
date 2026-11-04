package com.feitu.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.enums.RealAuthStatus;
import com.feitu.system.domain.vo.InformationMQ;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
* @author 淼宇
* @description 针对表【sys_user_information(用户个人信息表)】的数据库操作Service
* @createDate 2023-10-24 14:49:23
*/
public interface SysUserInformationService extends IService<SysUserInformation> {

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    List<SysUserInformation> getListById(Long[] ids);

    /***
     *	\* @param userId 用户ID
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:33
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加关注 +1
     **/
    public boolean incrCare(Long userId,Long friendId);

    /***
     *	\* @param userId 用户ID
     *  \* @param friendId 关注人id
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:33
     *  \* @Author Predator
     *  \* @Description
     *  \*  取消关注 -1 对方粉丝数-1
     **/
    public boolean decrCare(Long userId , Long friendId);

    /***
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加财富值
     **/
    public boolean increaseWealthValue(Long userId,Long value);

    /***
     *	\* @param userId 增加魅力值的userid
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加魅力值
     **/
    public boolean increaseCharmValue(Long userId, Long value);

    /***
     *	\* @param select id或者电话号码
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/10/31 11:24
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id或者电话号码查询个人基本信息
     **/
    public SysUser getInformation(String select);

    /***
     *	\* @return boolean
     *  \* @Date 2023/11/1 17:18
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册用户统计数量
     **/
    boolean increaseUserStatistics();

    /***
     *	\* @param   userId 用户id
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/11/2 15:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据用户id查询头像，性别,昵称
     *  \*  根据用户id查询头像，性别,昵称,年龄
     **/
    public SysUserInformation getInformationAXNByID(Long userId);

    /**
     * 查询用户认证状态
     * @param userId 用户id
     * @param name 姓名
     * @return  返回判断状态枚举
     */
    public RealAuthStatus selectRealAuthenticationStatus(Long userId, String name);

    /***
     *	\* @param informationMQ 审核后修改个人信息
     *  \* @Date 2023/11/18 11:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  mq审核后修改个人信息
     **/
    boolean mqUpdateById(InformationMQ informationMQ);

    /***
     *	\* @param sysUserInformation 修改信息
     *	\* @return boolean
     *  \* @Date 2023/11/18 20:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  app修改可以修改的个人信息
     **/
    boolean updatePersonalInformation(SysUserInformation sysUserInformation);

    /***
     *	\* @param id 修改id
     *	\* @param dressUp 个人装扮json
     *	\* @return boolean
     *  \* @Date 2023/11/22 16:11
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改个人装扮信息
     **/
    boolean updateDressUp(SysUserInformation sysUserInformation);

    /***
     *	\* @param id 查询人id
     *	\* @return boolean
     *  \* @Date 2023/11/24 18:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id查询 是否 实名认证 true认证， false认证
     **/
    boolean selectRealAuth(Long id);

    /**
     * @param userId 用户id
     * @return boolean
     * @Date 2023/12/26 14:41
     * @Author Predator
     * @Description 查询用户认证信息
     **/
    Map<String, String> selectRealAuthInfo(Long userId);

    /***
     *	\* @param sysUserInformation 人工审核后个人信息的数据
     *	\* @return boolean
     *  \* @Date 2023/11/25 15:37
     *  \* @Author Predator
     *  \* @Description
     *  \* 人工审核后个人信息的数据更新存储
     **/
    boolean updateArtificialExamine(SysUserInformation sysUserInformation);

    /***
     *	\* @param realAuthId 身份证数据id
     *	\* @return boolean
     *  \* @Date 2023/12/9 15:58
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证身份证是已经绑定到最大上限
     **/
    boolean getCheckRealAuth(Long realAuthId);

    /**
     * @param userId 用户id
     * @param nickName 昵称
     * @return boolean
     * @Date 2024/1/6 15:41
     * @Author Predator
     * @Description 判断昵称是否存在
     **/
    boolean existNickName(Long userId,String nickName);
}
