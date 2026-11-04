package com.feitu.gift.domain.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContributeForm {
    private Long id;
    private Long debutLogId;
    private Long userId;
    private String userNickName;
    private String userAvatar;
    private BigDecimal contributeSum; // 贡献值
    public ContributeForm(Long debutLogId, Long userId, BigDecimal contributeSum){
        this.debutLogId = debutLogId;
        this.userId = userId;
        this.contributeSum = contributeSum;
    }
}
