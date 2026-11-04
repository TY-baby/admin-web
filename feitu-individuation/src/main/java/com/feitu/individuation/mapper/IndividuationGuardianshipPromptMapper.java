package com.feitu.individuation.mapper;

import java.util.List;
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 青少年模式提示语Mapper接口
 * 
 * @author feitu
 * @date 2024-01-04
 */
public interface IndividuationGuardianshipPromptMapper extends BaseMapper<IndividuationGuardianshipPrompt>
{
    /**
     * 查询青少年模式提示语
     * 
     * @param promptId 青少年模式提示语主键
     * @return 青少年模式提示语
     */
    public IndividuationGuardianshipPrompt selectIndividuationGuardianshipPromptByPromptId(Long promptId);

    /**
     * 查询青少年模式提示语列表
     * 
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 青少年模式提示语集合
     */
    public List<IndividuationGuardianshipPrompt> selectIndividuationGuardianshipPromptList(IndividuationGuardianshipPrompt individuationGuardianshipPrompt);

    /**
     * 新增青少年模式提示语
     * 
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 结果
     */
    public int insertIndividuationGuardianshipPrompt(IndividuationGuardianshipPrompt individuationGuardianshipPrompt);

    /**
     * 修改青少年模式提示语
     * 
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 结果
     */
    public int updateIndividuationGuardianshipPrompt(IndividuationGuardianshipPrompt individuationGuardianshipPrompt);

    /**
     * 删除青少年模式提示语
     * 
     * @param promptId 青少年模式提示语主键
     * @return 结果
     */
    public int deleteIndividuationGuardianshipPromptByPromptId(Long promptId);

    /**
     * 批量删除青少年模式提示语
     * 
     * @param promptIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIndividuationGuardianshipPromptByPromptIds(Long[] promptIds);
    /**
     * 获取一条提示语
     *
     * @return 青少年模式提示语集合
     */
    public IndividuationGuardianshipPrompt getOne();
}
