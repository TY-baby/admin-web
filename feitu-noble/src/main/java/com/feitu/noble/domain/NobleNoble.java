package com.feitu.noble.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 贵族对象 noble_noble
 *
 * @author feitu
 * @date 2023-11-03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NobleNoble implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 贵族id */
    private Long nobleId;

    /** 贵族名称 */
    @Excel(name = "贵族名称")
    private String nobleName;

    @Excel(name = "唯一标识")
    private String nobleUnique;

    /** 头像 */
    @Excel(name = "头像")
    private String nobleHead;

    /** 勋章 */
    @Excel(name = "勋章")
    private String nobleMedal;

    /** 气泡 */
    @Excel(name = "气泡")
    private String nobleBubble;

    /** 进场特效 */
    @Excel(name = "进场特效")
    private String nobleMobilization;

    @Excel(name = "坐骑")
    private String nobleMount;

    private String soundWave;// 音浪

    /** 贵族价格 */
    @Excel(name = "贵族价格")
    private BigDecimal noblePrice;

    /** 有效期 */
    @Excel(name = "有效期")
    private String nobleLifespan;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 删除 */
    @Excel(name = "删除")
    private Integer isDelete;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;

    private Long categoryId;

    private List<NoblePrivilege> noblePrivileges; // 特权

    private String nobleAttireShopId;



}
