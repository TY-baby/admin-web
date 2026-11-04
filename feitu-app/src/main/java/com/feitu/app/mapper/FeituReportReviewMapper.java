package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituReportReview;
import com.feitu.app.domain.FeituViolationType;

import java.util.List;

/**
 * 举报违规审核Mapper接口
 * 
 * @author feitu
 * @date 2023-10-17
 */
public interface FeituReportReviewMapper extends BaseMapper<FeituReportReview>
{
    public String selectviolationTypes();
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
    public List<FeituReportReview> selectFeituReportReviewList(FeituReportReview feituReportReview);
    /**
     * 查询举报违规历史列表
     *
     * @param feituReportReview 举报违规审核历史
     * @return 举报违规审核历史集合
     */
    List<FeituReportReview> selectFeituReviewHistoryList(FeituReportReview feituReportReview);


    /**
     * 新增举报违规审核
     * 
     * @param feituReportReview 举报违规审核
     * @return 结果
     */
    public int insertFeituReportReview(FeituReportReview feituReportReview);

    /**
     * 修改举报违规审核
     * 
     * @param feituReportReview 举报违规审核
     * @return 结果
     */
    public int updateFeituReportReview(FeituReportReview feituReportReview);

    /**
     * 删除举报违规审核
     * 
     * @param id 举报违规审核主键
     * @return 结果
     */
    public int deleteFeituReportReviewById(Long id);

    /**
     * 批量删除举报违规审核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituReportReviewByIds(Long[] ids);

    /**
     * 举报申诉
     *
     * @return
     */
    boolean appealReportReview(Long id);
}
