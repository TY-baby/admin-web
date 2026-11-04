package com.feitu.system.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 后台用户和app用户关联表
 * @TableName sys_back_connect_app
 */
@TableName(value ="sys_back_connect_app")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysBackConnectApp implements Serializable {
    /**
     *
     */
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;

    /**
     * app用户id
     */
    @TableField(value = "user_app_id")
    private Long userAppId;

    /**
     * 后台用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 逻辑删除
     */
    @TableField(value = "del_flag")
    @TableLogic(value = "0", delval = "1")
    private String delFlag;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public SysBackConnectApp(Long userAppId, Long userId){
        this.userAppId = userAppId;
        this.userId = userId;
    }

}
