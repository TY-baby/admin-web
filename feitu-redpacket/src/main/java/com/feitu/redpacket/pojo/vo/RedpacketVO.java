package com.feitu.redpacket.pojo.vo;

import com.feitu.redpacket.pojo.entity.Redpacket;
import lombok.Data;

@Data
public class RedpacketVO extends Redpacket {
    private String nickName;
    private String avatar;
    private String message;
    private Long collectUserId;
}
