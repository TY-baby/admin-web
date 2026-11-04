package com.feitu.officer.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 客服管理对象 feitu_officerregulator
 *
 * @author feitu
 * @date 2024-01-02
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfficerreguLator
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 客服id */
    @Excel(name = "客服id")
    private Long userId;

    /** 客服工号 */
    @Excel(name = "客服工号")
    private String jobNumber;

    /** 客服昵称 */
    @Excel(name = "客服昵称")
    private String officerNickname;

    /** 星级(可能会用) */
    @Excel(name = "星级(可能会用)")
    private BigDecimal starLevle;

    /** 回复效率(回复效率) */
    @Excel(name = "回复效率(回复效率)")
    private BigDecimal recoveryEfficiency;

    /** 客服状态：0启用1弃用 */
    @Excel(name = "客服状态：0已激活1未激活2封禁")
    private Integer conditionState;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date foundTime;

    /** 客服头像 */
    @Excel(name = "客服头像")
    private String avatar;

}
