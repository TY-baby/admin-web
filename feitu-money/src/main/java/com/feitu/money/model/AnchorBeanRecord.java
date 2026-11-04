package com.feitu.money.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnchorBeanRecord {
//    private Long id;
    private Long userId;
    private String userNickName;
    private Long anchorId;
    private Long familyId;
    private Long liveRoomId;
    private BigDecimal amount;
    private String time;
    private Long orderId;
//    private Integer receiveType;
    private Long type;
//    private String addTime;
//    private Integer mode;
}
