package com.feitu.board.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 周榜对象 board_weekly
 *
 * @author feitu
 * @date 2023-10-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardWeekly
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 开始日期 */
    private String startDate;

    /** 截止日期 */
    private String endDate;

    /** 排行榜数据 */
    private String boardData;

    /** $column.columnComment */
    private String addTime;

    /** 类型 */
    private Long type;



}
