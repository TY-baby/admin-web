package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituClassification;
import com.feitu.app.domain.dto.FeituClassificationDto;

import java.util.List;
import java.util.Map;

/**
 * 主页分类Service接口
 *
 * @author feitu
 * Date 2023-10-16
 */
public interface IFeituClassificationService extends IService<FeituClassification> {

    /**
     * 查询所有标签
     *
     * @return 结果
     */
    List<FeituClassificationDto> selectList();

    /**
     * 查询主页分类
     *
     * @param id 主页分类主键
     * @return 主页分类
     */
    FeituClassification selectFeituClassificationById(Long id);

    /**
     * 查询主页分类列表
     *
     * @param feituClassification 主页分类
     * @return 主页分类集合
     */
    List<FeituClassification> selectFeituClassificationList(FeituClassification feituClassification);

    /**
     * 新增主页分类
     *
     * @param feituClassification 主页分类
     * @return 结果
     */
    int insertFeituClassification(FeituClassification feituClassification);

    /**
     * 修改主页分类
     *
     * @param feituClassification 主页分类
     * @return 结果
     */
    int updateFeituClassification(FeituClassification feituClassification);

    /**
     * 批量删除主页分类
     *
     * @param ids 需要删除的主页分类主键集合
     * @return 结果
     */
    int deleteFeituClassificationByIds(Long[] ids);

    /**
     * 删除主页分类信息
     *
     * @param id 主页分类主键
     * @return 结果
     */
    int deleteFeituClassificationById(Long id);

}
