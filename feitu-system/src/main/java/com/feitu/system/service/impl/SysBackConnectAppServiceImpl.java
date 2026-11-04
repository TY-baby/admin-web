package com.feitu.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.mapper.SysBackConnectAppMapper;
import com.feitu.system.service.SysBackConnectAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 15286
* @description 针对表【sys_back_connect_app(后台用户和app用户关联表)】的数据库操作Service实现
* @createDate 2024-01-09 14:22:40
*/
@Service
public class SysBackConnectAppServiceImpl extends ServiceImpl<SysBackConnectAppMapper, SysBackConnectApp>
    implements SysBackConnectAppService {
    @Autowired
    private SysBackConnectAppMapper sysBackConnectAppMapper;
    @Override
    public int removeTrends(Long userId) {
        return sysBackConnectAppMapper.removeTrends(userId);
    }

    @Override
    public int removeComment(Long userId) {
        return sysBackConnectAppMapper.removeComment(userId);
    }

    @Override
    public int removeRepliy(Long userId) {
        return sysBackConnectAppMapper.removeRepliy(userId);
    }
}




