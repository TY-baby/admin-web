package com.feitu.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.system.domain.SysBackConnectApp;

/**
* @author 15286
* @description 针对表【sys_back_connect_app(后台用户和app用户关联表)】的数据库操作Mapper
* @createDate 2024-01-09 14:22:40
* @Entity .domain.SysBackConnectApp
*/
public interface SysBackConnectAppMapper extends BaseMapper<SysBackConnectApp> {

    int removeTrends(Long userId);

    int removeComment(Long userId);

    int removeRepliy(Long userId);
}




