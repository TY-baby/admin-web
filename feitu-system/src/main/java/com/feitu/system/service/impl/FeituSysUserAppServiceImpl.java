package com.feitu.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.annotation.DataScope;
import com.feitu.common.constant.UserConstants;
import com.feitu.common.core.domain.entity.SysRole;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.exception.ServiceException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.bean.BeanValidators;
import com.feitu.common.utils.spring.SpringUtils;
import com.feitu.system.domain.SysPost;
import com.feitu.system.domain.SysUserPost;
import com.feitu.system.domain.SysUserRole;
import com.feitu.system.mapper.*;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.validation.Validator;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/8 14:44
 * \* Description:
 * \ App端UserService层
 */
@Service
public class FeituSysUserAppServiceImpl extends ServiceImpl<FeituSysUserAppMapper, SysUserApp>
        implements FeituSysUserAppService {

    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    @Autowired
    private SysRoleMapper roleMapper;

    @Autowired
    private SysPostMapper postMapper;

    @Autowired
    private SysUserRoleMapper userRoleMapper;

    @Autowired
    private SysUserPostMapper userPostMapper;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    protected Validator validator;

    /**
     * 根据条件分页查询用户列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUserApp> selectUserList(SysUserApp sysUserApp) {

        return baseMapper.selectUserList(sysUserApp);
    }

    /**
     * 根据条件分页查询已分配用户角色列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUserApp> selectAllocatedList(SysUserApp sysUserApp) {
        return baseMapper.selectAllocatedList(sysUserApp);
    }

    /**
     * 根据条件分页查询未分配用户角色列表
     *
     * @param sysUserApp 用户信息
     * @return 用户信息集合信息
     */
    @Override
    @DataScope(deptAlias = "d", userAlias = "u")
    public List<SysUserApp> selectUnallocatedList(SysUserApp sysUserApp) {
        return baseMapper.selectUnallocatedList(sysUserApp);
    }

    /**
     * 通过用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象信息
     */
    @Override
    public SysUserApp selectUserByUserName(String userName) {
        return baseMapper.selectUserByUserName(userName);
    }

    /**
     * 通过用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象信息
     */
    @Override
    public SysUserApp selectUserById(Long userId) {
        return baseMapper.selectUserById(userId);
    }

    /**
     * 查询用户所属角色组
     *
     * @param userName 用户名
     * @return 结果
     */
    @Override
    public String selectUserRoleGroup(String userName) {
        List<SysRole> list = roleMapper.selectRolesByUserName(userName);
        if (CollectionUtils.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysRole::getRoleName).collect(Collectors.joining(","));
    }

    /**
     * 查询用户所属岗位组
     *
     * @param userName 用户名
     * @return 结果
     */
    @Override
    public String selectUserPostGroup(String userName) {
        List<SysPost> list = postMapper.selectPostsByUserName(userName);
        if (CollectionUtils.isEmpty(list)) {
            return StringUtils.EMPTY;
        }
        return list.stream().map(SysPost::getPostName).collect(Collectors.joining(","));
    }

    /**
     * 校验用户名称是否唯一
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    public boolean checkUserNameUnique(SysUserApp sysUserApp) {
        Long userId = StringUtils.isNull(sysUserApp.getUserId()) ? -1L : sysUserApp.getUserId();
        SysUserApp info = baseMapper.checkUserNameUnique(sysUserApp.getUserName());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 根据用户手机号查询 是否是唯一账号
     * @param username
     * @return
     */
    @Override
    public boolean checkUserNameUnique(String username) {
        SysUserApp info = baseMapper.checkUserNameUnique(username);
        if (StringUtils.isNull(info)) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }


    /**
     * 校验手机号码是否唯一
     *
     * @param sysUserApp 用户信息
     * @return
     */
    @Override
    public boolean checkPhoneUnique(SysUserApp sysUserApp) {
        Long userId = StringUtils.isNull(sysUserApp.getUserId()) ? -1L : sysUserApp.getUserId();
        SysUserApp info = baseMapper.checkPhoneUnique(sysUserApp.getPhonenumber());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验email是否唯一
     *
     * @param sysUserApp 用户信息
     * @return
     */
    @Override
    public boolean checkEmailUnique(SysUserApp sysUserApp) {
        Long userId = StringUtils.isNull(sysUserApp.getUserId()) ? -1L : sysUserApp.getUserId();
        SysUserApp info = baseMapper.checkEmailUnique(sysUserApp.getEmail());
        if (StringUtils.isNotNull(info) && info.getUserId().longValue() != userId.longValue()) {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    /**
     * 校验用户是否允许操作
     *
     * @param sysUserApp 用户信息
     */
    @Override
    public void checkUserAllowed(SysUserApp sysUserApp) {
        if (StringUtils.isNotNull(sysUserApp.getUserId()) && sysUserApp.isAdmin()) {
            throw new ServiceException("不允许操作超级管理员用户");
        }
    }

    /**
     * 校验用户是否有数据权限
     *
     * @param userId 用户id
     */
    @Override
    public void checkUserDataScope(Long userId) {
        if (!SysUserApp.isAdmin(SecurityUtils.getUserId())) {
            SysUserApp sysUserApp = new SysUserApp();
            sysUserApp.setUserId(userId);
            List<SysUserApp> users = SpringUtils.getAopProxy(this).selectUserList(sysUserApp);
            if (StringUtils.isEmpty(users)) {
                throw new ServiceException("没有权限访问用户数据！");
            }
        }
    }

    /**
     * 新增保存用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    @Transactional
    public int insertUser(SysUserApp sysUserApp) {
        // 新增用户信息
        int rows = baseMapper.insertUser(sysUserApp);
        // 新增用户岗位关联
        insertUserPost(sysUserApp);
        // 新增用户与角色管理
        insertUserRole(sysUserApp);
        return rows;
    }

    /**
     * 注册用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    public boolean registerUser(SysUserApp sysUserApp) {
        return baseMapper.insertUser(sysUserApp) > 0;
//        if (baseMapper.insertUser(sysUserApp) > 0) {
//
//            SysUserApp SysUserApp = baseMapper.selectUserByUserName(sysUserApp.getUserName());
//            //添加用户权限
//            SysUserRole sysUserRole = new SysUserRole();
//            sysUserRole.setUserId(SysUserApp.getUserId());
//            sysUserRole.setRoleId(2L);//默认普通角色
//
//            return userRoleMapper.createUserRole(sysUserRole) > 0;
//        }
//
//        return false;
    }

    /**
     * 修改保存用户信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateUser(SysUserApp sysUserApp) {
        Long userId = sysUserApp.getUserId();
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 新增用户与角色管理
        insertUserRole(sysUserApp);
        // 删除用户与岗位关联
        userPostMapper.deleteUserPostByUserId(userId);
        // 新增用户与岗位管理
        insertUserPost(sysUserApp);
        return baseMapper.updateUser(sysUserApp);
    }

    @Override
    public int updateUserPassword(SysUserApp sysUserApp) {
        return baseMapper.updateUser(sysUserApp);
    }

    /**
     * 用户授权角色
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    @Override
    @Transactional
    public void insertUserAuth(Long userId, Long[] roleIds) {
        userRoleMapper.deleteUserRoleByUserId(userId);
        insertUserRole(userId, roleIds);
    }


    /**
     * 查询用户状态是否正常
     *
     * @param userId 用户信息
     * @return 结果 ture正常
     */
    @Override
    public boolean selectUserStatus(Long userId) {
        return baseMapper.selectUserStatus(userId) == 0;
    }

    /**
     * 修改用户状态
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    public int updateUserStatus(SysUserApp sysUserApp) {
        return baseMapper.updateUser(sysUserApp);
    }

    /**
     *  根据id修改用户状态
     * @param reportedUserId id
     * @param processingResults 状态
     * @return
     */
    @Override
    public int updateUserStatus(Long reportedUserId, String processingResults){
        return baseMapper.updateUserStatus(reportedUserId,processingResults);
    }

    /**
     * 修改用户基本信息
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    public int updateUserProfile(SysUserApp sysUserApp) {
        return baseMapper.updateUser(sysUserApp);
    }

    /**
     * 修改用户头像
     *
     * @param userName 用户名
     * @param avatar   头像地址
     * @return 结果
     */
    @Override
    public boolean updateUserAvatar(String userName, String avatar) {
        return baseMapper.updateUserAvatar(userName, avatar) > 0;
    }

    /**
     * 重置用户密码
     *
     * @param sysUserApp 用户信息
     * @return 结果
     */
    @Override
    public int resetPwd(SysUserApp sysUserApp) {
        return baseMapper.updateUser(sysUserApp);
    }

    /**
     * 重置用户密码
     *
     * @param userName 用户名
     * @param password 密码
     * @return 结果
     */
    @Override
    public int resetUserPwd(String userName, String password) {
        return baseMapper.resetUserPwd(userName, password);
    }

    /**
     * 新增用户角色信息
     *
     * @param sysUserApp 用户对象
     */
    public void insertUserRole(SysUserApp sysUserApp) {
        this.insertUserRole(sysUserApp.getUserId(), sysUserApp.getRoleIds());
    }

    /**
     * 新增用户岗位信息
     *
     * @param sysUserApp 用户对象
     */
    public void insertUserPost(SysUserApp sysUserApp) {
        Long[] posts = sysUserApp.getPostIds();
        if (StringUtils.isNotEmpty(posts)) {
            // 新增用户与岗位管理
            List<SysUserPost> list = new ArrayList<SysUserPost>(posts.length);
            for (Long postId : posts) {
                SysUserPost up = new SysUserPost();
                up.setUserId(sysUserApp.getUserId());
                up.setPostId(postId);
                list.add(up);
            }
            userPostMapper.batchUserPost(list);
        }
    }

    /**
     * 新增用户角色信息
     *
     * @param userId  用户ID
     * @param roleIds 角色组
     */
    public void insertUserRole(Long userId, Long[] roleIds) {
        if (StringUtils.isNotEmpty(roleIds)) {
            // 新增用户与角色管理
            List<SysUserRole> list = new ArrayList<SysUserRole>(roleIds.length);
            for (Long roleId : roleIds) {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(userId);
                ur.setRoleId(roleId);
                list.add(ur);
            }
            userRoleMapper.batchUserRole(list);
        }
    }

    /**
     * 通过用户ID删除用户
     *
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteUserById(Long userId) {
        // 删除用户与角色关联
        userRoleMapper.deleteUserRoleByUserId(userId);
        // 删除用户与岗位表
        userPostMapper.deleteUserPostByUserId(userId);

        return baseMapper.deleteUserById(userId);
    }

    /**
     * 批量删除用户信息
     *
     * @param userIds 需要删除的用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteUserByIds(Long[] userIds) {
        for (Long userId : userIds) {
            checkUserAllowed(new SysUserApp(userId));
            checkUserDataScope(userId);
        }
        // 删除用户与角色关联
        userRoleMapper.deleteUserRole(userIds);
        // 删除用户与岗位关联
        userPostMapper.deleteUserPost(userIds);
        return baseMapper.deleteUserByIds(userIds);
    }

    /**
     * 导入用户数据
     *
     * @param userList        用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importUser(List<SysUserApp> userList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(userList) || userList.size() == 0) {
            throw new ServiceException("导入用户数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        String password = configService.selectConfigByKey("sys.sysUserApp.initPassword");
        for (SysUserApp sysUserApp : userList) {
            try {
                // 验证是否存在这个用户
                SysUserApp u = baseMapper.selectUserByUserName(sysUserApp.getUserName());
                if (StringUtils.isNull(u)) {
                    BeanValidators.validateWithException(validator, sysUserApp);
                    sysUserApp.setPassword(SecurityUtils.encryptPassword(password));
                    sysUserApp.setCreateBy(operName);
                    baseMapper.insertUser(sysUserApp);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + sysUserApp.getUserName() + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, sysUserApp);
                    checkUserAllowed(u);
                    checkUserDataScope(u.getUserId());
                    sysUserApp.setUserId(u.getUserId());
                    sysUserApp.setUpdateBy(operName);
                    baseMapper.updateUser(sysUserApp);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、账号 " + sysUserApp.getUserName() + " 更新成功");
                } else {
                    failureNum++;
                    failureMsg.append("<br/>" + failureNum + "、账号 " + sysUserApp.getUserName() + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、账号 " + sysUserApp.getUserName() + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    /**
     * 根据username手机号查询ID
     *
     * @param username 用户手机号
     * @return 结果
     */
    @Override
    public Long selectUserIdByUserName(String username) {
        return baseMapper.selectUserIdByUserName(username);
    }

    /**
     * 根据用户UnionId查询用户ID
     *
     * @param unionId 用户手机号
     * @return 结果
     */
    public Long selectUserIdByUnionId(String unionId) {
        return baseMapper.selectUserIdByUnionId(unionId);
    }

    /***
     *	\* @param phoneNumber 手机号
     *	\* @param code 验证码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    @Override
    public boolean updatePhoneNumber(Long userId, String phoneNumber) {
        return baseMapper.updatePhoneNumber(userId,phoneNumber);
    }

}
