package com.feitu.broadcast.domain;

import java.time.LocalDateTime;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 申请麦序日志对象 broadcast_serial_request_log
 *
 * @author LJ
 * @date 2023-12-08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastSerialRequestLog
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long requestLogId;

    /** 房间id */
    @Excel(name = "房间id")
    private Long roomId;

    /** 同意时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "同意时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date concurTime;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 麦序Id */
    @Excel(name = "麦序Id")
    private Long serialId;

    /** 开播id */
    @Excel(name = "开播id")
    private Long debutLogId;

    /** 下播时间 */
    @Excel(name = "下播时间")
    private LocalDateTime downTime;

    /** 同意人id */
    @Excel(name = "同意人id")
    private Long createBy;

    /** 写入日志时间 */
    @Excel(name = "写入日志时间")
    private LocalDateTime updateTime;

    /** 创建时间 */
    @Excel(name = "创建时间")
    private LocalDateTime createTime;



}
