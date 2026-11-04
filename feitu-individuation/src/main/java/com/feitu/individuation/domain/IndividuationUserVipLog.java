package com.feitu.individuation.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.individuation.domain.base.info;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * vip购买历史记录对象 individuation_user_vip_log
 *
 * @author feitu
 * @date 2024-01-10
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationUserVipLog extends info
{
    @TableId(type = IdType.AUTO)
    private Long userVipId;

    /** vip所属人 */
    @Excel(name = "vip所属人")
    private Long userId;

    /** vip的ID */
    @Excel(name = "vip的ID")
    private Long vipId;

    /** 删除时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date delTime;

    /** 购买时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 逻辑删除（0：正常  1：删除） */
    @TableLogic
    private String delFlag;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderNo;



}
