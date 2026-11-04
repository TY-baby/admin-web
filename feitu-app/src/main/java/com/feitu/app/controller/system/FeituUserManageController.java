package com.feitu.app.controller.system;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.domain.dto.SysUserAppDto;
import com.feitu.app.utils.AppRefreshTokenUtils;
import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.broadcast.service.IBroadcastSerialService;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.app.service.IFeituUserManageService;
import com.feitu.app.utils.userinformation.ExamineInformationUtils;
import com.feitu.common.annotation.Log;
import com.feitu.common.constant.HttpStatus;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysRole;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.system.service.ISysPostService;
import com.feitu.system.service.ISysRoleService;
import com.feitu.system.service.SysUserInformationService;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/1 18:12
 * \* Description:
 * \ 用户管理
 */
@RestController
@RequestMapping("/feitu/user")
public class FeituUserManageController extends BaseController {

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysPostService postService;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private IFeituUserManageService iFeituUserManageService;

    @Autowired
    private AppRefreshTokenUtils appRefreshTokenUtils;

    //封禁用户提出直播间
    @Autowired
    private IBroadcastSerialService iBroadcastSerialService;

    @Autowired
    private IBroadcastDebutLogService iBroadcastDebutLogService;

    @Autowired
    private RoomRest roomRest;

