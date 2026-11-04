package com.feitu.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.core.domain.entity.SysUserApp;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8
 * \* Time: 14:45
 * \* Description:
 * \
 */
public interface FeituSysUserAppMapper extends BaseMapper<SysUserApp> {
    /**
     * 根据条件分页查询用户列表
     *
     * @param SysUserApp 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUserApp> selectUserList(SysUserApp SysUserApp);

    /**
     * 根据条件分页查询已配用户角色列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUserApp> selectAllocatedList(SysUserApp sysUserApp);

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUserApp> selectUnallocatedList(SysUserApp sysUserApp);

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    public SysUserApp selectUserByUserName(String userName);

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    public SysUserApp selectUserById(Long userId);

    /**
     * 新增用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int insertUser(SysUserApp sysUserApp);

    /**
     * 修改用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int updateUser(SysUserApp sysUserApp);

    /**
     * 修改用户头像
     *
     * @param userName 用户名
     * @param avatar 头像地址
     * @return 结果
     */
    public int updateUserAvatar(@Param("userName") String userName, @Param("avatar") String avatar);

    /**
     * 重置用户密码
     *
     * @param userName 用户名
     * @param password 密码
     * @return 结果
     */
    public int resetUserPwd(@Param("userName") String userName, @Param("password") String password);

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteUserById(Long userId);

    /**
     * 批量删除用户信息
     *
     * @param userIds 需要删除的用户ID
     * @return 结果
     */
    public int deleteUserByIds(Long[] userIds);

    /**
     * 校验用户名称是否唯一
     *
     * @param userName 用户名称
     * @return 结果
     */
    public SysUserApp checkUserNameUnique(String userName);

    /**
     * 校验手机号码是否唯一
     *
     * @param phonenumber 手机号码
     * @return 结果
     */
    public SysUserApp checkPhoneUnique(String phonenumber);

    /**
     * 校验email是否唯一
     *
     * @param email 用户邮箱
     * @return 结果
     */
    public SysUserApp checkEmailUnique(String email);

    /**
     * 导入用户数据
     *
     * @param username 用户手机号
     * @return 结果
     */
    public Long selectUserIdByUserName(String username);

    /**
     * 根据用户UnionId查询用户ID
     *
     * @param unionId 用户手机号
     * @return 结果
     */
    public Long selectUserIdByUnionId(String unionId);


    /**
     * 查询用户状态
     *
     * @param userId 用户信息
     * @return 结果
     */
    int selectUserStatus(Long userId);

    /**
     *  根据id修改用户状态
     * @param reportedUserId id
     * @param processingResults 状态
     * @return
     */
    int updateUserStatus(@Param("reportedUserId") Long reportedUserId,
                         @Param("processingResults") String processingResults);


    /***
     *	\* @return java.util.List<java.lang.Long>
     *  \* @Date 2023/12/13 17:26
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取所有人id
     **/
    List<Long> listId();

    /***
     *	\* @param phoneNumber 手机号
     *	\* @param code 验证码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    boolean updatePhoneNumber(@Param("userId") Long userId,
                              @Param("phoneNumber") String phoneNumber);
}
