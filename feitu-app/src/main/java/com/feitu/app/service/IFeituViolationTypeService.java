package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituViolationType;
import com.feitu.app.domain.dto.FeituViolationTypeDto;

import java.util.List;

/**
 * 违规类型Service接口
 * 
 * @author feitu
 * @date 2023-10-21
 */
public interface IFeituViolationTypeService extends IService<FeituViolationType>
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
     * 批量删除违规类型
     * 
     * @param ids 需要删除的违规类型主键集合
     * @return 结果
     */
    public int deleteFeituViolationTypeByIds(Long[] ids);

    /**
     * 删除违规类型信息
     * 
     * @param id 违规类型主键
     * @return 结果
     */
    public int deleteFeituViolationTypeById(Long id);

    /***
     *	\* @param  description
     *	\* @return java.util.List<com.feitu.app.domain.dto.FeituViolationTypeDto>
     *  \* @Date 2023-11-1 22:39
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取举报类型
     **/
    List<FeituViolationTypeDto> getViolationTypes();
}
