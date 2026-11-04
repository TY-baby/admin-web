package com.feitu.app.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * \* @author: Predator
 * \* Date: 2023/11/18 14:35
 * \* Description:
 * \  图片实名认证(接受参数)
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeituRealAuthImgDto implements Serializable {

    private static final long serialVersionUID = 1L;

    //用户id
    private Long id;
    //姓名
    private String name;
    //身份证号
    private String idNo;

    //正面图片
    private String front;

    //反面图片
    private String back;
}
