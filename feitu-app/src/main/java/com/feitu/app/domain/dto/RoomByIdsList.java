package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/12/5 17:18
 * \* Description:
 * \ 房间查询批量查询基础用户信息
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class RoomByIdsList implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 用户昵称
     */
    private String nickName;


    /**
     * 头像地址
     */
    private String avatar;


}
