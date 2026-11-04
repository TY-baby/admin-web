package com.feitu.individuation.domain;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 青少年模式提示语对象 individuation_guardianship_prompt
 *
 * @author feitu
 * @date 2024-01-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IndividuationGuardianshipPrompt
{

    @TableId(type = IdType.AUTO)
    private Long promptId;

    /** 提示语句 */
    @Excel(name = "提示语句")
    @NotEmpty(message = "请输入提示语句")
    private String content;

    /** 单日时长 */
    @Excel(name = "单日时长")
    @NotNull(message = "请输入单日时长")
    private Integer duration;

    /** 限制开始时间 */
    @JsonFormat(pattern = "HH:mm")
    @Excel(name = "限制开始时间", width = 30, dateFormat = "HH:mm")
    @NotNull(message = "请选择限制开始时间")
    private LocalTime startTime;

    /** 限制结束时间 */
    @JsonFormat(pattern = "HH:mm")
    @Excel(name = "限制结束时间", width = 30, dateFormat = "HH:mm")
    @NotNull(message = "请选择限制结束时间")
    private LocalTime endTime;



}
