package com.feitu.trends.service;

import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.TrendsDTO;

public interface ITrendsLikeService {
    LikeDTO findByUserId(TrendsDTO trendsDTO);

}
