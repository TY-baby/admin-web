package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNull;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 公会成员 broadcast_member
 *
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastMember
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long memberId;

    /** 成员 */
    @Excel(name = "成员")
    @TableField(exist = false)
    private String userName;

    /** 成员Id */
    @Excel(name = "成员Id")
    private Long userId;

    /** 公会 */
    @Excel(name = "公会")
    @TableField(exist = false)
    private String guildName;

    /** 公会 Id*/
    @Excel(name = "公会")
    @NotEmpty(message = "请选择要加入的公会")
    private Long guildId;

    /** 房间 Id*/
    @Excel(name = "房间")
    private Long roomId;

    /** 房间标题*/
    @Excel(name = "房间标题")
    @TableField(exist = false)
    private String roomTitle;


    /** 角色 */
    @Excel(name = "角色")
    @TableField(exist = false)
    private String roleName;


    /** 角色id */
    @Excel(name = "角色id")
    private Long roleId;
    /** 角色标识 */
    @Excel(name = "角色标识")
    @TableField(exist = false)
    private Long roomRoleKey;
    /** 成员头像 */
    @Excel(name = "成员头像")
    @TableField(exist = false)
    private String avatar;
    /** 成员电话号码 */
    @Excel(name = "成员电话号码")
    @TableField(exist = false)
    private String phonenumber;
    /** 成员性别 */
    @Excel(name = "成员性别")
    @TableField(exist = false)
    private String sex;

    /** 加入时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "加入时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 合同类型 */
    @Excel(name = "合同类型")
    private String contractType;

    /** 是否独家 */
    @Excel(name = "是否独家")
    private String inviteExclusive;

    /** 经纪人 */
    @Excel(name = "经纪人")
    private Long brokerId;

    /** 主播类型 */
    @Excel(name = "主播类型")
    private String anchorType;

    @TableField("del_flag")
    @TableLogic(value = "0",delval = "1")
    private String delFlag;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist  = false)
    private Map<String, LocalDateTime> params=new HashMap<String, LocalDateTime>();




}
