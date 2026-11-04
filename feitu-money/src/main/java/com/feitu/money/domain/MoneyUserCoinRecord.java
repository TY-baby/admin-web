package com.feitu.money.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 酷币记录对象 money_user_coin_record
 *
 * @author admin
 * @date 2023-12-17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoneyUserCoinRecord
{
    private static final long serialVersionUID = 1L;

    /** 自增id */
    private Long id;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;
    /** 用户昵称 */
    @Excel(name = "昵称")
    private String nickName;
    /** 酷币数 */
    @Excel(name = "酷币数")
    private BigDecimal amount;

    /** 类型0转入1使用2获得3送礼 */
    @Excel(name = "类型0转入1使用2获得3送礼")
    private Long type;

    /** 外部业务id号 */
    @Excel(name = "外部业务id号")
    private String orderId;

    /** 添加时间 */
    private Date addTime;

    /** 添加时间 */
    private Date createTime;

}
