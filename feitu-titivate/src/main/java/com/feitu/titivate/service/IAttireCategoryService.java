package com.feitu.titivate.service;

import com.feitu.titivate.domain.AttireCategory;

import java.util.List;

/**
 * 装扮商城类型Service接口
 * 
 * @author feitu
 * @date 2023-10-12
 */
public interface IAttireCategoryService 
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
     * 批量删除装扮商城类型
     * 
     * @param ids 需要删除的装扮商城类型主键集合
     * @return 结果
     */
    public int deleteAttireCategoryByIds(Long[] ids);

    /**
     * 删除装扮商城类型信息
     * 
     * @param id 装扮商城类型主键
     * @return 结果
     */
    public int deleteAttireCategoryById(Long id);

    List<AttireCategory> getCategoryList();
}
