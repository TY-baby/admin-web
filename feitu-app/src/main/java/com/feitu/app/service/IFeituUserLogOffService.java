package com.feitu.app.service;

import java.util.List;

import com.feitu.app.domain.FeituUserLogOff;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户个人信息Service接口
 * 
 * @author feitu
 * @date 2024-01-15
 */
public interface IFeituUserLogOffService extends IService<FeituUserLogOff>
{
    /**
     * 查询用户个人信息
     * 
     * @param id 用户个人信息主键
     * @return 用户个人信息
     */
    public FeituUserLogOff selectFeituUserById(Long id);

    /**
     * 查询用户个人信息列表
     * 
     * @param feituUser 用户个人信息
     * @return 用户个人信息集合
     */
    public List<FeituUserLogOff> selectFeituUserList(FeituUserLogOff feituUser);



    /**
     * 修改用户个人信息
     *
     * @param status 用户个人信息
     * @return 结果
     */
    public int updateFeituUser(String status,Long userId);



}
