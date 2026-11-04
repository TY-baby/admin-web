package com.feitu.trends.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.trends.domain.TrendsReport;

import java.util.List;

/**
 * 举报动态Service接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface ITrendsReportService extends IService<TrendsReport>
{
    /**
     * 查询举报动态
     *
     * @param reportId 举报动态主键
     * @return 举报动态
     */
    public TrendsReport selectTrendsReportByReportId(Long reportId);

    /**
     * 查询举报动态列表
     *
     * @param trendsReport 举报动态
     * @return 举报动态集合
     */
    public List<TrendsReport> selectTrendsReportList(TrendsReport trendsReport);
    public List<TrendsReport> selectReportList(TrendsReport trendsReport);

    /**
     * 新增举报动态
     *
     * @param trendsReport 举报动态
     * @return 结果
     */
    public int insertTrendsReport(TrendsReport trendsReport);

    /**
     * 修改举报动态
     *
     * @param trendsReport 举报动态
     * @return 结果
     */
    public int updateTrendsReport(TrendsReport trendsReport);

    /**
     * 批量删除举报动态
     *
     * @param reportIds 需要删除的举报动态主键集合
     * @return 结果
     */
    public int deleteTrendsReportByReportIds(Long[] reportIds);

    /**
     * 删除举报动态信息
     *
     * @param reportId 举报动态主键
     * @return 结果
     */
    public int deleteTrendsReportByReportId(Long reportId);

    int report(TrendsReport trendsReport);

    int updateReport(TrendsReport trendsReport);
}
