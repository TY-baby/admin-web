package com.feitu.lottery.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.lottery.domain.Gashapon;
import com.feitu.lottery.domain.GashaponVO;

import com.feitu.lottery.domain.Gashaponrecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 扭蛋机抽奖记录Mapper接口
 *
 * @author feitu
 * @date 2023-11-22
 */
public interface GashaponrecordMapper extends BaseMapper<Gashaponrecord>
{
    /**
     * 根据用户id和批号查询用户当期游戏参与情况
     * @param userId 用户id
     * @param batchNum 批号
     * @return
     */
    Gashaponrecord selectByUserId(@Param("userId") Long userId,@Param("batchNum") String batchNum);
    /**
     * 修改扭蛋机抽奖记录
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int updateGashaponrecord(Gashaponrecord gashaponrecord);
    /** 11
     * 新增扭蛋机抽奖记录
     * @param gashaponrecord 扭蛋机抽奖记录
     * @return 结果
     */
    public int insertGashaponrecord(Gashaponrecord gashaponrecord);
    int updateGashaponrecords(Gashaponrecord gashaponrecord1);
}
