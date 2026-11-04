package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituRotationChart;

import java.util.List;

/**
 * 主页轮播图Mapper接口
 * 
 * @author feitu
 * @date 2023-10-18
 */
public interface FeituRotationChartMapper extends BaseMapper<FeituRotationChart>
{
    /**
     * 查询主页轮播图
     * 
     * @param id 主页轮播图主键
     * @return 主页轮播图
     */
    public FeituRotationChart selectFeituRotationChartById(Long id);

    /**
     * 查询主页轮播图列表
     * 
     * @param feituRotationChart 主页轮播图
     * @return 主页轮播图集合
     */
    public List<FeituRotationChart> selectFeituRotationChartList(FeituRotationChart feituRotationChart);

    /**
     * 新增主页轮播图
     * 
     * @param feituRotationChart 主页轮播图
     * @return 结果
     */
    public int insertFeituRotationChart(FeituRotationChart feituRotationChart);

    /**
     * 修改主页轮播图
     * 
     * @param feituRotationChart 主页轮播图
     * @return 结果
     */
    public int updateFeituRotationChart(FeituRotationChart feituRotationChart);

    /**
     * 删除主页轮播图
     * 
     * @param id 主页轮播图主键
     * @return 结果
     */
    public int deleteFeituRotationChartById(Long id);

    /**
     * 批量删除主页轮播图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituRotationChartByIds(Long[] ids);
}
