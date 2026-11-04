package com.feitu.broadcast.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 房间举报图片管理对象 broadcast_report_imge
 *
 * @author LJ
 * @date 2023-12-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastReportImge
{


    /** $column.columnComment */
    private Long imgeId;

    /** 图片地址 */
    @Excel(name = "图片地址")
    private String url;

    /** 举报id */
    @Excel(name = "举报id")
    private Long reportId;



}
