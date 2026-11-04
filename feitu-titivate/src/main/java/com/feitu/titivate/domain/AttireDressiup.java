package com.feitu.titivate.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户装扮记录对象 attire_dressiup
 *
 * @author feitu
 * @date 2023-10-12
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttireDressiup implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 装扮记录id */
    private Long id;
    /** 用户 */
    @Excel(name = "用户")
    private Long userId;

    private String userName;
    /** 装扮 */
    @Excel(name = "装扮")
    private Long myattireId;

    private String myattireName; //用户操作装扮的名字，装扮名字

    /** 装扮类型 */
    @Excel(name = "装扮类型")
    private Long categoryId;

    private String categoryName; //装扮类型名


    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedTime;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate1;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate2;
    public AttireDressiup(Long id,Long userId,Long myattireId,Long categoryId,Date createdTime){
        this.id = id;
        this.userId = userId;
        this.myattireId = myattireId;
        this.categoryId = categoryId;
        this.createdTime = createdTime;
    }

}
