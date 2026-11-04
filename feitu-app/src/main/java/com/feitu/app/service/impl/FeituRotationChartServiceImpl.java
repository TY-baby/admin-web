package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituRotationChart;
import com.feitu.app.domain.dto.FeituRotationChartDto;
import com.feitu.app.mapper.FeituRotationChartMapper;
import com.feitu.app.service.IFeituRotationChartService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 主页轮播图Service业务层处理
 *
 * @author feitu
 * Date 2023-10-18
 */
@Service
public class FeituRotationChartServiceImpl extends ServiceImpl<FeituRotationChartMapper, FeituRotationChart>
        implements IFeituRotationChartService {

    /**
     * 查询所有轮播图
     *
     * @return 主页轮播图
     */
    @Override
    public List<FeituRotationChartDto> selectList() {
        List<FeituRotationChart> feituRotationCharts = baseMapper.selectList(null);
        return feituRotationCharts.stream().map(f -> {
            FeituRotationChartDto feituRotationChartDto = new FeituRotationChartDto();
            BeanUtils.copyProperties(f, feituRotationChartDto, FeituRotationChartDto.class);
            return feituRotationChartDto;
        }).collect(Collectors.toList());
    }

    /**
     * 查询主页轮播图
     *
     * @param id 主页轮播图主键
     * @return 主页轮播图
     */
    @Override
    public FeituRotationChart selectFeituRotationChartById(Long id) {
        return baseMapper.selectFeituRotationChartById(id);
    }

    /**
     * 查询主页轮播图列表
     *
     * @param feituRotationChart 主页轮播图
     * @return 主页轮播图
     */
    @Override
    public List<FeituRotationChart> selectFeituRotationChartList(FeituRotationChart feituRotationChart) {
        return baseMapper.selectFeituRotationChartList(feituRotationChart);
    }

    /**
     * 新增主页轮播图
     *
     * @param feituRotationChart 主页轮播图
     * @return 结果
     */
    @Override
    public int insertFeituRotationChart(FeituRotationChart feituRotationChart) {
        return baseMapper.insertFeituRotationChart(feituRotationChart);
    }

    /**
     * 修改主页轮播图
     *
     * @param feituRotationChart 主页轮播图
     * @return 结果
     */
    @Override
    public int updateFeituRotationChart(FeituRotationChart feituRotationChart) {
        return baseMapper.updateFeituRotationChart(feituRotationChart);
    }

    /**
     * 批量删除主页轮播图
     *
     * @param ids 需要删除的主页轮播图主键
     * @return 结果
     */
    @Override
    public int deleteFeituRotationChartByIds(Long[] ids) {
        return baseMapper.deleteFeituRotationChartByIds(ids);
    }

    /**
     * 删除主页轮播图信息
     *
     * @param id 主页轮播图主键
     * @return 结果
     */
    @Override
    public int deleteFeituRotationChartById(Long id) {
        return baseMapper.deleteFeituRotationChartById(id);
    }
}
