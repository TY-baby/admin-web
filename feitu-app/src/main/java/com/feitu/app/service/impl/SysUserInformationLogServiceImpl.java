package com.feitu.app.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.SysUserInformationLog;
import com.feitu.app.service.SysUserInformationLogService;
import com.feitu.app.mapper.SysUserInformationLogMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

/**
* @author 淼宇
* @description 针对表【sys_user_information_log(用户信息修改日志表)】的数据库操作Service实现
* @createDate 2023-12-25 11:11:14
*/
@Service
public class SysUserInformationLogServiceImpl extends ServiceImpl<SysUserInformationLogMapper, SysUserInformationLog>
    implements SysUserInformationLogService{

    /**
     * @param sysUserInformationLog 日志信息
     * @Date 2023/12/25 14:40
     * @Author Predator
     * @Description 插入日志信息
     **/
    @Override
    public boolean saveLog(SysUserInformationLog sysUserInformationLog) {
        if(ObjectUtil.isNotEmpty(sysUserInformationLog)){
            return baseMapper.saveLog(sysUserInformationLog);
        }
        return false;
    }
}




