package com.feitu.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.entity.SysUserApp;

import java.util.List;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 14:42
 * \* Description:
 * \
 */
public interface FeituSysUserAppService extends IService<SysUserApp> {

    /**
     * 根据条件分页查询用户列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    public List<SysUserApp> selectUserList(SysUserApp sysUserApp);

    /**
     * 根据条件分页查询已分配用户角色列表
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
     * 根据用户ID查询用户所属角色组
     *
     * @param userName 用户名
     * @return 结果
     */
    public String selectUserRoleGroup(String userName);

    /**
     * 根据用户ID查询用户所属岗位组
     *
     * @param userName 用户名
     * @return 结果
     */
    public String selectUserPostGroup(String userName);

    /**
     * 校验用户名称是否唯一
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public boolean checkUserNameUnique(SysUserApp sysUserApp);

    /**
     * 根据用户手机号查询 是否是唯一账号
     * @param username
     * @return
     */
    boolean checkUserNameUnique(String username);

    /**
     * 校验手机号码是否唯一
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public boolean checkPhoneUnique(SysUserApp sysUserApp);

    /**
     * 校验email是否唯一
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public boolean checkEmailUnique(SysUserApp sysUserApp);

    /**
     * 校验用户是否允许操作
     *
     * @param sysUserApp 用户信息
     */
    public void checkUserAllowed(SysUserApp sysUserApp);

    /**
     * 校验用户是否有数据权限
     *
     * @param userId 用户id
     */
    public void checkUserDataScope(Long userId);

    /**
     * 新增用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int insertUser(SysUserApp sysUserApp);

    /**
     * 注册用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public boolean registerUser(SysUserApp sysUserApp);

    /**
     * 修改用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int updateUser(SysUserApp sysUserApp);

    /**
     * 修改用户密码
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public  int updateUserPassword(SysUserApp sysUserApp);

    /**
     * 用户授权角色
     *
     * @param userId 用户ID
     * @param roleIds 角色组
     */
    public void insertUserAuth(Long userId, Long[] roleIds);

    /**
     * 查询用户状态
     *
     * @param userId 用户信息
     * @return 结果
     */
    public boolean selectUserStatus(Long userId);
    /**
     * 修改用户状态
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int updateUserStatus(SysUserApp sysUserApp);

    /**
     *  根据id修改用户状态
     * @param reportedUserId id
     * @param processingResults 状态
     * @return
     */
    public int updateUserStatus(Long reportedUserId, String processingResults);

    /**
     * 修改用户基本信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int updateUserProfile(SysUserApp sysUserApp);

    /**
     * 修改用户头像
     *
     * @param userName 用户名
     * @param avatar 头像地址
     * @return 结果
     */
    public boolean updateUserAvatar(String userName, String avatar);


    /**
     * 重置用户密码
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    public int resetPwd(SysUserApp sysUserApp);

    /**
     * 重置用户密码
     *
     * @param userName 用户名
     * @param password 密码
     * @return 结果
     */
    public int resetUserPwd(String userName, String password);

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
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importUser(List<SysUserApp> userList, Boolean isUpdateSupport, String operName);


    /**
     * 根据username手机号查询ID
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

    /***
     *	\* @param phoneNumber 手机号
     *	\* @param code 验证码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    boolean updatePhoneNumber(Long userId, String phoneNumber);
}
