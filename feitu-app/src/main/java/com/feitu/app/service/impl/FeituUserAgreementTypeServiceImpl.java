package com.feitu.app.service.impl;

import java.util.List;

import com.feitu.app.mapper.FeituUserAgreementMapper;
import com.feitu.app.service.FeituUserAgreementTypeService;
import com.feitu.common.utils.DateUtils;
import com.feitu.app.domain.FeituUserAgreementType;
import com.feitu.app.mapper.FeituUserAgreementTypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 协议类型Service业务层处理
 *
 * @author feitu
 * Date 2023-10-20
 */
@Service
public class FeituUserAgreementTypeServiceImpl implements FeituUserAgreementTypeService {
    @Autowired
    private FeituUserAgreementTypeMapper feituUserAgreementTypeMapper;

    @Autowired
    private FeituUserAgreementMapper feituUserAgreementMapper;

    /**
     * 查询协议类型
     *
     * @param dictCode 协议类型主键
     * @return 协议类型
     */
    @Override
    public FeituUserAgreementType selectSysDictDataByDictCode(Long dictCode) {
        return feituUserAgreementTypeMapper.selectSysDictDataByDictCode(dictCode);
    }

    /**
     * 查询协议类型列表
     *
     * @param feituUserAgreementType 协议类型
     * @return 协议类型
     */
    @Override
    public List<FeituUserAgreementType> selectSysDictDataList(FeituUserAgreementType feituUserAgreementType) {
        return feituUserAgreementTypeMapper.selectSysDictDataList(feituUserAgreementType);
    }

    /**
     * 新增协议类型
     *
     * @param feituUserAgreementType 协议类型
     * @return 结果
     */
    @Override
    public int insertSysDictData(FeituUserAgreementType feituUserAgreementType) {
        /*加入协议类型字段值*/
        Long value = feituUserAgreementTypeMapper.selectMaxValue() + 1;
        feituUserAgreementType.setDictSort(value);
        feituUserAgreementType.setDictValue(value.toString());
        feituUserAgreementType.setDictType("sys_agreement_type");
        feituUserAgreementType.setCreateTime(DateUtils.getNowDate());

        return feituUserAgreementTypeMapper.insertSysDictData(feituUserAgreementType);
    }

    /**
     * 修改协议类型
     *
     * @param feituUserAgreementType 协议类型
     * @return 结果
     */
    @Override
    public int updateSysDictData(FeituUserAgreementType feituUserAgreementType) {
        feituUserAgreementType.setUpdateTime(DateUtils.getNowDate());
//        if ("1".equals(feituUserAgreementType.getStatus())) {
//            feituUserAgreementMapper.updateFeituUserAgreementStatus(feituUserAgreementType.getDictValue());
//        }
        return feituUserAgreementTypeMapper.updateSysDictData(feituUserAgreementType);
    }

    /**
     * 批量删除协议类型
     *
     * @param dictCodes 需要删除的协议类型主键
     * @return 结果
     */
    @Override
    public int deleteSysDictDataByDictCodes(Long[] dictCodes) {
        return feituUserAgreementTypeMapper.deleteSysDictDataByDictCodes(dictCodes);
    }

    /**
     * 删除协议类型信息
     *
     * @param dictCode 协议类型主键
     * @return 结果
     */
    @Override
    public int deleteSysDictDataByDictCode(Long dictCode) {
        return feituUserAgreementTypeMapper.deleteSysDictDataByDictCode(dictCode);
    }
}
