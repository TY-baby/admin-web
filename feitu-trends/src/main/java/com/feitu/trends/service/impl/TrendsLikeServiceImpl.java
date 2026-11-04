package com.feitu.trends.service.impl;

import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.TrendsDTO;
import com.feitu.trends.mapper.TrendsLikeMapper;
import com.feitu.trends.service.ITrendsLikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrendsLikeServiceImpl implements ITrendsLikeService {
    @Autowired
    private TrendsLikeMapper trendsLikeMapper;
    @Override
    public LikeDTO findByUserId(TrendsDTO trendsDTO){
        LikeDTO byUserId = trendsLikeMapper.findByUserId(trendsDTO);
        return byUserId;
    }

}
