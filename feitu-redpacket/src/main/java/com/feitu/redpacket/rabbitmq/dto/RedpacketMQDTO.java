package com.feitu.redpacket.rabbitmq.dto;

import com.feitu.common.core.domain.entity.SysUserInformation;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class RedpacketMQDTO {
    private Long id;
    private Long userId;
    private BigDecimal money;
    private SysUserInformation sysUserInformation;

    private Integer expired;
}
