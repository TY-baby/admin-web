package com.feitu.app.service.impl;

import com.feitu.app.mapper.FeituUserManageMapper;
import com.feitu.app.service.IFeituUserManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * \* @author: Predator
 * \* Date: 2023/11/2 16:15
 * \* Description:
 * \ 用户管理实现类
 */
@Service
public class FeituUserManageServiceImpl implements IFeituUserManageService {

    @Autowired
    private FeituUserManageMapper feituUserManageMapper;

    /***
     *	\* @param userId 用户id
     *	\* @return java.math.BigDecimal
     *  \* @Date 2023/11/2 16:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据用户id查询收益
     **/
    @Override
    public BigDecimal getInCome(Long userId) {
        return feituUserManageMapper.getInCome(userId);
    }
}
