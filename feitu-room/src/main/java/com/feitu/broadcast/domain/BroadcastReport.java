package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 房间举报对象 broadcast_report
 *
 * @author LJ
 * @date 2023-12-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastReport
{

    /**  */
    @TableId(type = IdType.AUTO)
    private Long reportId;

    /** 举报人id */
    @Excel(name = "举报人id")
    private Long userId;

    /** 房间id */
    @Excel(name = "房间id")
    private Long roomId;

    /** 备注信息 */
    @Excel(name = "备注信息")
    private String notes;

    /** 处理状态0：未处理 1：举报成功2：举报失败 */
    @Excel(name = "处理状态", readConverterExp = "0：未处理 1：举报成功2：举报失败")
    @NotNull(message="处理状态不能为空")
    private String handleStatus;

    /** 处理备注 */
    @Excel(name = "处理备注")
    private String handleNotes;

    /** 关键字 */
    @Excel(name = "关键字")
    private String reportKey;
    @TableField(exist  = false)
    private String userName;
    @TableField(exist  = false)
    private String avatar;
    @TableField(exist  = false)
    private String sex;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;
    /** 图片列表 */
    @TableField(exist  = false)
    @ApiModelProperty("图片列表")
    private List<BroadcastReportImge> imges;
}
