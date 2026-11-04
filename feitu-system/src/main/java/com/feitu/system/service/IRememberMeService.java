package com.feitu.system.service;

import java.util.List;
import com.feitu.system.domain.RememberMe;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 记住我Service接口
 * 
 * @author feitu
 * @date 2024-01-25
 */
public interface IRememberMeService extends IService<RememberMe>
{
    /**
     * 查询记住我
     * 
     * @param userName 记住我主键
     * @return 记住我
     */
    public RememberMe selectRememberMeByUserName(String userName);

    /**
     * 查询记住我列表
     * 
     * @param rememberMe 记住我
     * @return 记住我集合
     */
    public List<RememberMe> selectRememberMeList(RememberMe rememberMe);

    /**
     * 新增记住我
     * 
     * @param rememberMe 记住我
     * @return 结果
     */
    public int insertRememberMe(RememberMe rememberMe);

    /**
     * 修改记住我
     * 
     * @param rememberMe 记住我
     * @return 结果
     */
    public int updateRememberMe(RememberMe rememberMe);

    /**
     * 批量删除记住我
     * 
     * @param userNames 需要删除的记住我主键集合
     * @return 结果
     */
    public int deleteRememberMeByUserNames(String[] userNames);

    /**
     * 删除记住我信息
     * 
     * @param userName 记住我主键
     * @return 结果
     */
    public int deleteRememberMeByUserName(String userName);
}
