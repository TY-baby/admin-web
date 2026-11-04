package com.feitu.lottery.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 房间（直播间）对象 broadcast_room
 *
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRoom
{
    private static final long serialVersionUID = 1L;
    @TableId(type = IdType.UUID)
    private Long roomId;

    /** 房间标题 */
    private String roomTitle;

    /** 使用人 */
    private Long occupantId;

    /** 房间密码 */
    private Long roomPassword;

    /** 房间封面 */
    private String roomCover;

    /** 房间背景 */
    private String roomBackground;

    /** 排序 */
    private Integer roomSort;
    /** 热门 */
    private String roomActive;

    /** 公告 */
    private String roomNotice;

    /** 公会id */
    private Long guildId;
    /** 标签id */
    private Long labelId;
    /** 标签 */
    @TableField(exist = false)
    private Long labelName;
    /** 审核状态 0-待审核 1-审核通过 2-审核失败*/
    private String roomInspect;
    /** 是否禁播：0-正常 1-禁播 */
    private String roomStatus;
    /** 房间类型：0-个人厅：1-公会厅 */
    private String roomType;
    /** 是否开播：0-未播 2-开播 */
    private String  roomBrake;
    /** 备注信息 */

    private String  roomNotes;
    /** 公会名称*/
    @TableField(exist = false)
    private String guildName;
    /** 房间靓号*/
    @TableField(exist = false)
    public String specialValue;


    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 创建人
     */
    private Long createBy;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    /**
     * 修改人
     */
    private Long updateBy;

    /**
     * 注销状态
     */
    @TableLogic
    private Integer delFlag;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;

    public BroadcastRoom(Long roomId, Long occupantId){
        this.roomId=roomId;
        this.occupantId=occupantId;
    }
}
