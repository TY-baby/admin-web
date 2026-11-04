package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.jsonschema.JsonSerializableSchema;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 推热门记录（卡片使用记录）对象 broadcast_card_using_log
 *
 * @author LJ
 * @date 2023-11-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCardUsingLog {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(type = IdType.AUTO)
    private Long cardUsingId;

    /**
     * 房间ID
     */
    @Excel(name = "房间ID")
    private Long roomId;

    /**
     * 房间标题
     */
    @TableField(exist = false)
    private String roomTitle;
    /**
     * 公会名称
     */
    @TableField(exist = false)
    private String guildName;
    /**
     * 热门卡名称
     */
    @TableField(exist = false)
    private String cardName;

    /**
     * 公会id
     */
    @Excel(name = "公会id")
    private Long guildId;

    /**
     * 卡片id
     */
    @Excel(name = "卡片id")
    private Long cardId;

    /**
     * 创建时间
     */
    @Excel(name = "创建时间")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /**
     * 多条件查询
     */
    @Excel(name = "多条件查询")
    @TableField(exist = false)
    private String multiCondition;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private Map<String, Object> params;

    /**
     * 公会热门卡
     */
    @Excel(name = "公会热门卡Id")
    @TableField(exist = false)
    private Long guildCardId;

}
