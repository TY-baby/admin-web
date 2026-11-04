package com.feitu.lottery.domain;

import com.feitu.common.domain.GiftGiftForm;
import com.feitu.treasurebox.domain.Treasurebox;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KnapsackLottery {
    private List<Treasurebox> treasureboxes;
    private List<GiftGiftForm> boxVOS;
}
