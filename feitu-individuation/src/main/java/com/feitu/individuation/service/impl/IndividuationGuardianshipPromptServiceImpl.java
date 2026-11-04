package com.feitu.individuation.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.elasticsearch.common.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationGuardianshipPromptMapper;
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.feitu.individuation.service.IIndividuationGuardianshipPromptService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 青少年模式提示语Service业务层处理
 *
 * @author feitu
 * @date 2024-01-04
 */
@Service
public class IndividuationGuardianshipPromptServiceImpl extends ServiceImpl<IndividuationGuardianshipPromptMapper, IndividuationGuardianshipPrompt> implements IIndividuationGuardianshipPromptService {
    @Autowired
    private IndividuationGuardianshipPromptMapper individuationGuardianshipPromptMapper;

    /**
     * 查询青少年模式提示语
     *
     * @param promptId 青少年模式提示语主键
     * @return 青少年模式提示语
     */
    @Override
    public IndividuationGuardianshipPrompt selectIndividuationGuardianshipPromptByPromptId(Long promptId) {
        IndividuationGuardianshipPrompt individuationGuardianshipPrompt = individuationGuardianshipPromptMapper.selectById(promptId);
        return individuationGuardianshipPrompt;
    }

    /**
     * 查询青少年模式提示语列表
     *
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 青少年模式提示语
     */
    @Override
    public List<IndividuationGuardianshipPrompt> selectIndividuationGuardianshipPromptList(IndividuationGuardianshipPrompt individuationGuardianshipPrompt) {

        return  individuationGuardianshipPromptMapper.selectList(
                new LambdaQueryWrapper<IndividuationGuardianshipPrompt>()
                        .eq(!Strings.isEmpty(individuationGuardianshipPrompt.getContent()),IndividuationGuardianshipPrompt::getContent,individuationGuardianshipPrompt.getContent())
        );
    }

    /**
     * 新增青少年模式提示语
     *
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 结果
     */
    @Override
    public int insertIndividuationGuardianshipPrompt(IndividuationGuardianshipPrompt individuationGuardianshipPrompt) {
            return individuationGuardianshipPromptMapper.insert(individuationGuardianshipPrompt);
    }

    /**
     * 修改青少年模式提示语
     *
     * @param individuationGuardianshipPrompt 青少年模式提示语
     * @return 结果
     */
    @Override
    public int updateIndividuationGuardianshipPrompt(IndividuationGuardianshipPrompt individuationGuardianshipPrompt) {
        return individuationGuardianshipPromptMapper.updateById(individuationGuardianshipPrompt);
    }

    /**
     * 批量删除青少年模式提示语
     *
     * @param promptIds 需要删除的青少年模式提示语主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationGuardianshipPromptByPromptIds(Long[] promptIds) {
        return individuationGuardianshipPromptMapper.deleteIndividuationGuardianshipPromptByPromptIds(promptIds);
    }

    /**
     * 删除青少年模式提示语信息
     *
     * @param promptId 青少年模式提示语主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationGuardianshipPromptByPromptId(Long promptId) {
        return individuationGuardianshipPromptMapper.deleteById(promptId);
    }
    /**
     * 获取一条提示语
     *
     * @return 青少年模式提示语集合
     */
    public IndividuationGuardianshipPrompt getOne(){
        return individuationGuardianshipPromptMapper.getOne();
    }

}
