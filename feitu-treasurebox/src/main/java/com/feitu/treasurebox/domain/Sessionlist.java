package com.feitu.treasurebox.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 会话列表对象 feitu_sessionlist
 *
 * @author feitu
 * @date 2023-12-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "feitu_sessionlist")
public class Sessionlist {
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private Long id;

    /**
     * 会话id
     */
    @Excel(name = "会话id")
    private String conversationId;

    /**
     * 发送人id
     */
    @Excel(name = "发送人id")
    private Long userId;

//    /** 发送人头像 */
//    @Excel(name = "发送人头像")
//    private String userPortrait;

    /**
     * 接收人id
     */
    @Excel(name = "接收人id")
    private Long recipientId;

//    /** 接收人头像 */
//    @Excel(name = "接收人头像")
//    private String recipientPortrait;

//    /** 发送人姓名+接收人姓名 */
//    @Excel(name = "发送人姓名+接收人姓名")
//    private String conversationName;

    /**
     * 消息
     */
    @Excel(name = "消息")
    private String message;

    /**
     * 未读计数
     */
    @Excel(name = "发送人未读计数")
    private Long unreadMessageCount;

    /**
     * 类型：0礼物，1图片，2文本
     */
    @Excel(name = "类型：0礼物，1图片，2文本")
    private Integer type;

    /**
     * 发送人是否删除：0否1删除
     */
    @Excel(name = "发送人是否删除：0否1删除")
    private Integer userDel;

    /**
     * 接收人受否删除：0否1删除
     */
    @Excel(name = "接收人受否删除：0否1删除")
    private Integer recipientDel;

    /**
     * 保存时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "保存时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date saveTime;

    /**
     * 未读计数
     */
    @Excel(name = "接收人未读计数")
    private Long recipientMessageCount;

}
