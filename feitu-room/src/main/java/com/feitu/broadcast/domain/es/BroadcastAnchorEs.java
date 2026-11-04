package com.feitu.broadcast.domain.es;
/**
 *主播
 *@author LJ
 *@date 2023/11/29
 */
import com.feitu.common.annotation.MyDocument;
import com.feitu.common.annotation.MyField;
import com.feitu.common.annotation.MyId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@MyDocument(indexName = "broadcast_anchor")
public class BroadcastAnchorEs {
    /**
     * 用户id
     */
    @MyField(type = "keyword",isId = true)
    @MyId(value = "主播信息")
    private Long userId;
    /**
     * 用户姓名
     */
    @MyField(type = "text",analyzer = "ik_max_word")
    private String userName;
    /**
     * 房间id
     */
    @MyField(type = "keyword")
    private Long roomId;
    /**
     * 用户头像
     */
    @MyField(type = "text",index = false)
    private String avatar;
    /**
     * 粉丝数
     */
    @MyField(type = "integer",index = false)
    private int fans;
    /**
     * 开播状态(1：未开播 0：开播)
     */
    @MyField(type = "integer",index = false)
    private int debutStatus;
    /**
     *房间类型
     */
    private String roomType;


}
