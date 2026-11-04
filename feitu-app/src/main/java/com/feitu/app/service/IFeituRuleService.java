package com.feitu.app.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituRule;
import com.feitu.app.domain.dto.FeituRuleDto;

/**
 * 活动规则管理Service接口
 *
 * @author feitu
 * @date 2023-10-20
 */
public interface IFeituRuleService extends IService<FeituRule> {

    /**
     * 获取活动规则管理信息
     *
     * @param name 活动规则名字数组
     * @return 结果
     */
    FeituRuleDto getFeiTuRule(String name);

    /**
     * 获取活动规则管理信息
     *
     * @param names 活动规则名字数组
     * @return 结果
     */
    List<FeituRuleDto> getFeiTuRules(List<String> names);

    /**
     * 查询活动规则管理
     *
     * @param id 活动规则管理主键
     * @return 活动规则管理
     */
    public FeituRule selectFeituRuleById(Long id);

    /**
     * 查询活动规则管理列表
     *
     * @param feituRule 活动规则管理
     * @return 活动规则管理集合
     */
    public List<FeituRule> selectFeituRuleList(FeituRule feituRule);

    /**
     * 新增活动规则管理
     *
     * @param feituRule 活动规则管理
     * @return 结果
     */
    public int insertFeituRule(FeituRule feituRule);

    /**
     * 修改活动规则管理
     *
     * @param feituRule 活动规则管理
     * @return 结果
     */
    public int updateFeituRule(FeituRule feituRule);

    /**
     * 批量删除活动规则管理
     *
     * @param ids 需要删除的活动规则管理主键集合
     * @return 结果
     */
    public int deleteFeituRuleByIds(Long[] ids);

    /**
     * 删除活动规则管理信息
     *
     * @param id 活动规则管理主键
     * @return 结果
     */
    public int deleteFeituRuleById(Long id);


}
