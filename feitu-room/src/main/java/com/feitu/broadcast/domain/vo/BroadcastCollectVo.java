package com.feitu.broadcast.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 收藏对象 broadcast_collect
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCollectVo
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.UUID)
    private Long collectId;

    /** 用户id */
    private Long userId;
    /** 用户名 */
    private String userName;
    /** 用户性别 */
    private String sex;
    /** 用户头像 */
    private String avatar;

    /** 房号id */
    private Long roomId;

    /** 房号标题 */
    private String roomTitle;

    /** 收藏时间 */
    private Date createTime;

    /** 收藏状态（0-收藏，1-取消收藏） */
    private String collectType;

    /** 修改时间 */
    private Date updateTime;


}
