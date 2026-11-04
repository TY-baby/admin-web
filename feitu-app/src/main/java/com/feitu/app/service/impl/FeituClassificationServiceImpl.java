package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituClassification;
import com.feitu.app.domain.dto.FeituClassificationDto;
import com.feitu.app.mapper.FeituClassificationMapper;
import com.feitu.app.service.IFeituClassificationService;
import com.feitu.common.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 主页分类Service业务层处理
 * 
 * @author feitu
 * Date 2023-10-16
 */
@Service
public class FeituClassificationServiceImpl extends ServiceImpl<FeituClassificationMapper, FeituClassification>
        implements IFeituClassificationService
{

    /**
     * 查询所有标签
     * @return 结果
     */
    @Override
    public List<FeituClassificationDto> selectList() {
        List<FeituClassification> feituClassifications = baseMapper.selectList(null);
        //使用stream流将FeituClassification对象转化成FeituClassificationDto对象
        return feituClassifications.stream().map(f->{
            FeituClassificationDto feituClassificationDto = new FeituClassificationDto();
            BeanUtils.copyProperties(f, feituClassificationDto,FeituClassificationDto.class);
            return feituClassificationDto;
        }).collect(Collectors.toList());
    }

    /**
     * 查询主页分类
     * 
     * @param id 主页分类主键
     * @return 主页分类
     */
    @Override
    public FeituClassification selectFeituClassificationById(Long id)
    {
        return baseMapper.selectFeituClassificationById(id);
    }

    /**
     * 查询主页分类列表
     * 
     * @param feituClassification 主页分类
     * @return 主页分类
     */
    @Override
    public List<FeituClassification> selectFeituClassificationList(FeituClassification feituClassification)
    {
        return baseMapper.selectFeituClassificationList(feituClassification);
    }

    /**
     * 新增主页分类
     * 
     * @param feituClassification 主页分类
     * @return 结果
     */
    @Override
    public int insertFeituClassification(FeituClassification feituClassification)
    {
        return baseMapper.insertFeituClassification(feituClassification);
    }

    /**
     * 修改主页分类
     * 
     * @param feituClassification 主页分类
     * @return 结果
     */
    @Override
    public int updateFeituClassification(FeituClassification feituClassification)
    {
        feituClassification.setUpdateTime(DateUtils.getNowDate());
        return baseMapper.updateFeituClassification(feituClassification);
    }

    /**
     * 批量删除主页分类
     * 
     * @param ids 需要删除的主页分类主键
     * @return 结果
     */
    @Override
    public int deleteFeituClassificationByIds(Long[] ids)
    {
        return baseMapper.deleteFeituClassificationByIds(ids);
    }

    /**
     * 删除主页分类信息
     * 
     * @param id 主页分类主键
     * @return 结果
     */
    @Override
    public int deleteFeituClassificationById(Long id)
    {
        return baseMapper.deleteFeituClassificationById(id);
    }
}
