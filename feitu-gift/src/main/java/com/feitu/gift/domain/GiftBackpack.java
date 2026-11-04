package com.feitu.gift.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 礼物背包对象 gift_backpack
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiftBackpack {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 用户ID
     */
    @Excel(name = "用户ID")
    private Long userId;

    /**
     * 礼物ID
     */
    @Excel(name = "礼物ID")
    private Long giftId;
    // 礼物名称
    @TableField(exist = false)
    private String giftName;
    @TableField(exist = false)
    private String giftLittlePicture;
    @TableField(exist = false)
    private String giftPicture;

    /**
     * 礼物数量
     */
    @Excel(name = "礼物数量")
    private Long giftNum;

    /**
     * 0正常1删除
     */
    @Excel(name = "0正常1删除")
    @TableLogic
    private Long isDelete;

    /**
     * 操作人ID
     */
    @Excel(name = "操作人ID")
    private Long operId;

    /**
     * 操作人
     */
    @Excel(name = "操作人")
    private String operPerson;

    /**
     * 操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date operTime;

    /**
     * 礼物进入背包时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "礼物进入背包时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;


}
