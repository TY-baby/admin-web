package com.feitu.titivate.mapper;

import com.feitu.titivate.domain.AttireCategory;

import java.util.List;

/**
 * 装扮商城类型Mapper接口
 * 
 * @author feitu
 * @date 2023-10-12
 */
public interface AttireCategoryMapper 
{
    /**
     * 查询装扮商城类型
     * 
     * @param id 装扮商城类型主键
     * @return 装扮商城类型
     */
    public AttireCategory selectAttireCategoryById(Long id);

    /**
     * 查询装扮商城类型列表
     * 
     * @param attireCategory 装扮商城类型
     * @return 装扮商城类型集合
     */
    public List<AttireCategory> selectAttireCategoryList(AttireCategory attireCategory);

    /**
     * 新增装扮商城类型
     * 
     * @param attireCategory 装扮商城类型
     * @return 结果
     */
    public int insertAttireCategory(AttireCategory attireCategory);

    /**
     * 修改装扮商城类型
     * 
     * @param attireCategory 装扮商城类型
     * @return 结果
     */
    public int updateAttireCategory(AttireCategory attireCategory);

    /**
     * 删除装扮商城类型
     * 
     * @param id 装扮商城类型主键
     * @return 结果
     */
    public int deleteAttireCategoryById(Long id);

    /**
     * 批量删除装扮商城类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttireCategoryByIds(Long[] ids);

    List<AttireCategory> getCategoryList();
}
