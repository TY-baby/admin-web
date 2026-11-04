package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;

/**
 * 共享清单(关联表)
 */
@Data
@JsonInclude
public class FeituSharedInventoryBDto implements Serializable {
    /**
     * 关联方名称
     */
    private String name;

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
     * 关联方安全能力描述
     */
    private String securityDescriptor;

    private static final long serialVersionUID = 1L;
}