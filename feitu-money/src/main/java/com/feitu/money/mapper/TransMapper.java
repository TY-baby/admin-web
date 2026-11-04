package com.feitu.money.mapper;

import com.feitu.money.domain.MoneyTrans;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TransMapper {
    int addTrans(MoneyTrans moneyTrans);
    List<MoneyTrans> findTransList(@Param("userId") Long userId,@Param("offset") Integer offset,@Param("rows") Integer rows);
    String findMobile(Long userId);
    String findName(Long userId);
    Integer findTransListCount(Long userId);

    /**
     * @param userId 用户id
     * @return java.util.List<com.feitu.money.domain.MoneyTrans>
     * @Date 2024/2/19 11:30
     * @Author Predator
     * @Description 查询用户当天提现数据
     **/
    List<MoneyTrans>  withdrawalToDay(Long userId);
}
