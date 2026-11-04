package com.feitu.broadcast.domain.vo;

import com.feitu.broadcast.domain.BroadcastInvite;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * \* @Author: Predator
 * \* @Date: 2024/3/1 14:36
 * \* @Description:
 * \ App工会操作历史记录
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuildHistoryVo {
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户昵称
     */
    private String nickName;
    /**
     * 用户头像
     */
    private String avatar;
    /**
     * 用户原因
     */
    private String userReason;
    /**
     * 用户状态
     */
    private String status;
    /**
     * 创建时间
     */
    private LocalDateTime time;


    public GuildHistoryVo(BroadcastInvite broadcastInvite) {
        this.userId = broadcastInvite.getUserId();
        this.avatar = broadcastInvite.getAvatar();
        this.nickName = broadcastInvite.getUserName();
        this.userReason = broadcastInvite.getInviteNotes();
        this.status = broadcastInvite.getInviteStatus();
        this.time = broadcastInvite.getUpdateTime();
    }
}