    /**
     * 获取用户列表
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUserApp user) {
        startPage();
        List<SysUserApp> list = feituSysUserAppService.selectUserList(user);
        //包装用户管理对象
        List<SysUserAppDto> collect = list.stream().map(u -> {
            //转换数据拷贝由SysUser对象变成SysUserDto对象
            SysUserAppDto sysUserAppDto = new SysUserAppDto();
            BeanUtils.copyProperties(u, sysUserAppDto, SysUserAppDto.class);

            //获取用户收益金额，与头像显示 TODO:收益金额
            BigDecimal income = iFeituUserManageService.getInCome(u.getUserId());

            //判断用户账户不存在时
            if (ObjectUtils.isEmpty(income)) {
                sysUserAppDto.setIncome(BigDecimal.valueOf(0));
            } else {
                sysUserAppDto.setIncome(income.multiply(new BigDecimal("0.1")));
            }

            return sysUserAppDto;
        }).collect(Collectors.toList());

        //分页
        return getDataTable(collect, list);
    }


    /**
     * 根据用户编号获取详细信息
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:query')")
    @GetMapping(value = {"/", "/{userId}"})
    public AjaxResult getInfo(@PathVariable(value = "userId", required = false) Long userId) {
        feituSysUserAppService.checkUserDataScope(userId);
        AjaxResult ajax = AjaxResult.success();
        List<SysRole> roles = roleService.selectRoleAll();
        ajax.put("roles", SysUserApp.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        ajax.put("posts", postService.selectPostAll());
        if (StringUtils.isNotNull(userId)) {
            SysUserApp SysUserApp = feituSysUserAppService.selectUserById(userId);
            ajax.put(AjaxResult.DATA_TAG, SysUserApp);
            ajax.put("postIds", postService.selectPostListByUserId(userId));
            ajax.put("roleIds", SysUserApp.getRoles().stream().map(SysRole::getRoleId).collect(Collectors.toList()));
        }
        return ajax;
    }

    /**
     * 新增用户
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:add')")
    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SysUserAppDto userDto) {
        //审核
//        ExamineInformationUtils.toExamineInformation(userDto.getSysUserInformation());

        SysUserApp sysUserApp = new SysUserApp();
        BeanUtils.copyProperties(userDto, sysUserApp, SysUserApp.class);

        if (!feituSysUserAppService.checkUserNameUnique(sysUserApp)) {
            return error("新增用户'" + sysUserApp.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(sysUserApp.getPhonenumber()) && !feituSysUserAppService.checkPhoneUnique(sysUserApp)) {
            return error("新增用户'" + sysUserApp.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(sysUserApp.getEmail()) && !feituSysUserAppService.checkEmailUnique(sysUserApp)) {
            return error("新增用户'" + sysUserApp.getUserName() + "'失败，邮箱账号已存在");
        }

        //生成id
        Long userid = Long.parseLong(UUID.NormalID());
        sysUserApp.setUserId(userid);
        sysUserApp.setCreateBy(getUsername());
        sysUserApp.setPassword(SecurityUtils.encryptPassword(sysUserApp.getPassword()));

        //初始化个人信息表
        SysUserInformation sysUserInformation = sysUserApp.getSysUserInformation();
        sysUserInformation.setId(userid);


        sysUserInformationService.save(sysUserInformation);
        return toAjax(feituSysUserAppService.insertUser(sysUserApp));
    }

    /**
     * 修改用户
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SysUserAppDto userDto) {
        //审核
//        ExamineInformationUtils.toExamineInformation(userDto.getSysUserInformation());

        SysUserApp sysUserApp = new SysUserApp();
        BeanUtils.copyProperties(userDto, sysUserApp, SysUserApp.class);

        feituSysUserAppService.checkUserAllowed(sysUserApp);
        feituSysUserAppService.checkUserDataScope(sysUserApp.getUserId());
        if (!feituSysUserAppService.checkUserNameUnique(sysUserApp)) {
            return error("修改用户'" + sysUserApp.getUserName() + "'失败，登录账号已存在");
        } else if (StringUtils.isNotEmpty(sysUserApp.getPhonenumber()) && !feituSysUserAppService.checkPhoneUnique(sysUserApp)) {
            return error("修改用户'" + sysUserApp.getUserName() + "'失败，手机号码已存在");
        } else if (StringUtils.isNotEmpty(sysUserApp.getEmail()) && !feituSysUserAppService.checkEmailUnique(sysUserApp)) {
            return error("修改用户'" + sysUserApp.getUserName() + "'失败，邮箱账号已存在");
        }

        //修改个人信息
        sysUserInformationService.updateById(sysUserApp.getSysUserInformation());

        sysUserApp.setUpdateBy(getUsername());
        return toAjax(feituSysUserAppService.updateUser(sysUserApp));
    }

    /**
     * 删除用户
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:remove')")
    @Log(title = "用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds) {
        if (ArrayUtils.contains(userIds, getUserId())) {
            return error("当前用户不能删除");
        }
        return toAjax(feituSysUserAppService.deleteUserByIds(userIds));
    }

    /**
     * 重置密码
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:resetPwd')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/resetPwd")
    public AjaxResult resetPwd(@RequestBody SysUserApp user) {
        feituSysUserAppService.checkUserAllowed(user);
        feituSysUserAppService.checkUserDataScope(user.getUserId());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        user.setUpdateBy(getUsername());
        return toAjax(feituSysUserAppService.resetPwd(user));
    }

    /**
     * 状态修改
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody SysUserApp user) {
        feituSysUserAppService.checkUserAllowed(user);
        Long userId = user.getUserId();
        feituSysUserAppService.checkUserDataScope(userId);
        user.setUpdateBy(getUsername());
        //封号操作
        if ("1".equals(user.getStatus())) {
            BroadcastSerial bs = iBroadcastSerialService.checkSerialIdByUserId(userId);
            if (ObjectUtil.isNotEmpty(bs) && bs.getRoomId() != null) {
                BroadcastDebutLog bd = iBroadcastDebutLogService.findByRoomId(bs.getRoomId());
                BroadcastSerial broadcastSerial = new BroadcastSerial();
                broadcastSerial.setUserId(userId);
                broadcastSerial.setRoomId(bs.getRoomId());
                broadcastSerial.setDebutLogId(bd.getDebutLogId());
                //将用户踢出房间
                roomRest.Kick(bs.getRoomId(), userId);
            }
            appRefreshTokenUtils.delToken(userId);
        }
        return toAjax(feituSysUserAppService.updateUserStatus(user));
    }

    /**
     * 根据用户编号获取授权角色
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:query')")
    @GetMapping("/authRole/{userId}")
    public AjaxResult authRole(@PathVariable("userId") Long userId) {
        AjaxResult ajax = AjaxResult.success();
        SysUserApp user = feituSysUserAppService.selectUserById(userId);
        List<SysRole> roles = roleService.selectRolesByUserId(userId);
        ajax.put("user", user);
        ajax.put("roles", SysUserApp.isAdmin(userId) ? roles : roles.stream().filter(r -> !r.isAdmin()).collect(Collectors.toList()));
        return ajax;
    }

    /**
     * 用户授权角色
     */
    @PreAuthorize("@ss.hasPermi('homepage:user:edit')")
    @Log(title = "用户管理", businessType = BusinessType.GRANT)
    @PutMapping("/authRole")
    public AjaxResult insertAuthRole(Long userId, Long[] roleIds) {
        feituSysUserAppService.checkUserDataScope(userId);
        feituSysUserAppService.insertUserAuth(userId, roleIds);
        return success();
    }


    /**
     * 下载文档
     *
     * @param response
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<SysUserAppDto> util = new ExcelUtil<SysUserAppDto>(SysUserAppDto.class);
        util.importTemplateExcel(response, "用户数据");
    }

    /**
     * 导出
     *
     * @param response
     * @param user
     */
    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PreAuthorize("@ss.hasPermi('homepage:user:export')")
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUserApp user) {
        List<SysUserApp> list = feituSysUserAppService.selectUserList(user);
        ExcelUtil<SysUserApp> util = new ExcelUtil<SysUserApp>(SysUserApp.class);
        util.exportExcel(response, list, "用户数据");
    }

    /**
     * 导入
     *
     * @param file
     * @param updateSupport
     * @return
     * @throws Exception
     */
    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('homepage:user:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<SysUserApp> util = new ExcelUtil<SysUserApp>(SysUserApp.class);
        List<SysUserApp> userList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = feituSysUserAppService.importUser(userList, updateSupport, operName);
        return success(message);
    }


    /**
     * 重写分页对象
     *
     * @param listVO
     * @param list
     * @return
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    protected TableDataInfo getDataTable(List<?> listVO, List<?> list) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(listVO);
        rspData.setTotal(new PageInfo(list).getTotal());
        return rspData;
    }
}
