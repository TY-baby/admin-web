package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户协议对象 feitu_user_agreement
 * 
 * @author feitu
 * @date 2023-10-20
 */
@Data
@TableName("feitu_user_agreement")
public class FeituUserAgreement implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "id")
    @TableId("id")
    private Long id;

    /** 协议名字 */
    @Excel(name = "协议名字")
    @TableField("name")
    private String name;

    /** 协议类型 */
    @Excel(name = "协议类型")
    @TableField("agreement_type")
    private String agreementType;

    /** 协议内容 */
    @TableField("content")
    private String content;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /** 状态 */
    @Excel(name = "状态")
    @TableField("status")
    private String status;


    /** 逻辑删除 0正常 1删除 */
    @TableField("del_flag")
    @TableLogic(value = "0",delval = "1")
    private String delFlag;

}
