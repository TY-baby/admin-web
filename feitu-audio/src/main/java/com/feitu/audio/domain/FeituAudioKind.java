package com.feitu.audio.domain;

import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 录音类型对象 feitu_audio_kind
 *
 * @author feitu
 * @date 2024-02-21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeituAudioKind
{
    private static final long serialVersionUID = 1L;

    /** 音频标签id */
    private Long audioKindId;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String kindName;

    /** 删除（0删除，1使用） */
    @Excel(name = "删除", readConverterExp = "0=删除，1使用")
    @NotNull(message="删除不能为空")
    private String isDelete;



}
