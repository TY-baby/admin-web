package com.feitu.money.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 用户收益兑换兔币记录
 * @TableName money_anchor_exchange_log
 */
@TableName(value ="money_anchor_exchange_log")
@Data
public class MoneyAnchorExchangeLog implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 兑换金额
     */
    @TableField(value = "money")
    private BigDecimal money;

    /**
     * 兑换时间
     */
    @TableField(value = "create_time")
    private Date createTime;

    /**
     * 逻辑删除 0正常 1删除
     */
    @TableField(value = "del_flag")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}