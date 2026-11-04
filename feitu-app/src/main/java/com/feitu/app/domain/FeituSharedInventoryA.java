package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

/**
 * 共享清单（服务表）
 * @TableName feitu_shared_inventory_a
 */
@TableName(value ="feitu_shared_inventory_a")
@Data
public class FeituSharedInventoryA implements Serializable {
    /**
     * id
     */
    @TableId(value = "id")
    private Integer id;

    /**
     * 服务类型
     */
    @TableField(value = "name")
    private String name;

    /**
     * SDK名称
     */
    @TableField(value = "sdk_name")
    private String sdkName;

    /**
     * 服务内容
     */
    @TableField(value = "service_content")
    private String serviceContent;

    /**
     * 服务方式
     */
    @TableField(value = "service_way")
    private String serviceWay;

    /**
     * 共享个人信息字段
     */
    @TableField(value = "shared_info")
    private String sharedInfo;

    /**
     * sdk服务提供商安全能力描述
     */
    @TableField(value = "sdk_description")
    private String sdkDescription;

    /**
     * sdk官网
     */
    @TableField(value = "sdk_official_website")
    private String sdkOfficialWebsite;

    /**
     * 隐私政策
     */
    @TableField(value = "privacy_policy")
    private String privacyPolicy;

    /**
     * 版本
     */
    @TableField(value = "version")
    private String version;

    /**
     * 状态 0正常 1停用
     */
    @TableField(value = "status")
    private String status;

    /**
     * 逻辑删除 0正常 1停用
     */
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}