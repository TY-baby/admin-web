package com.feitu.hunt.pojo.dto;

import com.feitu.hunt.pojo.entity.LuckyHunt;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LuckyHuntDTO extends LuckyHunt {
    /**
     * 抽奖次数
     */
    private Integer lotteryNum;

    /**
     * 支付方式 0兔币 1酷币
     */
    private Integer payType;

    /**
     * 用户id
     */
    private Long userId;

}
