package com.feitu.trends.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.trends.domain.TrendsTrends;
import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.ReportDTO;
import com.feitu.trends.domain.dto.TrendsDTO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 动态Service接口
 *
 * @author feitu
 * @date 2023-10-25
 */
public interface ITrendsTrendsService extends IService<TrendsTrends>
{
    /**
     * 查询动态
     *
     * @param trendsId 动态主键
     * @return 动态
     */
    public TrendsTrends selectTrendsTrendsByTrendsId(Long trendsId);

    /**
     * 查询动态列表
     *
     * @param trendsTrends 动态
     * @return 动态集合
     */
    public List<TrendsTrends> selectTrendsTrendsList(TrendsTrends trendsTrends);

    /**
     * 新增动态
     *
     * @param trendsTrends 动态
     * @return 结果
     */
    public int insertTrendsTrends(TrendsTrends trendsTrends);

    /**
     * 修改动态
     *
     * @param trendsTrends 动态
     * @return 结果
     */
    public int updateTrendsTrends(TrendsTrends trendsTrends);

    /**
     * 批量删除动态
     *
     * @param trendsIds 需要删除的动态主键集合
     * @return 结果
     */
    public int deleteTrendsTrendsByTrendsIds(Long[] trendsIds);

    /**
     * 删除动态信息
     *
     * @param trendsId 动态主键
     * @return 结果
     */
    public int deleteTrendsTrendsByTrendsId(Long trendsId);

    HashMap<String,Object> release(TrendsDTO trendsDTO);

    Map<String,Object> trendsSelect(TrendsDTO trendsDTO);

    Map<String,Object> trendsCommentSelect(TrendsDTO commentDTO);

    int trendsTrendsLike(LikeDTO likeDTO);

    Map<String,Object> repliesInfo(TrendsDTO commentDTO);

    Map<String, Object> comment(TrendsDTO trendsDTO);

    Map<String, Object> releaseReply(TrendsDTO trendsDTO);

    int deleteTrends(TrendsDTO trendsDTO);

    int report(ReportDTO reportDTO);

    int restore(TrendsDTO trendsDTO);

    int trendsNumber(Long userId);
}
