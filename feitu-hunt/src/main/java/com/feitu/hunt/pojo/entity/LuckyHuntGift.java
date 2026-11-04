package com.feitu.hunt.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.convert.BaseConvert;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 幸运夺宝-礼物子表
 *
 * @TableName feitu_lucky_hunt_gift
 */
@TableName(value = "feitu_lucky_hunt_gift")
@Data
@Accessors(chain = true)
public class LuckyHuntGift extends BaseConvert {
    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 是否删除0否1是
     */
    @TableField(value = "deleted")
    @TableLogic
    private Integer deleted;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "u_time")
    private Date uTime;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "c_time")
    private Date cTime;

    /**
     * 礼物id
     */
    @Excel(name = "礼物id")
    @TableField(value = "gift_id")
    private Long giftId;

    /**
     * 概率
     */
    @Excel(name = "概率")
    @TableField(value = "odds")
    private BigDecimal odds;

    /**
     * 活动id
     */
    @Excel(name = "活动id")
    @TableField(value = "hunt_id")
    private Long huntId;

    /**
     * 奖品类型0礼物1兔币
     */
    @Excel(name = "奖品类型0礼物1兔币")
    @TableField(value = "type")
    private Integer type;

    /**
     * 奖品价值
     */
    @Excel(name = "奖品价格")
    @TableField(value = "price")
    private BigDecimal price;

    /**
     * 奖品名称
     */
    @Excel(name = "奖品名称")
    @TableField(value = "name")
    private String name;

    /**
     * 是否头奖0否1是
     */
    @Excel(name = "是否头奖0否1是")
    @TableField(value = "jackpot")
    private Integer jackpot;

    @TableField(value = "picture")
    private String picture;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}