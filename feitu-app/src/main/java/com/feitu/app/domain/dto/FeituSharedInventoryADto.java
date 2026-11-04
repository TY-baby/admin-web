package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

/**
 * 共享清单（服务表）
 */
@Data
@JsonInclude
public class FeituSharedInventoryADto implements Serializable {
    /**
     * 服务类型
     */
    private String name;

    /**
     * SDK名称
     */
    private String sdkName;

    /**
     * 服务内容
     */
    private String serviceContent;

    /**
     * 服务方式
     */
    private String serviceWay;

    /**
     * 共享个人信息字段
     */
    private String sharedInfo;

    /**
     * sdk服务提供商安全能力描述
     */
    private String sdkDescription;

    /**
     * sdk官网
     */
    private String sdkOfficialWebsite;

    /**
     * 隐私政策
     */
    private String privacyPolicy;

    /**
     * 版本
     */
    private String version;

    private static final long serialVersionUID = 1L;
}