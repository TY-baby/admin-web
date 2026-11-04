package com.feitu.gift.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 礼物类型对象 gift_gift_kind
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftGiftKind
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 礼物类别：礼物 幸运 背包 */
    @Excel(name = "礼物类别：礼物 幸运 背包")
    private String kindName;

    /** 删除标识，0正常 1已删除 */
    private Long delFlag;

    /** 增加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "增加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date deleteTime;

    private Date updateTime;

    /** 操作人id */
    @Excel(name = "操作人id")
    private Long operId;

    /** 操作人 */
    @Excel(name = "操作人")
    private String operPerson;



}
