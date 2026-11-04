package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.domain.FeituUserFeedback;
import com.feitu.app.domain.dto.FeituUserFeedbackDto;
import com.feitu.app.service.IFeituUserFeedbackService;
import com.feitu.app.mapper.FeituUserFeedbackMapper;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户反馈Service业务层处理
 *
 * @author feitu
 * @date 2023-12-18
 */
@Service
public class FeituUserFeedbackServiceImpl extends ServiceImpl<FeituUserFeedbackMapper, FeituUserFeedback> implements IFeituUserFeedbackService {

    /**
     * 查询用户反馈
     *
     * @param id 用户反馈主键
     * @return 用户反馈
     */
    @Override
    public FeituUserFeedback selectFeituUserFeedbackById(Long id) {
        return baseMapper.selectFeituUserFeedbackById(id);
    }

    /**
     * 查询用户反馈列表
     *
     * @param feituUserFeedback 用户反馈
     * @return 用户反馈
     */
    @Override
    public List<FeituUserFeedback> selectFeituUserFeedbackList(FeituUserFeedback feituUserFeedback) {
        return baseMapper.selectFeituUserFeedbackList(feituUserFeedback);
    }

    /**
     * 新增用户反馈
     *
     * @param feituUserFeedback 用户反馈
     * @return 结果
     */
    @Override
    public int insertFeituUserFeedback(FeituUserFeedback feituUserFeedback) {
            return baseMapper.insertFeituUserFeedback(feituUserFeedback);
    }

    /**
     * 修改用户反馈
     *
     * @param feituUserFeedback 用户反馈
     * @return 结果
     */
    @Override
    public int updateFeituUserFeedback(FeituUserFeedback feituUserFeedback) {
        return baseMapper.updateFeituUserFeedback(feituUserFeedback);
    }

    /**
     * 批量删除用户反馈
     *
     * @param ids 需要删除的用户反馈主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserFeedbackByIds(Long[] ids) {
        return baseMapper.deleteFeituUserFeedbackByIds(ids);
    }

    /**
     * 删除用户反馈信息
     *
     * @param id 用户反馈主键
     * @return 结果
     */
    @Override
    public int deleteFeituUserFeedbackById(Long id) {
        return baseMapper.deleteFeituUserFeedbackById(id);
    }

    /***
     *	\* @param feituUserFeedbackDto 用户反馈数据
     *	\* @return boolean
     *  \* @Date 2023/12/18 18:35
     *  \* @Author Predator
     *  \* @Description
     *  \*  用户反馈
     **/
    @Override
    public boolean insertFeedback(FeituUserFeedbackDto feituUserFeedbackDto) {
        //图片数量检测
        String[] imgs = feituUserFeedbackDto.getImgs();
        if(imgs.length > 9){
            throw new BaseException("反馈图片已达上限！");
        }
        FeituUserFeedback feituUserFeedback = new FeituUserFeedback();
        //拷贝数据
        BeanUtils.copyProperties(feituUserFeedbackDto,feituUserFeedback, FeituUserFeedback.class);
        //组合图片路径
        feituUserFeedback.setUrls(String.join(",", imgs));
        //天啊及userId
        feituUserFeedback.setUserId(SecurityUtils.getUserId());
        return baseMapper.insert(feituUserFeedback) > 0;
    }
}
