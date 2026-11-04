package com.feitu.noble.domain;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 贵族特权对象 noble_privilege
 *
 * @author feitu
 * @date 2023-11-03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoblePrivilege implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 特权id */
    private Long privilegeId;

    /** 特权名称 */
    @Excel(name = "特权名称")
    private String privilegeName;

    /** 状态 */
    @Excel(name = "状态")
    private Integer status;

    /** delete */
    @Excel(name = "delete")
    private Integer isDelete;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;



}
