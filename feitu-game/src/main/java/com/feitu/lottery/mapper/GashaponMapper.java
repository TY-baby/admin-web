package com.feitu.lottery.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.lottery.domain.Gashapon;

import java.util.List;

/**
 * 扭蛋机实体类Mapper接口
 *
 * @author feitu
 * @date 2023-11-22
 */
public interface GashaponMapper extends BaseMapper<Gashapon>
{

    /**
     * 查询扭蛋机实体类
     *
     * @param id 扭蛋机实体类主键
     * @return 扭蛋机实体类
     */
    public Gashapon selectGashaponById(Long id);
    /**
     * 查询扭蛋机实体类列表
     *
     * @param gashapon 扭蛋机实体类
     * @return 扭蛋机实体类集合
     */
    public List<Gashapon> selectGashaponList(Gashapon gashapon);
}
