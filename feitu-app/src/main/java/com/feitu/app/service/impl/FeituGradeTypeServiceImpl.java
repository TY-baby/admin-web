package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituGradeType;
import com.feitu.app.mapper.FeituGradeTypeMapper;
import com.feitu.app.service.IFeituGradeTypeService;
import com.feitu.common.core.domain.entity.SysDictData;
import com.feitu.system.service.ISysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

/**
 * 等级类型Service业务层处理
 *
 * @author feitu
 * @date 2023-10-28
 */
@Service
public class FeituGradeTypeServiceImpl extends ServiceImpl<FeituGradeTypeMapper, FeituGradeType> implements IFeituGradeTypeService {
    @Autowired
    private FeituGradeTypeMapper feituGradeTypeMapper;

    @Autowired
    private ISysDictDataService iSysDictDataService;

    /**
     * 查询等级类型
     *
     * @param id 等级类型主键
     * @return 等级类型
     */
    @Override
    public FeituGradeType selectFeituGradeTypeById(Long id) {
        return feituGradeTypeMapper.selectFeituGradeTypeById(id);
    }

    /**
     * 查询等级类型列表
     *
     * @param feituGradeType 等级类型
     * @return 等级类型
     */
    @Override
    public List<FeituGradeType> selectFeituGradeTypeList(FeituGradeType feituGradeType) {
        return feituGradeTypeMapper.selectFeituGradeTypeList(feituGradeType);
    }

    /**
     * 新增等级类型
     *
     * @param feituGradeType 等级类型
     * @return 结果
     */
    @Override
    public int insertFeituGradeType(FeituGradeType feituGradeType) {
        /* 插入字典值 */
        feituGradeTypeMapper.insertFeituGradeType(feituGradeType);
        FeituGradeType name = feituGradeTypeMapper.selectOne(new LambdaQueryWrapper<FeituGradeType>().
                eq(FeituGradeType::getName, feituGradeType.getName()));

        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType("sys_user_grade_type");
        sysDictData.setDictLabel(name.getName());
        sysDictData.setDictValue(name.getId().toString());
        sysDictData.setDictSort(feituGradeType.getId());
        sysDictData.setRemark(feituGradeType.getName());
        return iSysDictDataService.insertDictData(sysDictData);
    }

    /**
     * 修改等级类型
     *
     * @param feituGradeType 等级类型
     * @return 结果
     */
    @Override
    public int updateFeituGradeType(FeituGradeType feituGradeType) {
        //判断是否需要修改值
        if (!ObjectUtils.isEmpty(feituGradeType.getName())) {
            Long code = feituGradeTypeMapper.selectDictCode(feituGradeType.getId());
            SysDictData sysDictData = new SysDictData();
            sysDictData.setDictCode(code);
            sysDictData.setDictLabel(feituGradeType.getName());
            iSysDictDataService.updateDictData(sysDictData);
        }
        return feituGradeTypeMapper.updateFeituGradeType(feituGradeType);
    }

    /**
     * 批量删除等级类型
     *
     * @param ids 需要删除的等级类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituGradeTypeByIds(Long[] ids) {
        return feituGradeTypeMapper.deleteFeituGradeTypeByIds(ids) +
                feituGradeTypeMapper.deleteDictCodes(ids);
    }

    /**
     * 删除等级类型信息
     *
     * @param id 等级类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituGradeTypeById(Long id) {
        return feituGradeTypeMapper.deleteFeituGradeTypeById(id) +
                feituGradeTypeMapper.deleteDictCodes(new Long[]{id});
    }

    /***
     *  \* @Date 2023/11/20 14:37
     *  \* @Author Predator
     *  \* @Description
     *  \* 查询类型状态，用于筛选可用等级体系
     **/
    @Override
    public List<Integer> listStatus() {
        return baseMapper.listStatus();
    }


}
