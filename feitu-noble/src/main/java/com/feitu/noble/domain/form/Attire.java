package com.feitu.noble.domain.form;

import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude
public class Attire {
    private String headwear; //头饰
    private String mount;//坐骑
    private String bubble;//气泡
    private List<String> bubbles;//气泡
    private String mobilization;//进场特效
    private String soundWave;// 音浪

}
