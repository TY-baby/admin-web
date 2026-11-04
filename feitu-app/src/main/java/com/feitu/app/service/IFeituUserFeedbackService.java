package com.feitu.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.app.domain.FeituUserFeedback;
import com.feitu.app.domain.dto.FeituUserFeedbackDto;

import java.util.List;

/**
 * 用户反馈Service接口
 * 
 * @author feitu
 * @date 2023-12-18
 */
public interface IFeituUserFeedbackService extends IService<FeituUserFeedback>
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
     * 批量删除用户反馈
     * 
     * @param ids 需要删除的用户反馈主键集合
     * @return 结果
     */
    public int deleteFeituUserFeedbackByIds(Long[] ids);

    /**
     * 删除用户反馈信息
     * 
     * @param id 用户反馈主键
     * @return 结果
     */
    public int deleteFeituUserFeedbackById(Long id);

    /***
     *	\* @param feituUserFeedbackDto 用户反馈数据
     *	\* @return boolean
     *  \* @Date 2023/12/18 18:35
     *  \* @Author Predator
     *  \* @Description
     *  \*  用户反馈
     **/
    boolean insertFeedback(FeituUserFeedbackDto feituUserFeedbackDto);
}
