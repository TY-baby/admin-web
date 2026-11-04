package com.feitu.redpacket.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import com.feitu.common.convert.BaseConvert;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 红包领取记录对象 feitu_redpacket_record
 *
 * @author feitu
 * @date 2024-03-04
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("feitu_redpacket_record")
public class RedpacketRecord extends BaseConvert {
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 是否删除0否1是
     */
    @Excel(name = "是否删除0否1是")
    @TableLogic
    private Long deleted;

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
     * 红包id
     */
    @Excel(name = "红包id")
    private Long redpacketId;

    /**
     * 领取人id
     */
    @Excel(name = "领取人id")
    private Long collectUserId;

    /**
     * 领取人金额
     */
    @Excel(name = "领取人金额")
    private BigDecimal collectMoney;


}
