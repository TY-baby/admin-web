package com.feitu.app.mapper;

import com.feitu.app.domain.SysUserInformationLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 淼宇
* @description 针对表【sys_user_information_log(用户信息修改日志表)】的数据库操作Mapper
* @createDate 2023-12-25 11:11:14
* @Entity com.feitu.app.domain.SysUserInformationLog
*/
public interface SysUserInformationLogMapper extends BaseMapper<SysUserInformationLog> {

    /**
     * @param sysUserInformationLog 日志信息
     * @Date 2023/12/25 14:40
     * @Author Predator
     * @Description 插入日志信息
     **/
    boolean saveLog(SysUserInformationLog sysUserInformationLog);
}




