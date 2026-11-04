package com.feitu.broadcast.domain.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 收藏对象 broadcast_collect
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCollectDto  implements Serializable
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.UUID)
    private Long collectId;

    /** 用户id */
    private Long userId;
    /** 用 */
    private String userName;

    /** 房号id */
    private Long roomId;

    /** 房号id */
    private String roomTitle;

    /** 收藏时间 */
    private Date createTime;

    /** 收藏状态（0-收藏，1-取消收藏） */
    private String collectType;

    /** 修改时间 */
    private Date updateTime;

    /** 公会ID */
    @TableField(exist  = false)
    private Long guildId;

    /** 请求参数 */
    @TableField(exist  = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;


}
