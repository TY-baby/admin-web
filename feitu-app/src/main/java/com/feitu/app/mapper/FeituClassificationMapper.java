package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituClassification;

import java.util.List;

/**
 * 主页分类Mapper接口
 *
 * @author feitu
 * @date 2023-10-16
 */
public interface FeituClassificationMapper extends BaseMapper<FeituClassification> {
    /**
     * 查询主页分类
     *
     * @param id 主页分类主键
     * @return 主页分类
     */
    public FeituClassification selectFeituClassificationById(Long id);

    /**
     * 查询主页分类列表
     *
     * @param feituClassification 主页分类
     * @return 主页分类集合
     */
    public List<FeituClassification> selectFeituClassificationList(FeituClassification feituClassification);

    /**
     * 新增主页分类
     *
     * @param feituClassification 主页分类
     * @return 结果
     */
    public int insertFeituClassification(FeituClassification feituClassification);

    /**
     * 修改主页分类
     *
     * @param feituClassification 主页分类
     * @return 结果
     */
    public int updateFeituClassification(FeituClassification feituClassification);

    /**
     * 删除主页分类
     *
     * @param id 主页分类主键
     * @return 结果
     */
    public int deleteFeituClassificationById(Long id);

    /**
     * 批量删除主页分类
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituClassificationByIds(Long[] ids);
}
