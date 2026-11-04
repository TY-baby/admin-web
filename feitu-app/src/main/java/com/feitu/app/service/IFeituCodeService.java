package com.feitu.app.service;

/**
 * \* @author: Predator
 * \* Date: 2023/11/10 18:30
 * \* Description:
 * \ 发送验证码服务
 */
public interface IFeituCodeService {


    /***
     *	\* @param username 手机号
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/10/13 12:54
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证码登录，获取验证码
     **/
    boolean codeLoginCode(String username, String loginCodeKey);
    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  app端 修改密码 发送短信
     **/
    public boolean appModifyVerificationCode(String username , String constant);

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  app端  注册  发送短信
     **/
    public boolean appRegisterVerificationCode(String username , String constant);

    /***
     *	\* @param username 手机号
     *	\* @param constant 判断验证码功能标签
     *	\* @return boolean
     *  \* @Date 2023/11/19 11:41
     *  \* @Author Predator
     *  \* @Description
     *  \*  后台 注册 发送短信
     **/
    public boolean backVerificationCode(String username , String constant);

    /***
     *	\* @param username 手机号
     *	\* @param type 作用码
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/11/22 17:29
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取验证码
     **/
    boolean getCode(String username, Integer type);

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/1/3 17:31
     * @Author Predator
     * @Description 修改密码获取验证码
     **/
    boolean retrievePassword();
}
