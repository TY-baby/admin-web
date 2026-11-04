package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituReportReview;
import com.feitu.app.domain.dto.FeituReportReviewDto;

import java.util.List;

/**
 * 举报违规审核Service接口
 * 
 * @author feitu
 * @date 2023-10-17
 */
public interface IFeituReportReviewService extends IService<FeituReportReview>
{
    /**
     * 查询举报违规审核
     * 
     * @param id 举报违规审核主键
     * @return 举报违规审核
     */
    public FeituReportReview selectFeituReportReviewById(Long id);

    /**
     * 查询举报违规审核列表
     * 
     * @param feituReportReview 举报违规审核
     * @return 举报违规审核集合
     */
    public List<FeituReportReviewDto> selectFeituReportReviewList(FeituReportReview feituReportReview);

    /**
     * 查询举报违规历史列表
     *
     * @param feituReportReview 举报违规审核历史
     * @return 举报违规审核历史集合
     */
    List<FeituReportReviewDto> selectFeituReviewHistoryList(FeituReportReview feituReportReview);

    /**
     * 新增举报违规审核
     * @param feituReportReviewDto 举报违规审核
     * @return 结果
     */
    public boolean insertFeituReportReview(FeituReportReviewDto feituReportReviewDto);

    /**
     * 修改举报违规审核
     * 
     * @param feituReportReview 举报违规审核
     * @return 结果
     */
    public int updateFeituReportReview(FeituReportReview feituReportReview);

    /**
     * 批量删除举报违规审核
     * 
     * @param ids 需要删除的举报违规审核主键集合
     * @return 结果
     */
    public int deleteFeituReportReviewByIds(Long[] ids);

    /**
     * 删除举报违规审核信息
     * 
     * @param id 举报违规审核主键
     * @return 结果
     */
    public int deleteFeituReportReviewById(Long id);

    /**
     * 举报申诉
     * @return
     */
    boolean appealReportReview(Long id);
}
