package com.feitu.board.service.impl;

import com.feitu.board.mapper.RankingMapper;
import com.feitu.board.service.RankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RankingServiceImpl implements RankingService {

    @Autowired
    private RankingMapper rankingMapper;

    @Override
    public int daily(String date, String data,Long type) {
        return rankingMapper.daily(date,data,type);
    }

    @Override
    public int weekly(String startDate, String endDate, String data,Long type) {
        return rankingMapper.weekly(startDate,endDate,data,type);
    }
}
