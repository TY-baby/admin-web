package com.feitu.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName(value ="feitu_version")
@NoArgsConstructor
@AllArgsConstructor
public class Versioning implements Serializable {
    @TableId(value = "id")
    private String id;
    @TableField("info")
    private String info;
    @TableField("version")
    private String version;
    @TableField("path")
    private String path;
    @TableField("time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date time;
    @TableField("del_flag")
    private Integer delFlag;  // 0 使用中
    @TableField("update_v")
    private Integer updateV;
    @TableField(exist = false)
    private String fileUrl;
}
