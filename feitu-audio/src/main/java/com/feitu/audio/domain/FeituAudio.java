package com.feitu.audio.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 录音对象 feitu_audio
 *
 * @author feitu
 * @date 2024-02-21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeituAudio
{
    private static final long serialVersionUID = 1L;

    /** 录音id */
    private Long audioId;

    /** 录音图片 */
    @Excel(name = "录音图片")
    private String audioImg;
    private String audioPath;

    /** 录音标题 */
    @Excel(name = "录音标题")
    private String audioTitle;

    /** 音频标签id */
    @Excel(name = "音频标签id")
    private Long audioKindId;

    /** 音频描述 */
    @Excel(name = "音频描述")
    private String audioDescribe;

    /** 录音创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "录音创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date audioCreateTime;

    /** 音频时长 */
    @Excel(name = "音频时长")
    private Integer audioTime;

    /** 音频状态（0未发布，1发布） */
    @Excel(name = "音频状态", readConverterExp = "0=未发布，1发布")
    private Integer audioStatus;

    /** 删除（0删除，1使用） */
    @Excel(name = "删除", readConverterExp = "0=删除，1使用")
    private Integer isDelete;

    @Excel(name = "用户ID")
    private Long userId;


}
