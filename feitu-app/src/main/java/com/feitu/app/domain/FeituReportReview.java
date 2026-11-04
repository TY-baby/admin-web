package com.feitu.app.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 举报违规审核对象 feitu_report_review
 *
 * @author feitu
 * @date 2023-10-17
 */
@TableName("feitu_report_review")
@Data
public class FeituReportReview implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Excel(name = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    @TableField("user_id")
    private Long userId;

    /**
     * 被举报用户ID
     */
    @Excel(name = "被举报用户ID")
    @TableField("reported_user_id")
    private Long reportedUserId;

    /**
     * 违规类型
     */
    @TableField("violation_type")
    private String violationType;

    /**
     * 举报图片地址
     */
    @Excel(name = "举报图片地址")
    @TableField("report_iamges_url")
    private String reportIamgesUrl;

    /**
     * 举报内容
     */
    @Excel(name = "举报内容")
    @TableField("report_content")
    private String reportContent;

    /**
     * 处理结果状态
     */
    @Excel(name = "处理结果状态")
    @TableField("processing_results")
    private String processingResults;

    /**
     * 申诉处理结果状态
     */
    @Excel(name = "申诉处理结果状态")
    @TableField("appeal_results")
    private String appealResults;

    /**
     * 惩罚结果
     */
    @Excel(name = "惩罚结果")
    @TableField("punish_result")
    private String punishResult;

    /**
     * 处理时间
     */
    @TableField("update_time")
    private Date updateTime;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 审核状态 0未审核 1审核 2申诉 3审核完成
     */
    @Excel(name = "审核状态")
    @TableField("status")
    private String status;

    /**
     * 逻辑删除
     */
    @TableLogic(value = "0", delval = "1")
    @TableField("del_flag")
    private String delFlag;

    /**
     * 违规类型
     */
    @TableField(exist = false)
    private List<String> violationTypes;
}
