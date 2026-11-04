package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituRule;

import java.util.List;

/**
 * 活动规则管理Mapper接口
 *
 * @author feitu
 * @date 2023-10-20
 */
public interface FeituRuleMapper extends BaseMapper<FeituRule> {
    /**
     * 获取活动规则管理信息
     *
     * @param names 活动规则名字数组
     * @return 结果
     */
    List<FeituRule> selectFeiTuRule(List<String> names);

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
     * 删除活动规则管理
     *
     * @param id 活动规则管理主键
     * @return 结果
     */
    public int deleteFeituRuleById(Long id);

    /**
     * 批量删除活动规则管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituRuleByIds(Long[] ids);

}
