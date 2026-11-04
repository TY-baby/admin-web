package com.feitu.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.system.mapper.RememberMeMapper;
import com.feitu.system.domain.RememberMe;
import com.feitu.system.service.IRememberMeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 记住我Service业务层处理
 *
 * @author feitu
 * @date 2024-01-25
 */
@Service
public class RememberMeServiceImpl extends ServiceImpl<RememberMeMapper, RememberMe> implements IRememberMeService {
    @Autowired
    private RememberMeMapper rememberMeMapper;

    /**
     * 查询记住我
     *
     * @param userName 记住我主键
     * @return 记住我
     */
    @Override
    public RememberMe selectRememberMeByUserName(String userName) {
        return rememberMeMapper.selectRememberMeByUserName(userName);
    }

    /**
     * 查询记住我列表
     *
     * @param rememberMe 记住我
     * @return 记住我
     */
    @Override
    public List<RememberMe> selectRememberMeList(RememberMe rememberMe) {
        return rememberMeMapper.selectRememberMeList(rememberMe);
    }

    /**
     * 新增记住我
     *
     * @param rememberMe 记住我
     * @return 结果
     */
    @Override
    public int insertRememberMe(RememberMe rememberMe) {
            return rememberMeMapper.insertRememberMe(rememberMe);
    }

    /**
     * 修改记住我
     *
     * @param rememberMe 记住我
     * @return 结果
     */
    @Override
    public int updateRememberMe(RememberMe rememberMe) {
        return rememberMeMapper.updateRememberMe(rememberMe);
    }

    /**
     * 批量删除记住我
     *
     * @param userNames 需要删除的记住我主键
     * @return 结果
     */
    @Override
    public int deleteRememberMeByUserNames(String[] userNames) {
        return rememberMeMapper.deleteRememberMeByUserNames(userNames);
    }

    /**
     * 删除记住我信息
     *
     * @param userName 记住我主键
     * @return 结果
     */
    @Override
    public int deleteRememberMeByUserName(String userName) {
        return rememberMeMapper.deleteRememberMeByUserName(userName);
    }
}
