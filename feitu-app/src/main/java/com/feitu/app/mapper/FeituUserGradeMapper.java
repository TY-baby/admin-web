package com.feitu.app.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituUserGrade;

/**
 * 用户等级Mapper接口
 * 
 * @author feitu
 * @date 2023-10-28
 */
public interface FeituUserGradeMapper extends BaseMapper<FeituUserGrade>
{
    /**
     * 查询用户等级
     * 
     * @param id 用户等级主键
     * @return 用户等级
     */
    public FeituUserGrade selectFeituUserGradeById(Long id);

    /**
     * 查询用户等级列表
     * 
     * @param feituUserGrade 用户等级
     * @return 用户等级集合
     */
    public List<FeituUserGrade> selectFeituUserGradeList(FeituUserGrade feituUserGrade);

    /**
     * 新增用户等级
     * 
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    public int insertFeituUserGrade(FeituUserGrade feituUserGrade);

    /**
     * 修改用户等级
     * 
     * @param feituUserGrade 用户等级
     * @return 结果
     */
    public int updateFeituUserGrade(FeituUserGrade feituUserGrade);

    /**
     * 删除用户等级
     * 
     * @param id 用户等级主键
     * @return 结果
     */
    public int deleteFeituUserGradeById(Long id);

    /**
     * 批量删除用户等级
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituUserGradeByIds(Long[] ids);
}
