package com.feitu.broadcast.domain.es;


import com.feitu.common.annotation.MyDocument;
import com.feitu.common.annotation.MyField;
import com.feitu.common.annotation.MyId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.elasticsearch.annotations.Document;
/**
 *房间
 *@author LJ
 *@date 2023/11/29
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@MyDocument(indexName = "broadcast_room")
public class BroadcastRoomEs {
    @MyField(type = "keyword",isId = true)
    @MyId(value = "房间信息")
    private Long roomId;

    /** 房间标题 */
    @MyField(type = "text", analyzer = "ik_max_word",copyTo = "all")
    private String roomTitle;

    /** 使用人 */
    @MyField(type = "keyword")
    private Long occupantId;

    /** 房间封面 */
    @MyField(type = "text",index = false)
    private String roomCover;
    /** 热门 */
    @MyField(type = "text",index = false)
    private String roomActive;

    /** 公告 */
    @MyField(type = "text",analyzer = "ik_max_word",copyTo = "all")
    private String roomNotice;

    /** 标签 */
    @MyField(type = "text",analyzer = "ik_max_word",copyTo = "all")
    private String labelName;

    /** 房间类型：0-个人厅：1-公会厅 */
    @MyField(type = "keyword")
    private String roomType;

    /** 备注信息 */
    @MyField(type = "text",analyzer = "ik_max_word",copyTo = "all")
    private String  roomNotes;

    /** 公会名称*/
    @MyField(type = "text",analyzer = "ik_max_word",copyTo = "all")
    private String guildName;

    /** 靓号*/
    @MyField(type = "text",analyzer = "ik_max_word",copyTo = "all")
    private Long specialValue;

    /** 非实体中的属性，用于实现es一个关键词匹配多个属性里的参数*/
    @MyField(type = "text",analyzer = "ik_max_word")
    public String all;
    /**
     * 开播状态
     */
    @MyField(type = "integer",index = false)
    private int debutStatus;

    /**
     * 累计人数
     */
    @MyField(type = "integer",index = false)
    private int debutActivePop;

    public BroadcastRoomEs(Long roomId, String roomTitle, Long occupantId, String roomCover, String roomActive, String roomNotice, String labelName) {
        this.roomId = roomId;
        this.roomTitle = roomTitle;
        this.occupantId = occupantId;
        this.roomCover = roomCover;
        this.roomActive = roomActive;
        this.roomNotice = roomNotice;
        this.labelName = labelName;
    }
}