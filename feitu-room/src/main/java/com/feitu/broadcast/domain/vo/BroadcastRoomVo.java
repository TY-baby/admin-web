package com.feitu.broadcast.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.feitu.broadcast.domain.BroadcastSerial;
import com.feitu.broadcast.domain.base.Domin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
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
public class    BroadcastRoomVo extends Domin {
    private static final long serialVersionUID = 1L;

    private String streamId;


    private Long roomId;

    /**
     * 房间标题
     */
    private String roomTitle;

    /**
     * 房间密码
     */
    private Long roomPassword;

    /**
     * 房间封面
     */
    private String roomCover;

    /**
     * 房间背景
     */
    private String roomBackground;

    /**
     * 排序
     */
    private Integer roomSort;
    /**
     * 热门
     */
    private String roomActive;

    /**
     * 公告
     */
    private String roomNotice;

    /**
     * 公会id
     */
    private Long guildId;
    /**
     * 标签id
     */
    private Long labelId;
    /**
     * 审核状态 0-待审核 1-审核通过 2-审核失败
     */
    private String roomInspect;
    /**
     * 是否禁播：0-正常 1-禁播
     */
    private String roomStatus;
    /**
     * 房间类型：0-个人厅：1-公会厅
     */
    private String roomType;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 使用人
     */
    private Long occupantId;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 用户头像
     */
    private String avatar;
    /**
     * 靓号
     */
    private Long specialValue;
    /**
     * 标签
     */
    private String labelName;
    /**
     * 是否开播：0-未播 2-开播
     */
    private String roomBrake;
    /**
     * 备注信息
     */
    private String roomNotes;
    /**
     * 公会名称
     */
    private String guildName;
    /**
     * 开播状态
     */
    private String debutStatus;
    /**
     * 麦序表
     */
    List<BroadcastSerial> list;
    private String all;
    /**
     * 开播记录id
     */
    private Long debutLogId;
    /**
     * 累计人数
     */
    private int debutActivePop;
    /**
     * 礼物数
     */
    private int gifts;
    /**
     * 粉丝数
     */
    private int fans;
    /**
     * map
     */
    private Map<String, Object> map;
    /**
     * 用户性别（0男 1女）
     */
    private String sex;

    /**
     * 头像框
     *
     */
    private String dressUp;
    /**
     * 财富等级
     *
     */
    private String wealthGrade;
    /**
     * 魅力等级
     *
     */
    private String charmGrade;

    @TableField(exist = false)
    private BigDecimal contributionSum;

}
