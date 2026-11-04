package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituViolationType;
import com.feitu.app.domain.dto.FeituViolationTypeDto;
import com.feitu.app.mapper.FeituViolationTypeMapper;
import com.feitu.app.service.IFeituViolationTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 违规类型Service业务层处理
 *
 * @author feitu
 * Date 2023-10-21
 */
@Service
public class FeituViolationTypeServiceImpl extends ServiceImpl<FeituViolationTypeMapper, FeituViolationType>
        implements IFeituViolationTypeService {

    /**
     * 查询违规类型
     *
     * @param id 违规类型主键
     * @return 违规类型
     */
    @Override
    public FeituViolationType selectFeituViolationTypeById(Long id) {

        return baseMapper.selectFeituViolationTypeById(id);
    }

    /**
     * 查询违规类型列表
     *
     * @param feituViolationType 违规类型
     * @return 违规类型
     */
    @Override
    public List<FeituViolationType> selectFeituViolationTypeList(FeituViolationType feituViolationType) {
        return baseMapper.selectFeituViolationTypeList(feituViolationType);
    }

    /**
     * 新增违规类型
     *
     * @param feituViolationType 违规类型
     * @return 结果
     */
    @Override
    public int insertFeituViolationType(FeituViolationType feituViolationType) {
        return baseMapper.insertFeituViolationType(feituViolationType);
    }

    /**
     * 修改违规类型
     *
     * @param feituViolationType 违规类型
     * @return 结果
     */
    @Override
    public int updateFeituViolationType(FeituViolationType feituViolationType) {
        return baseMapper.updateFeituViolationType(feituViolationType);
    }

    /**
     * 批量删除违规类型
     *
     * @param ids 需要删除的违规类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituViolationTypeByIds(Long[] ids) {
        return baseMapper.deleteFeituViolationTypeByIds(ids);
    }

    /**
     * 删除违规类型信息
     *
     * @param id 违规类型主键
     * @return 结果
     */
    @Override
    public int deleteFeituViolationTypeById(Long id) {
        return baseMapper.deleteFeituViolationTypeById(id);
    }

    /***
     *	\* @return java.util.List<com.feitu.app.domain.dto.FeituViolationTypeDto>
     *  \* @Date 2023/12/1 10:36
     *  \* @Author Predator
     *  \* @Description
     *  \* 获取举报类型
     **/
    @Override
    public List<FeituViolationTypeDto> getViolationTypes() {
        //将FeituViolationType对象转化成FeituViolationTypeDto对象
        return baseMapper.selectList(new LambdaQueryWrapper<FeituViolationType>()
                .eq(FeituViolationType::getStatus, 0)).stream().map(f -> {
            FeituViolationTypeDto feituViolationTypeDto = new FeituViolationTypeDto();
            BeanUtils.copyProperties(f, feituViolationTypeDto, FeituViolationTypeDto.class);
            return feituViolationTypeDto;
        }).collect(Collectors.toList());

    }
}
