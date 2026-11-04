package com.feitu.redpacket.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.convert.BaseConvert;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 发送红包对象 feitu_redpacket
 *
 * @author feitu
 * @date 2024-03-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("feitu_redpacket")
public class Redpacket extends BaseConvert {
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 是否删除0否1是
     */
    @Excel(name = "是否删除0否1是")
    @TableLogic
    private Integer deleted;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date uTime;

    /**
     * 直播间id
     */
    @Excel(name = "直播间id")
    private Long roomId;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    private Long userId;

    /**
     * 红包类型0口令1手机2倒计时
     */
    @Excel(name = "红包类型0口令1手机2倒计时")
    private Integer packetType;

    /**
     * 支付类型0兔币1酷币
     */
    @Excel(name = "支付类型0兔币1酷币")
    private Integer payType;

    /**
     * 红包金额
     */
    @Excel(name = "红包金额")
    private BigDecimal money;

    /**
     * 红包个数
     */
    @Excel(name = "红包个数")
    private Integer num;

    /**
     * 玩法说明
     */
    @Excel(name = "玩法说明")
    private String instruction;

    /**
     * 口令
     */
    @Excel(name = "口令")
    private String password;

    @Excel(name = "过期时间")
    private Date expireTime;

    @Excel(name = "是否过期0否1是")
    private Integer expired;

}
