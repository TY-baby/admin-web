package com.feitu.app.domain.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/11/14 13:46
 * \* Description:
 * \ 实名认证调用api信息类
 */
@Data
public class RealAuthDto implements Serializable {

    private static final long serialVersionUID = 2L;

    /**
     * 您的终端用户的真实姓名。
     */
    private String certName;
    /**
     * 您的终端用户的证件号码。
     */
    private String certNo;
    /**
     * MetaInfo环境参数，需要通过客户端SDK获取，详情请参见
     */
    private String metaInfo;
}
