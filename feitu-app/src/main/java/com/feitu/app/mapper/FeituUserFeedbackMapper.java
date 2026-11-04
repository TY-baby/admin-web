package com.feitu.app.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.app.domain.FeituUserFeedback;

import java.util.List;

/**
 * 用户反馈Mapper接口
 * 
 * @author feitu
 * @date 2023-12-18
 */
public interface FeituUserFeedbackMapper extends BaseMapper<FeituUserFeedback>
{
    /**
     * 查询用户反馈
     * 
     * @param id 用户反馈主键
     * @return 用户反馈
     */
    public FeituUserFeedback selectFeituUserFeedbackById(Long id);

    /**
     * 查询用户反馈列表
     * 
     * @param feituUserFeedback 用户反馈
     * @return 用户反馈集合
     */
    public List<FeituUserFeedback> selectFeituUserFeedbackList(FeituUserFeedback feituUserFeedback);

    /**
     * 新增用户反馈
     * 
     * @param feituUserFeedback 用户反馈
     * @return 结果
     */
    public int insertFeituUserFeedback(FeituUserFeedback feituUserFeedback);

    /**
     * 修改用户反馈
     * 
     * @param feituUserFeedback 用户反馈
     * @return 结果
     */
    public int updateFeituUserFeedback(FeituUserFeedback feituUserFeedback);

    /**
     * 删除用户反馈
     * 
     * @param id 用户反馈主键
     * @return 结果
     */
    public int deleteFeituUserFeedbackById(Long id);

    /**
     * 批量删除用户反馈
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFeituUserFeedbackByIds(Long[] ids);
}
