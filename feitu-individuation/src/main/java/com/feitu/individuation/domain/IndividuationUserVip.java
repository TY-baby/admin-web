package com.feitu.individuation.domain;

import java.time.LocalDateTime;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import com.feitu.individuation.domain.base.info;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * vip购买记录对象 individuation_user_vip
 *
 * @author feitu
 * @date 2024-01-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationUserVip extends info {
    @TableId(type = IdType.AUTO)
    private Long userVipId;

    /**
     * vip所属人
     */
    @Excel(name = "vip所属人")
    private Long userId;

    /**
     * vip的ID
     */
    @Excel(name = "vip的ID")
    private Long vipId;

    /**
     * 购买时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "购买时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime endTime;

    /**
     * 逻辑删除（0：正常  1：删除）
     */
    @TableLogic
    private String delFlag;

    /**
     * 订单号
     */
    @Excel(name = "订单号")
    private String orderNo;
    /**
     * vip类型
     */
    @Excel(name = "vip类型")
    @TableField(exist = false)
    private String vipType;
    /**
     * 是否开启无痕浏览（0：是 1：否）
     */
    @Excel(name = "是否开启无痕浏览")
    private String vipOff;


}
