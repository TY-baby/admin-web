package com.feitu.treasurebox.domain;

import com.feitu.common.core.domain.entity.SysUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 装载数据库用
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysNocticeVO implements Serializable {

    /** 公告标题 */
    private String noticeTitle;

    /** 公告类型（1通知 2公告） */
    private String noticeType;

    /** 公告内容 */
    private String noticeContent;

    /** 公告状态（0正常 1关闭） */
    private String status;

    /** 创建者 */
    private String createBy;

    /** 修改时间 */
    private Date updateTime;

    /** 备注 */
    private String remark;

    /** 消息通知发布者实体类 */
    private SysUser sysUser;

}
