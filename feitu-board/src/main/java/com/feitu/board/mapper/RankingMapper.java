package com.feitu.board.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface RankingMapper {
    int daily(@Param("date") String date,@Param("data") String data,@Param("type")Long type);
    int weekly(@Param("startDate") String startDate,@Param("endDate") String endDate,@Param("data") String data,@Param("type")Long type);
}
