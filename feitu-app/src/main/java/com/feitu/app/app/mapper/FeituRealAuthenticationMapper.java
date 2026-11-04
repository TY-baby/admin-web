package com.feitu.app.app.mapper;

import com.feitu.app.app.domain.FeituRealAuthentication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 淼宇
* @description 针对表【feitu_real_authentication(实名认证信息)】的数据库操作Mapper
* @createDate 2023-11-10 15:49:02
* @Entity com.feitu.app.domain.FeituRealAuthentication
*/
@Mapper
public interface FeituRealAuthenticationMapper extends BaseMapper<FeituRealAuthentication> {

    /****
     *	\* @param idNo 身份证
     *	\* @return java.lang.Long
     *  \* @Date 2023/11/10 17:15
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据身份证查询id
     **/
    Long selectIdByIdNo(String idNo);
}




