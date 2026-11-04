package com.feitu.broadcast.domain.vo;

import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 房间黑名单对象 broadcast_blacklist
 *
 * @author LJ
 * @date 2023-12-26
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastBlacklistVo extends Domin
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long blacklistId;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 用户名称 */
    private String userName;
    /** 用户头像 */
    private String avatar;

    /** 房间名称 */
    @Excel(name = "房间名称")
    private Long roomId;

    /** 备注 */
    @Excel(name = "备注")
    private String blacklistNotes;





}
