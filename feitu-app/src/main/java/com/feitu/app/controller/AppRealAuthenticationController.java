package com.feitu.app.controller;

import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.app.domain.dto.FeituRealAuthenticationDto;
import com.feitu.app.app.service.FeituRealAuthenticationService;
import com.feitu.app.domain.dto.RealAuthDto;
import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

/**
 * \* @author: Predator
 * \* Date: 2023/11/7 17:46
 * \* Description:
 * \ app实名认证
 */
@RestController
@RequestMapping("/feitu/realAuthentication")
public class AppRealAuthenticationController extends BaseController {

    @Autowired
    private FeituRealAuthenticationService feituRealAuthenticationService;

    /***
     *	\* @param realAuthDto 数据
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/18 14:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  图片实名认证
     **/
    @GetMapping("/getImgRealAuth")
    public AjaxResult getImgRealAuth() {
        FeituRealAuthenticationDto imgRealAuth = feituRealAuthenticationService.getImgRealAuth();
        return ObjectUtils.isEmpty(imgRealAuth) ? error() : success(imgRealAuth);
    }

    /***
     *	\* @param realAuthDto 数据
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/18 14:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  图片实名认证
     **/
    @Log(title = "app实名认证", businessType = BusinessType.OTHER)
//    @PostMapping("/getImgRealAuth")
    @RepeatSubmit(interval = 500) //防重复500
    public AjaxResult getImgRealAuth(@RequestBody FeituRealAuthImgDto feituRealAuthImgDto) {
        FeituRealAuthenticationDto imgRealAuth = feituRealAuthenticationService.getImgRealAuth(feituRealAuthImgDto);
        return ObjectUtils.isEmpty(imgRealAuth) ?
                error(MessageUtils.message("app.real.app.error")) :
                success(imgRealAuth);
    }


    /*******************************人脸******************************************/

    /***
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/10 15:53
     *  \* @Author Predator
     *  \* @Description
     *  \*  实名认证获取调用api发送请求
     **/
    @PostMapping("/getInitFaceVerify")
    public AjaxResult getInitFaceVerify(@RequestBody RealAuthDto realAuthDto) {
        String certifyId = feituRealAuthenticationService.getInitFaceVerify(realAuthDto);
        return StringUtils.isEmpty(certifyId) ? error(MessageUtils.message("app.real.app.error"))
                : success((Object) certifyId);
    }

    /***
     *	\* @param  description
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/10 16:48
     *  \* @Author Predator
     *  \* @Description
     *  \*  调用实名认证获取结果
     **/
    @PostMapping("/getDescribeFaceVerify")
    public AjaxResult getDescribeFaceVerify(String certifyId) {
        FeituRealAuthenticationDto feituRealAuthImgDto = feituRealAuthenticationService.getDescribeFaceVerify(certifyId);
        return ObjectUtils.isEmpty(feituRealAuthImgDto) ?  error(MessageUtils.message("app.real.auth.error")):
                success(feituRealAuthImgDto);
    }
}
