package com.feitu.app.mapper;

import com.feitu.app.domain.FeituUserAgreementType;

import java.util.List;

/**
 * 协议类型Mapper接口
 *
 * @author feitu
 * @date 2023-10-20
 */
public interface FeituUserAgreementTypeMapper {

    /**
     * 查询协议类型值 最大值
     *
     * @return 协议类型
     */
    public Long selectMaxValue();

    /**
     * 查询协议类型
     *
     * @param dictCode 协议类型主键
     * @return 协议类型
     */
    public FeituUserAgreementType selectSysDictDataByDictCode(Long dictCode);

    /**
     * 查询协议类型列表
     *
     * @param feituUserAgreementType 协议类型
     * @return 协议类型集合
     */
    public List<FeituUserAgreementType> selectSysDictDataList(FeituUserAgreementType feituUserAgreementType);

    /**
     * 新增协议类型
     *
     * @param feituUserAgreementType 协议类型
     * @return 结果
     */
    public int insertSysDictData(FeituUserAgreementType feituUserAgreementType);

    /**
     * 修改协议类型
     *
     * @param feituUserAgreementType 协议类型
     * @return 结果
     */
    public int updateSysDictData(FeituUserAgreementType feituUserAgreementType);

    /**
     * 删除协议类型
     *
     * @param dictCode 协议类型主键
     * @return 结果
     */
    public int deleteSysDictDataByDictCode(Long dictCode);

    /**
     * 批量删除协议类型
     *
     * @param dictCodes 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysDictDataByDictCodes(Long[] dictCodes);


}
