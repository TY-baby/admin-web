package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastPrompt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 提示语Mapper接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface BroadcastPromptMapper extends BaseMapper<BroadcastPrompt>
{
    /**
     * 查询提示语
     * 
     * @param promeptId 提示语主键
     * @return 提示语
     */
    public BroadcastPrompt selectBroadcastPromptByPromeptId(Long promeptId);

    /**
     * 查询提示语列表
     * 
     * @param broadcastPrompt 提示语
     * @return 提示语集合
     */
    public List<BroadcastPrompt> selectBroadcastPromptList(BroadcastPrompt broadcastPrompt);

    /**
     * 新增提示语
     * 
     * @param broadcastPrompt 提示语
     * @return 结果
     */
    public int insertBroadcastPrompt(BroadcastPrompt broadcastPrompt);

    /**
     * 修改提示语
     * 
     * @param broadcastPrompt 提示语
     * @return 结果
     */
    public int updateBroadcastPrompt(BroadcastPrompt broadcastPrompt);

    /**
     * 删除提示语
     * 
     * @param promeptId 提示语主键
     * @return 结果
     */
    public int deleteBroadcastPromptByPromeptId(Long promeptId);

    /**
     * 批量删除提示语
     * 
     * @param promeptIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastPromptByPromeptIds(Long[] promeptIds);
}
