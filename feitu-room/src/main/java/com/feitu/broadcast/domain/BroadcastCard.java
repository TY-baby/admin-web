package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * 热门卡对象 broadcast_card
 *
 * @author LJ
 * @date 2023-11-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCard
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(type= IdType.AUTO)
    private Long cardId;

    /** 热门卡名 */
    @Excel(name = "热门卡名")
    private String cardName;

    /** 热门卡数量 */
    private Long cardNumber;

    /** 价值 */
    @Excel(name = "价值")
    private BigDecimal cardPrice;

    /** 时效 */
    @Excel(name = "时效")
    private Integer cardAgeing;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 操作人 */
    @Excel(name = "操作人")
    private String createBy;

    /** 生效开始日期 */
    @Excel(name = "生效开始日期")
    private LocalDate effectiveDateStart;

    /** 生效结束日期 */
    @Excel(name = "生效结束日期")
    private LocalDate effectiveDateEnd;

    /** 生效开始时间 */
    @Excel(name = "生效开始时间")
    private LocalTime effectiveTimeStart;

    /** 生效结束时间 */
    @Excel(name = "生效结束时间")
    private LocalTime effectiveTimeEnd;


    /** 卡片使用场景 */
    @Excel(name = "卡片使用场景")
    private String cardScene;

}
