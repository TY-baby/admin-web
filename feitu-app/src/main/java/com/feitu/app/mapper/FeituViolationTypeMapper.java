package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituViolationType;

import java.util.List;

/**
 * 违规类型Mapper接口
 * 
 * @author feitu
 * @date 2023-10-21
 */
public interface FeituViolationTypeMapper extends BaseMapper<FeituViolationType>
{
    /**
     * 查询违规类型
     * 
     * @param id 违规类型主键
     * @return 违规类型
     */
    public FeituViolationType selectFeituViolationTypeById(Long id);

    /**
     * 查询违规类型列表
     * 
     * @param feituViolationType 违规类型
     * @return 违规类型集合
     */
    public List<FeituViolationType> selectFeituViolationTypeList(FeituViolationType feituViolationType);

    /**
     * 新增违规类型
     * 
     * @param feituViolationType 违规类型
     * @return 结果
     */
    public int insertFeituViolationType(FeituViolationType feituViolationType);

    /**
     * 修改违规类型
     * 
     * @param feituViolationType 违规类型
     * @return 结果
     */
    public int updateFeituViolationType(FeituViolationType feituViolationType);

    /**
     * 删除违规类型
     * 
     * @param id 违规类型主键
     * @return 结果
     */
    public int deleteFeituViolationTypeById(Long id);

    /**
     * 批量删除违规类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituViolationTypeByIds(Long[] ids);
}
