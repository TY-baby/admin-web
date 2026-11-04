package com.feitu.lottery.domain;

import com.feitu.common.domain.GiftDTO;
import com.feitu.gift.domain.GiftGift;
import com.feitu.treasurebox.domain.Boxgift;
import lombok.Data;

import java.util.List;

@Data
public class Anchors{
    private Long anchorId;
    private String anchorName;
    private List<Boxgift> giftGift; //礼物
    private String message;
}
