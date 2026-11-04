package com.feitu.app.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.app.domain.dto.FeituRealAuthenticationDto;
import com.feitu.app.domain.dto.RealAuthDto;

/**
* @author 淼宇
* @description 针对表【feitu_real_authentication(实名认证信息)】的数据库操作Service
* @createDate 2023-11-10 15:49:02
*/
public interface FeituRealAuthenticationService extends IService<FeituRealAuthentication> {
    /**
     * 实名认证获取调用api认证接口的token
     * @return 返回token
     */
    String getInitFaceVerify(RealAuthDto realAuthDto);

    /**
     * 实名认证
     * @return 成功 true 失败false
     */
    FeituRealAuthenticationDto getDescribeFaceVerify(String certifyId);

    /**
     *	\* @return com.feitu.app.app.domain.dto.FeituRealAuthenticationDto
     *  \* @Date 2023/12/21 14:08
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取个人认证信息
     **/
    FeituRealAuthenticationDto getImgRealAuth();

    /**
     * 图片实名认证
     * @param feituRealAuthImgDto 实名认证数据
     * @return FeituRealAuthenticationDto 脱敏显示数据
     */
    FeituRealAuthenticationDto getImgRealAuth(FeituRealAuthImgDto feituRealAuthImgDto);


    /**
     * 根据身份证查询id
     * @param idNo 身份证号
     * @return 返回realId
     */
    Long selectIdByIdNo(String idNo);
}
