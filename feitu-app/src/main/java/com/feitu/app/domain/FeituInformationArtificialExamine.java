package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import com.feitu.system.domain.vo.InformationMQ;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;

/**
 * 个人信息人工审核对象 feitu_information_artificial_examine
 *
 * @author feitu
 * @date 2023-11-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("feitu_information_artificial_examine")
public class FeituInformationArtificialExamine implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** id */
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /** 用户id */
    @TableField("user_id")
    private Long userId;

    /** 昵称 */
    @Excel(name = "昵称")
    @TableField("nick_name")
    private String nickName;

    /** 头像地址 */
    @Excel(name = "头像地址")
    @TableField("avatar")
    private String avatar;

    /** 个人介绍 */
    @Excel(name = "个人介绍")
    @TableField("signature")
    private String signature;

    /** 相册地址 */
    @Excel(name = "相册地址")
    @TableField("albums")
    private String albums;

    /** 状态 */
    @Excel(name = "状态")
    @TableField("status")
    private String status;

    /** 逻辑删除 */
    @TableLogic(value = "0", delval = "1")
    @TableField("del_flag")
    private String delFlag;

    public FeituInformationArtificialExamine(InformationMQ informationMQ){
        this.userId = informationMQ.getId();
        this.nickName = informationMQ.getNickName();
        this.signature = informationMQ.getSignature();
        this.avatar = informationMQ.getAvatar();
        this.albums = StringUtils.join(informationMQ.getAlbums(),",");
    }
}
