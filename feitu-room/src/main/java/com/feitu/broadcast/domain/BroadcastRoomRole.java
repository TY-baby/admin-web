package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.feitu.broadcast.domain.base.Domin;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 房间角色对象 broadcast_room_role
 * 
 * @author LJ
 * @date 2023-10-18
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRoomRole   extends Domin
{
    private static final long serialVersionUID = 1L;

    /**  */
    @TableId(type = IdType.AUTO)
    private Long roomRoleId;

    /** 角色名 */
    @Excel(name = "角色名")
    private String roomRoleName;

    /** 状态 */
    @Excel(name = "状态")
    private String roomStatus;

    /** 角色标识 */
    @Excel(name = "角色标识")
    private String roomRoleKey;
    /** 权限组 */
    @TableField(exist=false)
    private List<Long> authorityIds;

}
