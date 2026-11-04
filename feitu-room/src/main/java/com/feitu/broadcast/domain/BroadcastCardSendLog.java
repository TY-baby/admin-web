package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 热门卡赠送记录对象 broadcast_card_send_log
 *
 * @author LJ
 * @date 2023-11-18
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCardSendLog
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long cardSendId;

    /** 卡池id */
    private Long cardId;

    /** 公会id */
    private Long guildId;

    /** 赠送数量 */
    @Excel(name = "赠送数量")
    private int sendNumber;

    /** 获取方式（0：赠送-1：购买） */
    @Excel(name = "获取方式", readConverterExp = "0=：赠送-1：购买")
    @NotNull(message="获取方式不能为空")
    private String cardAccess;

    /** 操作人 */
    @Excel(name = "操作人")
    private Long createBy;

    /** 创建时间 */
    @Excel(name = "创建时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 操作人姓名 */
    @Excel(name = "操作人姓名")
    @TableField(exist = false)
    private String userName;
    /** 公会名称 */
    @Excel(name = "公会名称")
    @TableField(exist = false)
    private String guildName;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;


}
