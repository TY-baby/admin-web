package com.feitu.app.app.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.app.domain.dto.FeituRealAuthImgDto;
import com.feitu.app.app.domain.dto.FeituRealAuthenticationDto;
import com.feitu.app.app.mapper.FeituRealAuthenticationMapper;
import com.feitu.app.app.service.FeituRealAuthenticationService;
import com.feitu.app.constant.UserInformationConstants;
import com.feitu.app.utils.ADateUtils;
import com.feitu.app.utils.AppRefreshTokenUtils;
import com.feitu.app.utils.ali.ALRealAuthenticationUtils;
import com.feitu.app.domain.dto.RealAuthDto;
import com.feitu.app.utils.userinformation.EncryptionOfIDCardUtils;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * @author 淼宇
 * @description 针对表【feitu_real_authentication(实名认证信息)】的数据库操作Service实现
 * @createDate 2023-11-10 15:49:02
 */
@Service
@Slf4j
public class FeituRealAuthenticationServiceImpl extends ServiceImpl<FeituRealAuthenticationMapper, FeituRealAuthentication>
        implements FeituRealAuthenticationService {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private AppRefreshTokenUtils appRefreshTokenUtils;

    /***
     *	\* @return java.lang.String
     *  \* @Date 2023/11/10 15:54
     *  \* @Author Predator
     *  \* @Description
     *  \*  实名认证获取调用api认证接口的token
     **/
    @Override
    public String getInitFaceVerify(RealAuthDto realAuthDto) {
        //匹配身份证合法性
        String certNo = realAuthDto.getCertNo();
        if (ALRealAuthenticationUtils.matchRealAuth(certNo)) {
            //构建对象
            FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();

            feituRealAuthentication.setName(realAuthDto.getCertName());
            feituRealAuthentication.setIdNo(certNo);
            //取出生日
            String birthday = certNo.substring(6, 14);
            DateTime parse = DateUtil.parse(birthday, "yyyyMMdd");
            //成年判断
            ADateUtils.authAdult(parse);
            feituRealAuthentication.setBirthDate(parse);
            //加密
            EncryptionOfIDCardUtils.encryption(feituRealAuthentication);

            //发送请求
            LambdaQueryWrapper<FeituRealAuthentication> condition = new LambdaQueryWrapper<FeituRealAuthentication>()
                    .eq(FeituRealAuthentication::getIdNo, feituRealAuthentication.getIdNo());
            FeituRealAuthentication realAuthentication = getOne(condition);

            //为空插入
            if (ObjectUtils.isEmpty(realAuthentication)) {
                save(feituRealAuthentication);
                realAuthentication = getOne(condition);
            } else { //存在则更新

                Long realAuthId = realAuthentication.getId();
                //判断身份证是否绑定达到上限
                if (sysUserInformationService.getCheckRealAuth(realAuthId)) {
                    //加入更新时间
                    feituRealAuthentication.setCreateTime(new Date());
                    update(feituRealAuthentication, new LambdaUpdateWrapper<FeituRealAuthentication>().
                            eq(FeituRealAuthentication::getId, realAuthId));
                } else {
                    throw new BaseException("认证失败！该用户绑定三个账号！");
                }
            }

            try {
                String certifyId = ALRealAuthenticationUtils.initFaceVerify(realAuthDto);

                if(StringUtils.isNotEmpty(certifyId)){
                    //添加redis
                    redisCache.setCacheObject(getRealKey(), realAuthentication.getId(), 30, TimeUnit.MINUTES);
                    return certifyId;
                }
            }catch (BaseException e){
                log.info("身份证错误："+e.getMessage());
                throw new BaseException("身份证信息不匹配！认证失败！");
            } catch (Exception e) {
                log.info(e.getMessage());
                log.info("网络延迟，认证失败！");
            }
        }
        return null;
    }

    /***
     *	\* @param  description
     *	\* @return boolean
     *  \* @Date 2023/11/10 16:48
     *  \* @Author Predator
     *  \* @Description
     *  \*  实名认证
     **/
    @Override
    public FeituRealAuthenticationDto getDescribeFaceVerify(String certifyId) {
        //认证结果判断
        try {
            if (!ALRealAuthenticationUtils.describeFaceVerify(certifyId)) {
                throw new BaseException("认证信息不匹配,认证失败！");
            }
        } catch (BaseException e) {
            throw new BaseException(e.getMessage());
        } catch (Exception e) {
            log.info(e.getMessage());
            throw new BaseException("网络延迟，认证失败！");
        }
        //获取用户id
        Long userId = SecurityUtils.getUserId();

        //获取key
        String key = getRealKey();
        Long realAuthId = redisCache.getCacheObject(key);

        //更改用户个人信息的认证标志位
        SysUserInformation sysUserInformation = new SysUserInformation();
        sysUserInformation.setId(userId);
        sysUserInformation.setRealAuthenticationId(realAuthId);
        sysUserInformation.setRealAuthenticationStatus(1);

        // 更新实名数据
        if (!sysUserInformationService.updateById(sysUserInformation)) {
            throw new BaseException("网络延迟，个人信息实名认证失败！");
        }
        // 刷新token
        appRefreshTokenUtils.refreshToken(userId);
        //删除redis数据
        redisCache.deleteObject(key);
        FeituRealAuthentication byId = getById(realAuthId);
        return desensitization(byId);
    }

    /***
     *	\* @return com.feitu.app.app.domain.dto.FeituRealAuthenticationDto
     *  \* @Date 2023/12/21 14:07
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取自己认证信息
     **/
    @Override
    public FeituRealAuthenticationDto getImgRealAuth() {
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();

        if (Integer.valueOf(1).equals(sysUserInformation.getRealAuthenticationStatus()) ||
                Integer.valueOf(3).equals(sysUserInformation.getRealAuthenticationStatus())) {

            FeituRealAuthentication feituRealAuthentication = getById(sysUserInformation.getRealAuthenticationId());
            //解密
            EncryptionOfIDCardUtils.decrypt(feituRealAuthentication);
            //脱敏和构建返回数据
            return desensitization(feituRealAuthentication);
        }
        return null;

    }

    /**
     * 图片实名认证
     *
     * @param feituRealAuthImgDto 认证数据对象
     * @return 回显脱敏后数据
     */
    @Override
    @Transactional
    public FeituRealAuthenticationDto getImgRealAuth(FeituRealAuthImgDto feituRealAuthImgDto) {
        // 认证对象
        FeituRealAuthentication feituRealAuthentication = authentication(feituRealAuthImgDto);

        //匹配操作
        if (ObjectUtil.isNotEmpty(feituRealAuthentication) &&
                CharSequenceUtil.compare(feituRealAuthentication.getName(), feituRealAuthImgDto.getName(), false) > 0 ||
                CharSequenceUtil.compare(feituRealAuthentication.getIdNo(), feituRealAuthImgDto.getIdNo(), false) > 0) {
            throw new BaseException("身份不匹配，认证失败！");
        }

        // 加密
        EncryptionOfIDCardUtils.encryption(feituRealAuthentication);

        //查询认证id
        Long realAuthId = selectIdByIdNo(feituRealAuthentication.getIdNo());

        // 判断是否已存在数据  (保存操作)
        if (ObjectUtils.isEmpty(realAuthId)) {
            // 认证成功后保存 机密数据
            if (save(feituRealAuthentication)) {
                // 更改用户个人信息的认证标志位
                realAuthId = selectIdByIdNo(feituRealAuthentication.getIdNo());
            } else {
                throw new BaseException("个人信息实名认证失败！");
            }
        }

        // 获取用户id
        Long userId = SecurityUtils.getUserId();
        // 验证身份证是已经绑定到最大上限
        if (sysUserInformationService.getCheckRealAuth(realAuthId)) {
            //更改用户个人信息的认证标志位
            SysUserInformation sysUserInformation = new SysUserInformation();
            sysUserInformation.setId(userId);
            sysUserInformation.setRealAuthenticationId(realAuthId);
            sysUserInformation.setRealAuthenticationStatus(1);

            // 更新实名数据
            if (!sysUserInformationService.updateById(sysUserInformation)) {
                throw new BaseException("个人信息实名认证失败！");
            }
        } else {
            throw new BaseException("认证失败！该用户绑定三个账号！");
        }
        // 刷新token
        appRefreshTokenUtils.refreshToken(userId);

        // 解密
        EncryptionOfIDCardUtils.decrypt(feituRealAuthentication);
        // 脱敏和构建返回数据
        return desensitization(feituRealAuthentication);
    }


    /**
     * 根据身份证查询id
     *
     * @param idNo 身份证
     * @return id
     */
    @Override
    public Long selectIdByIdNo(String idNo) {
        return baseMapper.selectIdByIdNo(idNo);
    }


    /***
     *	\* @param feituRealAuthImgDto 认证数据
     *	\* @return com.feitu.app.app.domain.FeituRealAuthentication
     *  \* @Date 2023/12/20 21:02
     *  \* @Author Predator
     *  \* @Description
     *  \*  图片数据阿里认证，和返回提示
     **/
    public FeituRealAuthentication authentication(FeituRealAuthImgDto feituRealAuthImgDto) {
        try {
            //阿里认证
            FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();
            feituRealAuthentication.setName(feituRealAuthImgDto.getName());
            feituRealAuthentication.setIdNo(feituRealAuthImgDto.getIdNo());
//源数据
            feituRealAuthentication.setBackDataSource(feituRealAuthImgDto.toString());
            feituRealAuthentication.setBirthDate(new Date());
            feituRealAuthentication.setAuthCreateTime(new Date());
            feituRealAuthentication.setAuthExpireTime(new Date());
            feituRealAuthentication.setFaceUrl(feituRealAuthImgDto.getFront());
            feituRealAuthentication.setBackUrl(feituRealAuthImgDto.getBack());
            feituRealAuthentication.setBackDataSource("{数据，数据，数据}");
            return feituRealAuthentication;
//            FeituRealAuthentication feituRealAuthentication = ALImgAuthenticationUtils.realAuth(feituRealAuthImgDto);
//            if (ObjectUtil.isNotEmpty(feituRealAuthentication)) {
//                return feituRealAuthentication;
//            } else {
//                throw new BaseException("用户的身份信息不匹配、信息有误或身份信息虚假!");
//            }
        } catch (BaseException e) {
            log.info("连接阿里认证失败！错误：" + e.getMessage());
            throw new BaseException(e.getMessage());
        } catch (Exception e) {
            log.info("认证连接！错误：" + e.getMessage());
            throw new BaseException("身份证无效，请重试！");
        }
    }


    /***
     *	\* @param feituRealAuthenticationDto 脱敏数据
     *	\* @return com.feitu.app.app.domain.dto.FeituRealAuthenticationDto
     *  \* @Date 2023/12/11 13:45
     *  \* @Author Predator
     *  \* @Description 数据脱敏 和 构建返回对象
     *  \*
     **/
    public FeituRealAuthenticationDto desensitization(FeituRealAuthentication feituRealAuthentication) {
        //构建返回对象
        FeituRealAuthenticationDto feituRealAuthenticationDto = new FeituRealAuthenticationDto();
        //返回对象
        BeanUtils.copyProperties(feituRealAuthentication, feituRealAuthenticationDto, FeituRealAuthenticationDto.class);
        //数据脱敏
        feituRealAuthenticationDto.setName(DesensitizedUtil.chineseName(feituRealAuthenticationDto.getName()));
        //身份证
        feituRealAuthenticationDto.setIdNo(DesensitizedUtil.idCardNum(feituRealAuthenticationDto.getIdNo(), 5, 2));

        return feituRealAuthenticationDto;
    }

    /**
     * @return java.lang.String
     * @Date 2023/12/27 11:47
     * @Author Predator
     * @Description 获取redis缓存数据key
     **/
    public String getRealKey(){
        return UserInformationConstants.REAL_ + SecurityUtils.getUserId();
    }
}




