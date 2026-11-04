package com.feitu.broadcast.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * 主播邀约记录对象 broadcast_invite
 *
 * @author feitu
 * @date 2023-11-11
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastInvite
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(type = IdType.AUTO)
    private Long inviteId;

    /** 主播id */
    @Excel(name = "主播id")
    @NotNull(message = "请输入主播id")
    private Long userId;

    /** 主播姓名 */
    @Excel(name = "主播姓名")
    @NotEmpty(message = "请输入主播姓名")
    @TableField(exist = false)
    private String userName;

    /** 邀约时间 */
    @Excel(name = "邀约时间",width = 30,dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


    /** 公会id */
    @Excel(name = "公会id")
    private Long guildId;

    /** 公会名称 */
    @Excel(name = "公会名称")
    @TableField(exist = false)
    private String guildName;

    /** 入会状态（0：确认中-1：已确认-2：邀约失败-3:申请-4：通过-5：拒绝） */
    //0,1,2公会邀约记录用，3,4,5主播申请记录表
    @Excel(name = "入会状态", readConverterExp = "0：确认中-1：已确认-2：邀约失败-3:申请-4：通过-5：拒绝")
    private String inviteStatus;

    /** 原因 */
    @Excel(name = "原因")
    private String inviteNotes;

    /** 私信状态 */
    @Excel(name = "私信状态")
    @TableField(exist = false)
    private String chatStatus;

    /** 确认日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "确认日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime ackTime;

    /** 主播类型 */
    @Excel(name = "主播类型")
    @NotEmpty(message = "请选择主播类型")
    private String anchorType;

    /** 是否独家 */
    @Excel(name = "是否独家")
    @NotEmpty(message = "请选择是否独家")
    private String inviteExclusive;

    /** 创建人 */
    private Long createBy;

    /** 公会头像 */
    @TableField(exist = false)
    private String guildHead;

    /** 创建人姓名 */
    @Excel(name = "创建人姓名")
    @TableField(exist = false)
    private String createName;
    /**修改时间*/
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;
    /** 成员头像 */
    @Excel(name = "成员头像")
    @TableField(exist = false)
    private String avatar;

    public BroadcastInvite(Long guildId, String inviteStatus) {
        this.guildId = guildId;
        this.inviteStatus = inviteStatus;
    }
}
