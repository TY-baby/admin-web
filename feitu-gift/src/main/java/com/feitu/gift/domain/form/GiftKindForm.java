package com.feitu.gift.domain.form;

import com.feitu.common.domain.GiftGiftForm;
import lombok.Data;

import java.util.List;

@Data
public class GiftKindForm {
    private Long id;
    private String kindName;
    private List<GiftGiftForm> giftList;
}
