package com.feitu.redpacket.pojo.vo;

import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import lombok.Data;

@Data
public class RedpacketRecordVO extends RedpacketRecord {
    private String nickName;
    private String avatar;
}
