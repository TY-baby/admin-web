package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.constant.NumberConstant;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastPromptMapper;
import com.feitu.broadcast.domain.BroadcastPrompt;
import com.feitu.broadcast.service.IBroadcastPromptService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.BaseConstans.PROMPT_MESS_0;

/**
 * 提示语Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
public class BroadcastPromptServiceImpl extends ServiceImpl<BroadcastPromptMapper, BroadcastPrompt> implements IBroadcastPromptService {
    @Autowired
    private BroadcastPromptMapper broadcastPromptMapper;

    /**
     * 查询提示语
     *
     * @param promeptId 提示语主键
     * @return 提示语
     */
    @Override
    public BroadcastPrompt selectBroadcastPromptByPromeptId(Long promeptId) {
        return broadcastPromptMapper.selectBroadcastPromptByPromeptId(promeptId);
    }

    /**
     * 查询提示语列表
     *
     * @param broadcastPrompt 提示语
     * @return 提示语
     */
    @Override
    public List<BroadcastPrompt> selectBroadcastPromptList(BroadcastPrompt broadcastPrompt) {
        LambdaQueryWrapper<BroadcastPrompt> lambdaQueryWrapper = new LambdaQueryWrapper<BroadcastPrompt>();
        return broadcastPromptMapper.selectList(lambdaQueryWrapper);
    }

    /**
     * 新增提示语
     *
     * @param broadcastPrompt 提示语
     * @return 结果
     */
    @Override
    public int insertBroadcastPrompt(BroadcastPrompt broadcastPrompt) {
        broadcastPrompt.setCreateBy(SecurityUtils.getUserId());
        return broadcastPromptMapper.insert(broadcastPrompt);
    }

    /**
     * 修改提示语
     *
     * @param broadcastPrompt 提示语
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public int updateBroadcastPrompt(BroadcastPrompt broadcastPrompt) {
        broadcastPrompt.setPromeptStatus(broadcastPrompt.getPromeptStatus()==0?1:0);
        if (broadcastPrompt.getPromeptStatus() == NumberConstant.ZERO) {
            LambdaQueryWrapper<BroadcastPrompt> lambdaQueryWrapper = new LambdaQueryWrapper<BroadcastPrompt>();
            lambdaQueryWrapper.eq(BroadcastPrompt::getPromeptStatus, broadcastPrompt.getPromeptStatus());
            BroadcastPrompt one = broadcastPromptMapper.selectOne(lambdaQueryWrapper);
            if (one != null) {
                throw new RuntimeException(PROMPT_MESS_0);
            };
        }
        broadcastPrompt.setUpdateBy(SecurityUtils.getUserId());
        return broadcastPromptMapper.updateById(broadcastPrompt);
    }

    /**
     * 批量删除提示语
     *
     * @param promeptIds 需要删除的提示语主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastPromptByPromeptIds(Long[] promeptIds) {
        return broadcastPromptMapper.deleteBroadcastPromptByPromeptIds(promeptIds);
    }

    /**
     * 删除提示语信息
     *
     * @param promeptId 提示语主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastPromptByPromeptId(Long promeptId) {
        return broadcastPromptMapper.deleteBroadcastPromptByPromeptId(promeptId);
    }
}
