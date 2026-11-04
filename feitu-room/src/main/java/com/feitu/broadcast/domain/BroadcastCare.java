package com.feitu.broadcast.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 关注对象 broadcast_care
 * 
 * @author LJ
 * @date 2023-10-14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastCare
{
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.UUID)
    private Long careId;

    /** 粉丝id（用户id） */
    @Excel(name = "粉丝")
    private Long fansId;

    /** 主播id（用户id） */
    @Excel(name = "主播")
    private Long anchorId;

    /** 关注时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "关注时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;



}
