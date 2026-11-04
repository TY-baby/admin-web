package com.feitu.app.service;

import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituInformationArtificialExamine;

/**
 * 个人信息人工审核Service接口
 * 
 * @author feitu
 * @date 2023-11-25
 */
public interface IFeituInformationArtificialExamineService extends IService<FeituInformationArtificialExamine>
{
    /**
     * 查询个人信息人工审核
     * 
     * @param id 个人信息人工审核主键
     * @return 个人信息人工审核
     */
    public FeituInformationArtificialExamine selectFeituInformationArtificialExamineById(Long id);

    /**
     * 查询个人信息人工审核列表
     * 
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 个人信息人工审核集合
     */
    public List<FeituInformationArtificialExamine> selectFeituInformationArtificialExamineList(FeituInformationArtificialExamine feituInformationArtificialExamine);

    /**
     * 新增个人信息人工审核
     * 
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 结果
     */
    public int insertFeituInformationArtificialExamine(FeituInformationArtificialExamine feituInformationArtificialExamine);

    /**
     * 修改个人信息人工审核
     * 
     * @param feituInformationArtificialExamine 个人信息人工审核
     * @return 结果
     */
    public int updateFeituInformationArtificialExamine(FeituInformationArtificialExamine feituInformationArtificialExamine);

    /**
     * 批量删除个人信息人工审核
     * 
     * @param ids 需要删除的个人信息人工审核主键集合
     * @return 结果
     */
    public int deleteFeituInformationArtificialExamineByIds(Long[] ids);

    /**
     * 删除个人信息人工审核信息
     * 
     * @param id 个人信息人工审核主键
     * @return 结果
     */
    public int deleteFeituInformationArtificialExamineById(Long id);
}
