package com.feitu.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2024/1/23 11:27
 * \* Description:
 * \ 相应实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastGuildExitDto {
    /**
     * 编号
     */
    private Long id;

    /**
     * 工会id
     */
    private Long guildId;

    /**
     * 工会名称
     */
    private String guildName;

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
     * 用户退出原因
     */
    private String userReason;

    /**
     * 用户退出备注材料
     * */
    private String remarks;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 状态
     */
    private String status;

    /**
     * 拒绝原因
     */
    private String reason;

}
