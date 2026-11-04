package com.feitu.common.domain;

import lombok.Data;

@Data
    public  class MessageInfo {
        private String userName;
        private String roomId;
        private String roomName;
        private String img;
        private Integer type; // 0 礼物  1 贵族  2 塔罗牌 3 宝箱 4 全服公告
        private String giftName;
        private Integer number;
        private String boxName;
        private Integer giftNumber;
        private String context; // 全服公告
    }
