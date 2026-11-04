package com.feitu.board.service;

public interface RankingService {
    int daily(String date,String data,Long type);
    int weekly(String startDate,String endDate,String data,Long type);
}
