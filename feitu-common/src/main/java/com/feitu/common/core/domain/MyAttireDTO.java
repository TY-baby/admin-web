package com.feitu.common.core.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude
public class MyAttireDTO {
    private String headwear; //头饰
    private String mount;//坐骑
    private String bubble;//坐骑
    private List<String> bubbles;//气泡
    private String mobilization;//进场特效
    private String soundWave;// 音浪

    @Override
    public String toString() {
        return "{" +
                "headwear:'" + headwear + "\'" +
                ", mount:'" + mount + "\'" +
                ", bubbles:" + bubbles +
                ", mobilization:'" + mobilization + "\'" +
                ", soundWave:'" + soundWave + "\'" +
                "}";
    }

}
