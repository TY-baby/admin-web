package com.feitu.board.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 日榜对象 board_daily
 *
 * @author feitu
 * @date 2023-10-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardDaily {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 日期
     */
    private String date;

    /**
     * 排行榜数据
     */
    private String boardData;

    /**
     * $column.columnComment
     */
    private String addTime;

    /**
     * 0用户 1主播
     */
    private Long type;


}
