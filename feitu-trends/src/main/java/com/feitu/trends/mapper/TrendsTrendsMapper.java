package com.feitu.trends.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.trends.domain.TrendsMediaMid;
import com.feitu.trends.domain.TrendsTrends;
import com.feitu.trends.domain.dto.TrendsDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 动态Mapper接口
 *
 * @author feitu
 * @date 2023-10-25
 */
public interface TrendsTrendsMapper extends BaseMapper<TrendsTrends>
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
     * 删除动态
     *
     * @param trendsId 动态主键
     * @return 结果
     */
    public int deleteTrendsTrendsByTrendsId(@Param("trendsId") Long trendsId);

    /**
     * 批量删除动态
     *
     * @param trendsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTrendsTrendsByTrendsIds(Long[] trendsIds);

    int insertLog(@Param("userId") Long userId,@Param("info")String message);


    int insertTrendsMid(TrendsMediaMid trendsMediaMid);


    List<TrendsTrends> selectTrendsList(TrendsDTO trendsDTO);

    int updateTrendsLike(@Param("trendsId") Long trendsId,@Param("like") int like);

    int updatePageviews(@Param("trendsId") Long trendsId);


    int updateCommentCount(@Param("trendsId") Long trendsId,@Param("status") int trendsPageviewsSubtract);

    int selectAllNum(@Param("list") List<Long> userIds);

    int trendsNumber(Long userId);
}
