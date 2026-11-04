package com.feitu.treasurebox.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 魔法学院地点对象 feitu_plcaedetalis
 *
 * @author feitu
 * @date 2023-11-08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Plcaedetalis
{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 地点名(每次抽奖选择的位置) */
    @Excel(name = "地点名(每次抽奖选择的位置)")
    private String plcae;

    /** 地点图片 */
    @Excel(name = "地点图片")
    private String placePic;

    /** 背面图片 */
    @Excel(name = "背面图片")
    private String blackPic;

    // 后期可能会用
    /** 当前收益倍数 */
    @Excel(name = "当前收益倍数")
    private Long earningsNum;

    /** 地点添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "地点添加时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date addTime;

    private Magicprize magicprize;

}
