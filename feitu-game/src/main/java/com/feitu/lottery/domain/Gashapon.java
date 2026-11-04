package com.feitu.lottery.domain;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 扭蛋机实体类对象 feitu_gashapon
 *
 * @author feitu
 * @date 2023-11-22
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Gashapon implements Serializable {

    /**
     * 主键id
     */
    private Long id;

    /**
     * 扭蛋机名
     */
    private String gashaponName;

    /**
     * 扭蛋机颜色
     */
    private String color;

    /**
     * 扭蛋机图片
     */
    private String pic;

    /**
     * 自定义倍数
     */
    private BigDecimal userDefined;

    /**
     * 初始倍数
     */
    private Long originalDefined;

    /**
     * 概率
     */
    private BigDecimal probability;

    private BigDecimal maxBigDecimal;


    // 从 JSONObject 创建 Gashapon 实例的静态方法
    public static Gashapon fromJson(JSONObject jsonObject) {
        Long id = jsonObject.getLong("id");
        String gashaponName = jsonObject.getString("gashaponName");
        String color = jsonObject.getString("color");
        String pic = jsonObject.getString("pic");
        BigDecimal userDefined = jsonObject.getBigDecimal("userDefined");
        Long originalDefined = jsonObject.getLong("originalDefined");
        BigDecimal probability = jsonObject.getBigDecimal("probability");
        BigDecimal maxBigDecimal = jsonObject.getBigDecimal("maxBigDecimal");
        return new Gashapon(id, gashaponName, color,pic,userDefined,originalDefined,probability,maxBigDecimal);
//        return null;
    }

}
