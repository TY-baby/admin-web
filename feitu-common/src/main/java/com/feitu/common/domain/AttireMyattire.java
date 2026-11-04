package com.feitu.common.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 我的装扮对象 attire_myattire
 *
 * @author feitu
 * @date 2023-10-12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttireMyattire implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 拥有装扮id */
    private Long id;

    /** 用户 */
    @Excel(name = "用户")
    private Long userId;
    // 用户名
    private String userName;
    /** 装扮 */
    @Excel(name = "装扮")
    private Long shopId;


    // 装扮名称
    private String shopName;
    //装扮图片
    private String shopImg; //展示字段 默认头饰
    private String shopImgSvga; // 坐骑svga

    private String mount; //坐骑
    private List<String> bubbles; // 气泡
    private String soundWave; // 音浪

    /** 装扮类型 */
    @Excel(name = "装扮类型")
    private Long categoryId;

    // 装扮类型名
    private String attireType;
    private String categoryUnique;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;

    /** 过期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "过期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expireTime;
    /**
     * 逻辑删除
     */
    private int isDelete;
    // 状态，(0=未使用，1=使用)
    private int status;

}
