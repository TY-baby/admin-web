package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 角色权限对象 broadcast_room_role_authority
 *
 * @author feitu
 * @date 2023-10-21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastRoomRoleAuthority {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @TableId(type= IdType.AUTO)
    private Long roleAuthorityId;

    /**
     * 角色id
     */
    @Excel(name = "角色id")
    private Long roleId;

    /**
     * 权限id
     */
    @Excel(name = "权限id")
    private Long authorityId;

    public BroadcastRoomRoleAuthority(Long roleId, Long authorityId) {
        this.roleId = roleId;
        this.authorityId = authorityId;
    }


}
