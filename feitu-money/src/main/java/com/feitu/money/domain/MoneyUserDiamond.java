package com.feitu.money.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户钻石对象 money_user_diamond
 *
 * @author feitu
 * @date 2023-10-24
 */
@TableName("money_user_diamond")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyUserDiamond implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    private Long userId;
    /**
     * 用户昵称
     */
    @Excel(name = "昵称")
    @TableField(exist = false)
    private String nickName;
    /**
     * 钻石数
     */
    @Excel(name = "钻石数")
    private Long diamondNum;

    /**
     * 用户累计充值钻石数
     */
    @Excel(name = "用户累计充值钻石数")
    private Long cumulativeDiamondNum;

    /**
     * 用户累计消费钻石数
     */
    @Excel(name = "用户累计消费钻石数")
    private Long cumulativeMoney;

    /**
     * 增加时间
     */
    private Date addTime;

    /**
     * 删除时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "删除时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date deleteTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    /**
     * 操作人id
     */
    @Excel(name = "操作人id")
    private Long operId;

    /**
     * 操作人
     */
    @Excel(name = "操作人")
    private String operPerson;

    public BigDecimal getDecimalDiamondNum() {
        return new BigDecimal(diamondNum);
    }


}
