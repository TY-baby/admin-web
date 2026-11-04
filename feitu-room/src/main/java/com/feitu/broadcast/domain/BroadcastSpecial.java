package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 靓号管理对象 broadcast_special
 *
 * @author feitu
 * @date 2023-10-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastSpecial extends Domin{
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(type = IdType.AUTO)
    private Long specialId;

    /**
     * 靓号ID
     */
    @Excel(name = "靓号ID")
    @NotNull(message = "靓号ID不能为空")
    private Long specialValue;

    /**
     * 个人靓号价格
     */
    @Excel(name = "靓号价格")
    @NotNull(message = "靓号价格不能为空")
    private BigDecimal specialPrice;

    /**
     * 个人靓号有效期
     */
    @Excel(name = "靓号有效期")
    @NotNull(message = "靓号有效期不能为空")
    private Long specialSustain;
    /**
     * 靓号类型 （0：个厅-1：大厅）
     */
    @Excel(name = "靓号类型")
    private String specialType;
    /**
     * 备注 （0：个厅-1：大厅）
     */
    @Excel(name = "备注")
    @TableField(exist = false)
    private String specialNotes;
    /**
     * 靓号房间中间表ID
     */
    @TableField(exist = false)
    private String specialRoomId;
    /**
     *获取类型（0：平台赠送-1：个人购买）
     */
    @TableField(exist = false)
    private String obtainType;
    /**
     *订单id
     */
    @TableField(exist = false)
    private String orderId;
    /**
     *购买时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime buyTime;
    /**
     *失效时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime expireTime;
    /**
     *房间标题
     */
    @TableField(exist = false)
    private String roomTitle;
    /**
     *房间id
     */
    @TableField(exist = false)
    private Long roomId;
    /**
     *用户id
     */
    @TableField(exist = false)
    private String userId;
    /**
     *用户名
     */
    @TableField(exist = false)
    private String userName;
    /**
     *赠送操作人
     */
    @TableField(exist = false)
    private Long giveBy;
    @TableField(exist = false)
    private Integer isDelete;

}
