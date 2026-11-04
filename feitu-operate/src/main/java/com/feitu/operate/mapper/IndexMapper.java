package com.feitu.operate.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface IndexMapper {
    Integer findRegister(@Param("startTime")String startTime,@Param("endTime")String endTime);
    BigDecimal findConsumeTotal(@Param("startTime")String startTime,@Param("endTime")String endTime);
    BigDecimal findRechargeTotal(@Param("startTime")String startTime,@Param("endTime")String endTime);
    Integer findUser(@Param("startTime")String startTime,@Param("endTime")String endTime);
    Long findRole(Long userId);

    /**
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return java.math.BigDecimal
     * @Date 2024/3/12 15:38
     * @Author Predator
     * @Description 当天时间
     **/
    BigDecimal todayExchange(@Param("startTime")String startTime,@Param("endTime")String endTime);
}
