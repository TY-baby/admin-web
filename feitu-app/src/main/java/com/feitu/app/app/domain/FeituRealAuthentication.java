package com.feitu.app.app.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 实名认证信息
 * @TableName feitu_real_authentication
 */
@TableName(value ="feitu_real_authentication")
@Data
public class FeituRealAuthentication implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 姓名
     */
    @TableField(value = "name")
    private String name;

    /**
     * 身份证号码(AES加密)
     */
    @TableField(value = "Id_No")
    private String idNo;

    /**
     * 身份证正面url (AES加密)
     */
    @TableField(value = "face_url")
    private String faceUrl;

    /**
     * 身份证反面url (AES加密)
     */
    @TableField(value = "back_url")
    private String backUrl;

    /***
     *	身份证正面识别  源数据(AES加密)
     **/
    @TableField(value = "face_data_source")
    private String faceDataSource;

    /***
     *	身份证反面识别  源数据(AES加密)
     **/
    @TableField(value = "back_data_source")
    private String backDataSource;

    /**
     * 身份证出生日期
     */
    @TableField(value = "birthDate")
    private Date birthDate;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 身份证创建时间
     */
    @TableField(value = "auth_create_time")
    private Date authCreateTime;

    /**
     * 身份证过期时间
     */
    @TableField(value = "auth_expire_time")
    private Date authExpireTime;

    /**
     * 状态
     */
    @TableField(value = "status")
    private String status;

    /**
     * 逻辑删除
     */
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}