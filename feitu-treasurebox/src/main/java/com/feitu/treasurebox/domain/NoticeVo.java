package com.feitu.treasurebox.domain;

import com.feitu.common.core.domain.entity.SysUser;
import lombok.Data;

import java.io.Serializable;

/**
 * 系统通知返回给前端时间戳和通知内容去除p标签用
 */
@Data
public class NoticeVo implements Serializable {


    /** 公告标题 */
    private String noticeTitle;

    /** 公告类型（1通知 2公告） */
    private String noticeType;

    /** 公告内容 */
    private String noticeContent;

    /** 公告状态（0正常 1关闭） */
    private String status;

    private String createBy;

    private Long updateTime;

    private String remark;

    private SysUser sysUser;

}
