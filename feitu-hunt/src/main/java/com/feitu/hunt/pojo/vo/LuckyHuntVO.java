package com.feitu.hunt.pojo.vo;

import com.feitu.hunt.pojo.entity.LuckyHunt;
import lombok.Data;

import java.util.List;

@Data
public class LuckyHuntVO extends LuckyHunt {

    /**
     * 活动礼物
     */
    private List<LuckyHuntGiftVO> giftVOS;
}
