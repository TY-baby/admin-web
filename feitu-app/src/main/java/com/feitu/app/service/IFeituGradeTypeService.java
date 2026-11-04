package com.feitu.app.service;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituGradeType;

/**
 * 等级类型Service接口
 * 
 * @author feitu
 * @date 2023-10-28
 */
public interface IFeituGradeTypeService extends IService<FeituGradeType>
{
    /**
     * 查询等级类型
     * 
     * @param id 等级类型主键
     * @return 等级类型
     */
    public FeituGradeType selectFeituGradeTypeById(Long id);

    /**
     * 查询等级类型列表
     * 
     * @param feituGradeType 等级类型
     * @return 等级类型集合
     */
    public List<FeituGradeType> selectFeituGradeTypeList(FeituGradeType feituGradeType);

    /**
     * 新增等级类型
     * 
     * @param feituGradeType 等级类型
     * @return 结果
     */
    public int insertFeituGradeType(FeituGradeType feituGradeType);

    /**
     * 修改等级类型
     * 
     * @param feituGradeType 等级类型
     * @return 结果
     */
    public int updateFeituGradeType(FeituGradeType feituGradeType);

    /**
     * 批量删除等级类型
     * 
     * @param ids 需要删除的等级类型主键集合
     * @return 结果
     */
    public int deleteFeituGradeTypeByIds(Long[] ids);

    /**
     * 删除等级类型信息
     * 
     * @param id 等级类型主键
     * @return 结果
     */
    public int deleteFeituGradeTypeById(Long id);

    /***
     *  \* @Date 2023/11/20 14:37
     *  \* @Author Predator
     *  \* @Description
     *  \* 查询类型状态，用于筛选可用等级体系
     **/
    List<Integer> listStatus();
}
