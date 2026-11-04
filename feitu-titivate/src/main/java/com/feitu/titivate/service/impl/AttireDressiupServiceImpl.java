package com.feitu.titivate.service.impl;

import com.feitu.titivate.domain.AttireDressiup;
import com.feitu.titivate.mapper.AttireDressiupMapper;
import com.feitu.titivate.service.IAttireDressiupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 用户装扮记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-12
 */
@Service
public class AttireDressiupServiceImpl implements IAttireDressiupService
{
    @Autowired
    private AttireDressiupMapper attireDressiupMapper;

    /**
     * 查询用户装扮记录
     *
     * @param id 用户装扮记录主键
     * @return 用户装扮记录
     */
    @Override
    public AttireDressiup selectAttireDressiupById(Long id)
    {
        return attireDressiupMapper.selectAttireDressiupById(id);
    }

    /**
     * 查询用户装扮记录列表
     *
     * @param attireDressiup 用户装扮记录
     * @return 用户装扮记录
     */
    @Override
    public List<AttireDressiup> selectAttireDressiupList(AttireDressiup attireDressiup)
    {
        return attireDressiupMapper.selectAttireDressiupList(attireDressiup);
    }

    /**
     * 新增用户装扮记录
     *
     * @param attireDressiup 用户装扮记录
     * @return 结果
     */
    @Override
    public int insertAttireDressiup(AttireDressiup attireDressiup)
    {
        Date date = new Date();
        attireDressiup.setCreatedTime(date);
        return attireDressiupMapper.insertAttireDressiup(attireDressiup);
    }

    /**
     * 修改用户装扮记录
     *
     * @param attireDressiup 用户装扮记录
     * @return 结果
     */
    @Override
    public int updateAttireDressiup(AttireDressiup attireDressiup)
    {
        return attireDressiupMapper.updateAttireDressiup(attireDressiup);
    }

    /**
     * 批量删除用户装扮记录
     *
     * @param ids 需要删除的用户装扮记录主键
     * @return 结果
     */
    @Override
    public int deleteAttireDressiupByIds(Long[] ids)
    {
        return attireDressiupMapper.deleteAttireDressiupByIds(ids);
    }

    /**
     * 删除用户装扮记录信息
     *
     * @param id 用户装扮记录主键
     * @return 结果
     */
    @Override
    public int deleteAttireDressiupById(Long id)
    {
        return attireDressiupMapper.deleteAttireDressiupById(id);
    }
}
