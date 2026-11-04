package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituRule;
import com.feitu.app.domain.dto.FeituRuleDto;
import com.feitu.app.mapper.FeituRuleMapper;
import com.feitu.app.service.IFeituRuleService;
import com.feitu.common.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动规则管理Service业务层处理
 * 
 * @author feitu
 * Date 2023-10-20
 */
@Service
public class FeituRuleServiceImpl extends ServiceImpl<FeituRuleMapper, FeituRule>
        implements IFeituRuleService {

    /**
     * 获取活动规则管理信息
     *
     * @param name 活动规则名字数组
     * @return 结果
     */
    @Override
    public FeituRuleDto getFeiTuRule(String name) {
        FeituRule feituRule = baseMapper.selectOne(new LambdaQueryWrapper<FeituRule>().
                eq(FeituRule::getName, name));
        FeituRuleDto feiRuleDto = new FeituRuleDto();
        BeanUtils.copyProperties(feituRule, feiRuleDto,FeituRuleDto.class);
        return feiRuleDto;
    }
    /**
     * 获取活动规则管理信息
     *
     * @param names 活动规则名字数组
     * @return 结果
     */
    @Override
    public List<FeituRuleDto> getFeiTuRules(List<String> names) {
        List<FeituRule> feituRules = baseMapper.selectFeiTuRule(names);
        return feituRules.stream().map(f->{
            FeituRuleDto feiRuleDto = new FeituRuleDto();
            BeanUtils.copyProperties(f,feiRuleDto,FeituRuleDto.class);
            return feiRuleDto;
        }).collect(Collectors.toList());
    }

    /**
     * 查询活动规则管理
     * 
     * @param id 活动规则管理主键
     * @return 活动规则管理
     */
    @Override
    public FeituRule selectFeituRuleById(Long id)
    {
        return baseMapper.selectFeituRuleById(id);
    }

    /**
     * 查询活动规则管理列表
     * 
     * @param feituRule 活动规则管理
     * @return 活动规则管理
     */
    @Override
    public List<FeituRule> selectFeituRuleList(FeituRule feituRule)
    {
        return baseMapper.selectFeituRuleList(feituRule);
    }

    /**
     * 新增活动规则管理
     * 
     * @param feituRule 活动规则管理
     * @return 结果
     */
    @Override
    public int insertFeituRule(FeituRule feituRule)
    {
        feituRule.setCreateTime(DateUtils.getNowDate());
        return baseMapper.insertFeituRule(feituRule);
    }

    /**
     * 修改活动规则管理
     * 
     * @param feituRule 活动规则管理
     * @return 结果
     */
    @Override
    public int updateFeituRule(FeituRule feituRule)
    {
        return baseMapper.updateFeituRule(feituRule);
    }

    /**
     * 批量删除活动规则管理
     * 
     * @param ids 需要删除的活动规则管理主键
     * @return 结果
     */
    @Override
    public int deleteFeituRuleByIds(Long[] ids)
    {
        return baseMapper.deleteFeituRuleByIds(ids);
    }

    /**
     * 删除活动规则管理信息
     * 
     * @param id 活动规则管理主键
     * @return 结果
     */
    @Override
    public int deleteFeituRuleById(Long id)
    {
        return baseMapper.deleteFeituRuleById(id);
    }
}
