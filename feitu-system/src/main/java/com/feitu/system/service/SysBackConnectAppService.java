package com.feitu.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.system.domain.SysBackConnectApp;

/**
* @author 15286
* @description 针对表【sys_back_connect_app(后台用户和app用户关联表)】的数据库操作Service
* @createDate 2024-01-09 14:22:40
*/
public interface SysBackConnectAppService extends IService<SysBackConnectApp> {

    int removeTrends(Long userId);

    int removeComment(Long userId);

    int removeRepliy(Long userId);
}
