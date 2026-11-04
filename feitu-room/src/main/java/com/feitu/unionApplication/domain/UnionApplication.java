package com.feitu.unionApplication.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 工会申请对象 union_application
 *
 * @author feitu
 * @date 2024-01-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnionApplication
{
    private static final long serialVersionUID = 1L;

    /** 工会入驻申请id */
    private String unionApplicationId;

    /** 飞兔id */
    @Excel(name = "飞兔id")
    private String feituId;

    /** 手机号 */
    @Excel(name = "手机号")
    private String phone;

    /** 微信号 */
    @Excel(name = "微信号")
    private String wechat;

    /** 对公还是对私 */
    @Excel(name = "对公还是对私")
    private String attribute;

    /** 资质 */
    @Excel(name = "资质")
    private String qualifications;



}
