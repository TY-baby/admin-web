
package com.feitu.broadcast.domain.dto;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.broadcast.domain.BroadcastReportImge;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 房间举报对象 broadcast_report
 *
 * @author LJ
 * @date 2023-12-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastReportDto
{

    /**  */
    @TableId
    private Long reportId;

    /** 举报人id */
    @Excel(name = "举报人id")
    @ApiModelProperty("举报人id")
    @NotNull(message = "请回传举报人id")
    private Long userId;

    /** 房间id */
    @Excel(name = "房间id")
    @ApiModelProperty("房间id")
    @NotNull(message = "请回传房间id")
    private Long roomId;

    /** 备注信息 */
    @Excel(name = "备注信息")
    @ApiModelProperty("举报信息")
    private String notes;

    /** 处理状态（0：未处理 1：已处理） */
    @Excel(name = "处理状态", readConverterExp = "0=：未处理,1=：已处理")
    private String handleStatus;

    /** 处理备注 */
    @Excel(name = "处理备注")
    private String handleNotes;

    /** 关键字 */
    @Excel(name = "关键字")
    @ApiModelProperty("关键字")
    @NotNull(message = "请回传关键字")
    private String reportKey;
    /** 图片列表 */
    @Excel(name = "图片列表")
    @ApiModelProperty("图片列表")
    private List<BroadcastReportImge> imges;


    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

}
