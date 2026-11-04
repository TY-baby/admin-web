package com.feitu.trends.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.trends.domain.TrendsMedia;
import com.feitu.trends.domain.TrendsTrends;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TrendsMediaMapper extends BaseMapper<TrendsTrends> {
    int insertMedia(TrendsMedia trendsMedia);

    List<Long> insertPath(@Param("list")List<String> list,@Param("type") Long type,@Param("userId") Long userId);

    List<TrendsMedia> selectTrendsMediaList(@Param("trends") Long trendsId);
}
