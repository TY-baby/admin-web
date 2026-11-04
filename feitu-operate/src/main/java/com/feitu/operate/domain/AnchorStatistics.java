package com.feitu.operate.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnchorStatistics {
    @Excel(name = "主播id")
    private Long anchorId;
    @Excel(name = "昵称")
    private String nickName;

    private Boolean isFamily;
    @Excel(name = "总流水")

    private BigDecimal totalValue;
    @Excel(name = "麦上")

    private BigDecimal onMicrophoneValue;
    @Excel(name = "麦下")

    private BigDecimal offMicrophoneValue;
}
