package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituGradeType;

import java.util.List;

/**
 * 等级类型Mapper接口
 * 
 * @author feitu
 * @date 2023-10-28
 */
public interface FeituGradeTypeMapper extends BaseMapper<FeituGradeType>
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
     * 删除等级类型
     * 
     * @param id 等级类型主键
     * @return 结果
     */
    public int deleteFeituGradeTypeById(Long id);

    /**
     * 批量删除等级类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituGradeTypeByIds(Long[] ids);

    /**
     * 查询最大字典键值
     * @return
     */
    Integer selectMaxValue();

    /**
     * 查询字典值的code
     * @param value 名字
     * @return
     */
    Long selectDictCode(Long value);

    /**
     *  批量删除字典
     * @param ids
     * @return
     */
    int deleteDictCodes(Long[] ids);

    /***
     *  \* @Date 2023/11/20 14:37
     *  \* @Author Predator
     *  \* @Description
     *  \* 查询类型状态，用于筛选可用等级体系
     **/
    List<Integer> listStatus();
}
