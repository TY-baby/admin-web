package com.feitu.trends.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 动态对象 trends__trends
 *
 * @author feitu
 * @date 2023-10-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrendsMedia implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long mediaId; // 媒体id
    private String mediaPath; // 媒体路径
    private Long typeId; // 媒体类型
    private Long userId; // 上传人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createdTime; // 媒体创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "动态更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime; // 媒体更新时间
    public TrendsMedia(Long mediaId,String mediaPath,Long typeId,Long userId){
        this.mediaId = mediaId;
        this.mediaPath = mediaPath;
        this.typeId = typeId;
        this.userId = userId;

    }




}
