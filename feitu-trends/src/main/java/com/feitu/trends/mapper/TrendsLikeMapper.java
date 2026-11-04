package com.feitu.trends.mapper;

import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.TrendsDTO;

public interface TrendsLikeMapper {
    int insertLike(LikeDTO likeDTO);

    LikeDTO findByUserId(TrendsDTO trendsDTO);

    int updateLike(LikeDTO likeDTO);

    LikeDTO findByUser(LikeDTO likeDTO);
}
