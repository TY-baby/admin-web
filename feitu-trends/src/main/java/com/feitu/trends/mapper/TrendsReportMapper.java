package com.feitu.trends.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.trends.domain.TrendsReport;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 举报动态Mapper接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface TrendsReportMapper extends BaseMapper<TrendsReport>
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
     * 删除举报动态
     *
     * @param reportId 举报动态主键
     * @return 结果
     */
    public int deleteTrendsReportByReportId(Long reportId);

    /**
     * 批量删除举报动态
     *
     * @param reportIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTrendsReportByReportIds(Long[] reportIds);


    int updateReport(@Param("id") Long id,@Param("status") Integer status);
}
