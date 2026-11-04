package com.feitu.app.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.feitu.common.annotation.Excel;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 举报违规审核对象 feitu_report_review
 *
 * @author feitu
 * @date 2023-10-17
 */
@Data
@JsonInclude() //序列化后为 无有效值的属性 也参与序列化
public class FeituReportReviewDto {

    /**
     * id
     */
    @Excel(name = "id")
    private Long id;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    private Long userId;

    /**
     * 被举报用户ID
     */
    @Excel(name = "被举报用户ID")
    private Long reportedUserId;

    /**
     * 违规类型
     */
    private String violationType;

    /***
     * 图片地址
     **/
    private String reportIamgesUrl;

    /**
     * 举报图片地址
     */
    @Excel(name = "举报图片地址")
    private String[] reportIamgesUrls;

    /**
     * 举报内容
     */
    @Excel(name = "举报内容")
    private String reportContent;

    /**
     * 初次处理结果
     */
    @Excel(name = "初次处理结果")
    private String processingResults;

    /***
     *	 申诉处理结果
     **/
    @Excel(name = "申诉处理结果")
    private String appealResults;

    /**
     * 惩罚结果
     */
    @Excel(name = "惩罚结果")
    private String punishResult;

    /**
     * 处理时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 审核状态
     */
    @Excel(name = "审核状态")
    private String status;

    /**
     * 违规类型
     */
    private List<String> violationTypes;
}
