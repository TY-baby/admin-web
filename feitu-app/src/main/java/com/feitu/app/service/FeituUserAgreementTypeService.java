package com.feitu.app.service;

import java.util.List;

import com.feitu.app.domain.FeituUserAgreementType;

/**
 * 字典数据Service接口
 * 
 * @author feitu
 * @date 2023-10-20
 */
public interface FeituUserAgreementTypeService
{
    /**
     * 查询字典数据
     * 
     * @param dictCode 字典数据主键
     * @return 字典数据
     */
    public FeituUserAgreementType selectSysDictDataByDictCode(Long dictCode);

    /**
     * 查询字典数据列表
     * 
     * @param feituUserAgreementType 字典数据
     * @return 字典数据集合
     */
    public List<FeituUserAgreementType> selectSysDictDataList(FeituUserAgreementType feituUserAgreementType);

    /**
     * 新增字典数据
     * 
     * @param feituUserAgreementType 字典数据
     * @return 结果
     */
    public int insertSysDictData(FeituUserAgreementType feituUserAgreementType);

    /**
     * 修改字典数据
     * 
     * @param feituUserAgreementType 字典数据
     * @return 结果
     */
    public int updateSysDictData(FeituUserAgreementType feituUserAgreementType);

    /**
     * 批量删除字典数据
     * 
     * @param dictCodes 需要删除的字典数据主键集合
     * @return 结果
     */
    public int deleteSysDictDataByDictCodes(Long[] dictCodes);

    /**
     * 删除字典数据信息
     * 
     * @param dictCode 字典数据主键
     * @return 结果
     */
    public int deleteSysDictDataByDictCode(Long dictCode);
}
