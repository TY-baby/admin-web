package com.feitu.app.mapper;

import java.math.BigDecimal;

/**
 * \* @author: Predator
 * \* Date: 2023/11/2
 * \* Time: 16:18
 * \* Description:
 * \
 */
public interface FeituUserManageMapper {

    /***
     *	\* @param userId 用户id
     *	\* @return java.math.BigDecimal
     *  \* @Date 2023/11/2 16:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据用户id查询收益
     **/
    BigDecimal getInCome(Long userId);
}
