package com.feitu.titivate.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 装扮商城类型对象 attire_category
 *
 * @author feitu
 * @date 2023-10-12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttireCategory implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 装扮类型id
     */
    private Long id;

    /**
     * 装扮类型
     */
    @Excel(name = "装扮类型")
    private String attireType;

    @Excel(name = "标识")
    private String categoryUnique;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedTime;

    /**
     * 删除字段
     */
    private int isDelete;


}
