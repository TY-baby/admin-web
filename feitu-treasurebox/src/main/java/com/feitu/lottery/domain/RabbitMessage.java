package com.feitu.lottery.domain;

import com.feitu.common.domain.GiftDTO;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Treasurebox;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 宝箱抽奖rabbitmq消息对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RabbitMessage implements Serializable {

    // 宝箱id
    private Long id;

    // 用户id
    private Long userId;

//    // 给主播送礼实体类
//    private GiftDTO addGiftToAchorForm;

    // 宝箱中的奖品
    private Boxgift prize;

    private Anchors anchors;

    // 宝箱
    private Treasurebox treasurebox;

    // dto
    private TresureboxDTO tresureboxDTO;

    // 主播
    private Long anchorId;

    private Long anchorGuildId;
    private Long temp;
    private BigDecimal anchorSubtract;
    private Long snowFlakeId;
    private BigDecimal userDecimalLog;
    private BigDecimal coinLog;
    private Long guildId;

//    private List<BoxGiftFrom> boxGiftFroms;

//    private List<BoxVO> vos;

    public RabbitMessage(Long id, Long userId, Boxgift prize, Treasurebox treasurebox, TresureboxDTO tresureboxDTO, Long anchorId) {
        this.id = id;
        this.userId = userId;
        this.prize = prize;
        this.treasurebox = treasurebox;
        this.tresureboxDTO = tresureboxDTO;
        this.anchorId = anchorId;
    }

    public RabbitMessage(Long id, Long userId, Anchors anchors, Treasurebox treasurebox, TresureboxDTO tresureboxDTO, Long anchorId,Long anchorGuildId,Long temp,BigDecimal anchorSubtract,Long snowFlakeId,BigDecimal userDecimalLog,BigDecimal coinLog,Long guildId) {
        this.id = id;
        this.userId = userId;
        this.anchors = anchors;
        this.treasurebox = treasurebox;
        this.tresureboxDTO = tresureboxDTO;
        this.anchorId = anchorId;
        this.anchorGuildId = anchorGuildId;
        this.temp = temp;
        this.anchorSubtract = anchorSubtract;
        this.snowFlakeId = snowFlakeId;
        this.userDecimalLog = userDecimalLog;
        this.coinLog = coinLog;
        this.guildId = guildId;
    }
}
