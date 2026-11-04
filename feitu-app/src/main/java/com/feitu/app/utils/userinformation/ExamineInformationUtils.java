package com.feitu.app.utils.userinformation;

import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.BaiduAuditUtil;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.bean.BeanUtils;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/4 14:47
 * \* Description:
 * \ 个人信息审核
 */
public class ExamineInformationUtils {

    /***
     *	\* @param sysUserInformation 审核数据
     *  \* @Date 2023/11/4 14:49
     *  \* @Author Predator
     *  \* @Description
     *  \*  审核方法
     **/
    public static void toExamineInformation(SysUserInformation sysUserInformation){
        SysUserInformationDto sysUserInformationDto = new SysUserInformationDto();
        BeanUtils.copyProperties(sysUserInformation,sysUserInformationDto,SysUserInformationDto.class);
        if(!StringUtils.isEmpty(sysUserInformation.getAlbum())){
            sysUserInformationDto.setAlbums(sysUserInformation.getAlbum().split(","));
        }
        toExamineInformation(sysUserInformationDto);
    }

    /***
     *	\* @param sysUserInformationDto 审核数据
     *  \* @Date 2023/11/4 14:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  审核方法
     **/
    public static void toExamineInformation(SysUserInformationDto sysUserInformationDto) {
        //审核昵称
        String nickName = sysUserInformationDto.getNickName();
        if (!StringUtils.isEmpty(nickName)) {
            Map<String, Object> stringObjectMap = BaiduAuditUtil.textCensor(nickName);
            toExamineException("昵称",stringObjectMap);
        }

        //审核头像
        String avatar = sysUserInformationDto.getAvatar();
        if (!StringUtils.isEmpty(avatar)) {
            Map<String, Object> stringObjectMap = BaiduAuditUtil.imgCensor(avatar);
            toExamineException("头像图片",stringObjectMap);
        }

        //相册
        String[] albums = sysUserInformationDto.getAlbums();
        if (!ObjectUtils.isEmpty(albums)) {
            Map<String, Object> stringObjectMap = BaiduAuditUtil.censor(null, Arrays.stream(albums).collect(Collectors.toList()));
            toExamineException("相册图片",stringObjectMap);
        }

        //个人介绍
        String signature = sysUserInformationDto.getSignature();
        if (!StringUtils.isEmpty(signature)) {
            Map<String, Object> stringObjectMap = BaiduAuditUtil.textCensor(signature);
            toExamineException("个人介绍",stringObjectMap);
        }
    }

    /**
     *	\* @param msg 信息
     *	\* @param stringObjectMap 结果
     *  \* @Date 2023/11/4 14:40
     *  \* @Author Predator
     *  \* @Description
     *  \*  返回结果
     **/
    public static void toExamineException(String msg, Map<String, Object> stringObjectMap) {
        if (!ObjectUtils.isEmpty(stringObjectMap) &&  !(boolean)stringObjectMap.get("success")) {
            throw new BaseException(msg + "存在违规内容！");
        }
    }
}
