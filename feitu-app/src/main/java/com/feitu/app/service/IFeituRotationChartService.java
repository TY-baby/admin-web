package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituRotationChart;
import com.feitu.app.domain.dto.FeituRotationChartDto;

import java.util.List;
import java.util.Map;

/**
 * 主页轮播图Service接口
 *
 * @author feitu
 * @date 2023-10-18
 */
public interface IFeituRotationChartService extends IService<FeituRotationChart> {
    /**
     * 查询所有轮播图
     *
     * @return 主页轮播图
     */
    public List<FeituRotationChartDto> selectList();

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
     * 批量删除主页轮播图
     *
     * @param ids 需要删除的主页轮播图主键集合
     * @return 结果
     */
    public int deleteFeituRotationChartByIds(Long[] ids);

    /**
     * 删除主页轮播图信息
     *
     * @param id 主页轮播图主键
     * @return 结果
     */
    public int deleteFeituRotationChartById(Long id);
}
