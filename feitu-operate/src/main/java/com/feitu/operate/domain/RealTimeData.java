package com.feitu.operate.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 实时数据对象
 *
 * @author feitu
 * @date 2023-12-05
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RealTimeData {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Excel(name = "主播id")

    private Long anchorId;
    @Excel(name = "昵称")


    private String nickName;
    @Excel(name = "总额")

    private String total;
    @Excel(name = "公会id")

    private Long familyId;
    @Excel(name = "开始时间")

    private String startTime;
    @Excel(name = "结束时间")

    private String endTime;
    @Excel(name = "流水")

    private BigDecimal totalfindRevenue;
}
