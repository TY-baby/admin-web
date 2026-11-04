package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.broadcast.domain.dto.BroadcastCardDto;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;

/**
 * 公会热门卡关联对象 broadcast_guild_card
 *
 * @author feitu
 * @date 2023-11-16
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastGuildCard
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    @TableId(type= IdType.AUTO)
    private Long guildCardId;

    /** 卡池id */
    @Excel(name = "卡池id")
    @NotNull(message = "卡池ID不能为空")
    private Long cardId;

    /** 公会id */
    @Excel(name = "公会id")
    @NotNull(message = "请输入公会ID")
    private Long guildId;

    /** 卡片总数 */
    @Excel(name = "卡片总数")
    @NotNull(message = "请输入赠送卡片数量")
    private int cardTotal;

    /** 卡片使用数 */
    @Excel(name = "卡片使用数")
    private int cardSed;

    /** 获取途径（0：赠送-1：购买） */
    @Excel(name = "获取途径", readConverterExp = "0=：赠送-1：购买")
    @NotNull(message="获取途径不能为空")
    private String cardAccess;

    /** 操作人 */
    @Excel(name = "操作人")
    private Long createBy;
    /** 修改人 */
    @Excel(name = "修改人")
    private Long updateBy;

    /** 创建时间 */
    @Excel(name = "创建时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT )
    private LocalDateTime createTime;

    /** 修改时间 */
    @Excel(name = "修改时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.UPDATE )
    private LocalDateTime updateTime;


    /** 热门卡对象 */
    @TableField(exist = false)
    private BroadcastCardVo broadcastCardVo;

    /** 热门卡名 */
    @Excel(name = "热门卡名")
    @TableField(exist = false)
    private String cardName;

    /** 时效 */
    @Excel(name = "时效")
    @TableField(exist = false)
    private Integer cardAgeing;

    /** 生效开始日期 */
    @Excel(name = "生效开始日期")
    @TableField(exist = false)
    private LocalDate effectiveDateStart;

    /** 生效结束日期 */
    @Excel(name = "生效结束日期")
    @TableField(exist = false)
    private LocalDate effectiveDateEnd;

    /** 生效开始时间 */
    @Excel(name = "生效开始时间")
    @TableField(exist = false)
    private LocalTime effectiveTimeStart;

    /** 生效结束时间 */
    @Excel(name = "生效结束时间")
    @TableField(exist = false)
    private LocalTime effectiveTimeEnd;

    /** 卡片使用场景 */
    @Excel(name = "卡片使用场景")
    @TableField(exist = false)
    private String cardScene;
    /** 公会名 */
    @TableField(exist = false)
    private String guildName;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;
}
