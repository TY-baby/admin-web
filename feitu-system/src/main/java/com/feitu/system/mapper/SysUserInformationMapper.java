package com.feitu.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.system.domain.vo.InformationMQ;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @author 淼宇
 * @description 针对表【sys_user_information(用户个人信息表)】的数据库操作Mapper
 * @createDate 2023-10-24 14:49:23
 * @Entity generator.domain.SysUserInformation
 */
public interface SysUserInformationMapper extends BaseMapper<SysUserInformation> {

    /***
     *	\* @param userId 用户ID
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:33
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加关注 +1
     **/
    boolean incrCare(Long userId);

    /***
     *	\* @param friendId 关注人ID
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:42
     *  \* @Author Predator
     *  \* @Description
     *  \*  对关注人的粉丝数+1
     **/
    boolean incrFans(Long friendId);

    /***
     *	\* @param userId 用户ID
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:45
     *  \* @Author Predator
     *  \* @Description
     *  \* 取消关注 关注数-1
     **/
    boolean decrCare(Long userId);


    /***
     *	\* @param friendId 关注人ID
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:42
     *  \* @Author Predator
     *  \* @Description
     *  \*  对关注人的粉丝数-1
     **/
    boolean decrFans(Long userId);


    /***
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加魅力值值
     **/
    boolean increaseWealthValue(SysUserInformation sysUserInformation);

    /***
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加财富值
     **/
    boolean increaseCharmValue(SysUserInformation sysUserInformation);


    /**
     * 根据id查询个人 id 号码 和 昵称
     *
     * @param select 用户id
     * @return SysUser 查询个人 id 号码 和 昵称
     */
    SysUser selectId(String select);

    /**
     * 根据号码查询个人 id 号码 和 昵称
     *
     * @param select 手机号码
     * @return SysUser 个人 id 号码 和 昵称
     */
    SysUser selectPhoneNumber(String select);


    /***
     *	\* @param key key
     *	\* @param description 描述
     *	\* @return boolean
     *  \* @Date 2023/11/13 10:51
     *  \* @Author Predator
     *  \* @Description
     *  \* 插入注册用户统计
     **/
    boolean insertIncreaseUserStatistics(@Param("crux") String crux,
                                         @Param("description") String description);

    /***
     *	\* @return boolean
     *  \* @Date 2023/11/1 17:18
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册用户统计数量
     **/
    boolean updateIncreaseUserStatistics(String key);

    /***
     *	\* @param   userId 用户id
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/11/2 15:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据用户id查询头像，性别,昵称
     **/
    SysUserInformation getInformationAXNByID(Long userId);

    /**
     * 查询用户认证状态
     *
     * @param userId 用户id
     * @return real_authentication_id, real_authentication_status字段认证信息
     */
    SysUserInformation selectRealAuthenticationStatus(Long userId);

    /**
     * 查询用户姓名
     *
     * @param realAuthenticationId id
     * @return 姓名
     */
    String selectRealAuthName(Long realAuthenticationId);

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
     *  \*  修改个人信息
     **/
    boolean updatePersonalInformation(SysUserInformation sysUserInformation);

    /***
     *	\* @param id 修改id
     *	\* @param dressUp 个人装扮json
     *	\* @return boolean
     *  \* @Date 2023/11/22 16:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 修改个人装扮信息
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
    Integer selectRealAuth(Long id);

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
     *	\* @param userid 用户id
     *	\* @return java.lang.String
     *  \* @Date 2023/12/21 18:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id查询用户昵称
     **/
    String findNickName(Long userid);

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    List<SysUserInformation> getListByIds(List<Long> list);

    /***
     *	\* @param realAuthId 身份证数据id
     *	\* @return List<Long> 用户id
     *  \* @Date 2023/12/9 15:58
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证身份证是已经绑定到最大上限
     **/
    List<Long> getCheckRealAuth(Long realAuthId);


    /**
     * @param userId 用户id
     * @return boolean
     * @Date 2023/12/26 14:41
     * @Author Predator
     * @Description 查询用户认证信息
     **/
    @MapKey("user_id")
    Map<String,Map<String,String>> selectRealAuthInfo(Long userId);

    /**
     * @param nickName 昵称
     * @return boolean
     * @Date 2024/1/6 15:41
     * @Author Predator
     * @Description 判断昵称是否存在 ture 存在  false 不存在
     **/
    Long existNickName(@Param("userId") Long userId,
                       @Param("nickName") String nickName);
}




