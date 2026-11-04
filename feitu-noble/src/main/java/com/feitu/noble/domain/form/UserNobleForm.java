package com.feitu.noble.domain.form;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

@Data
public class UserNobleForm {
    private Long nobleId; // 贵族id
    private String nobleName; // 贵族名称
    private String nobleHead; // 头饰
    private String mount; // 坐骑
    private String soundWave; // 声波
    private String nobleMedal; // 贵族勋章
    private String nobleBubble; // 贵族气泡
    private String nobleMobilization; // 进场特效
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date expirationTime;
}
