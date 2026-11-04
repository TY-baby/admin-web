package com.feitu.titivate.service.impl;

import com.feitu.titivate.domain.AttireCategory;
import com.feitu.titivate.mapper.AttireCategoryMapper;
import com.feitu.titivate.service.IAttireCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 装扮商城类型Service业务层处理
 *
 * @author feitu
 * @date 2023-10-12
 */
@Service
public class AttireCategoryServiceImpl implements IAttireCategoryService
{
    @Autowired
    private AttireCategoryMapper attireCategoryMapper;

    /**
     * 查询装扮商城类型
     *
     * @param id 装扮商城类型主键
     * @return 装扮商城类型
     */
    @Override
    public AttireCategory selectAttireCategoryById(Long id)
    {
        return attireCategoryMapper.selectAttireCategoryById(id);
    }

    /**
     * 查询装扮商城类型列表
     *
     * @param attireCategory 装扮商城类型
     * @return 装扮商城类型
     */
    @Override
    public List<AttireCategory> selectAttireCategoryList(AttireCategory attireCategory)
    {
        List<AttireCategory> attireCategories = attireCategoryMapper.selectAttireCategoryList(attireCategory);
//        System.out.println(attireCategory);
//        HashMap<String, Object> baseMap = BaseMap.baseMap;
//        baseMap.put(BaseConstans.BaseMapKey.ATTIRECATEGORYLIST,attireCategories);
        return attireCategories;
    }

    /**
     * 新增装扮商城类型
     *
     * @param attireCategory 装扮商城类型
     * @return 结果
     */
    @Override
    public int insertAttireCategory(AttireCategory attireCategory)
    {
        Date date = new Date();
        attireCategory.setCreatedTime(date);
        attireCategory.setIsDelete(1);
        return attireCategoryMapper.insertAttireCategory(attireCategory);
    }

    /**
     * 修改装扮商城类型
     *
     * @param attireCategory 装扮商城类型
     * @return 结果
     */
    @Override
    public int updateAttireCategory(AttireCategory attireCategory)
    {
        Date date = new Date();
        attireCategory.setUpdatedTime(date);
        return attireCategoryMapper.updateAttireCategory(attireCategory);
    }

    /**
     * 批量删除装扮商城类型
     *
     * @param ids 需要删除的装扮商城类型主键
     * @return 结果
     */
    @Override
    public int deleteAttireCategoryByIds(Long[] ids)
    {
        return attireCategoryMapper.deleteAttireCategoryByIds(ids);
    }

    /**
     * 删除装扮商城类型信息
     *
     * @param id 装扮商城类型主键
     * @return 结果
     */
    @Override
    public int deleteAttireCategoryById(Long id)
    {
        return attireCategoryMapper.deleteAttireCategoryById(id);
    }

    @Override
    public List<AttireCategory> getCategoryList() {
        return  attireCategoryMapper.getCategoryList();
    }


}
