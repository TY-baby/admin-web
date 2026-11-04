package com.feitu.titivate.service;

import java.util.List;
import com.feitu.titivate.domain.AttireDressiup;

/**
 * 用户装扮记录Service接口
 * 
 * @author feitu
 * @date 2023-10-12
 */
public interface IAttireDressiupService 
{
    /**
     * 查询用户装扮记录
     * 
     * @param id 用户装扮记录主键
     * @return 用户装扮记录
     */
    public AttireDressiup selectAttireDressiupById(Long id);

    /**
     * 查询用户装扮记录列表
     * 
     * @param attireDressiup 用户装扮记录
     * @return 用户装扮记录集合
     */
    public List<AttireDressiup> selectAttireDressiupList(AttireDressiup attireDressiup);

    /**
     * 新增用户装扮记录
     * 
     * @param attireDressiup 用户装扮记录
     * @return 结果
     */
    public int insertAttireDressiup(AttireDressiup attireDressiup);

    /**
     * 修改用户装扮记录
     * 
     * @param attireDressiup 用户装扮记录
     * @return 结果
     */
    public int updateAttireDressiup(AttireDressiup attireDressiup);

    /**
     * 批量删除用户装扮记录
     * 
     * @param ids 需要删除的用户装扮记录主键集合
     * @return 结果
     */
    public int deleteAttireDressiupByIds(Long[] ids);

    /**
     * 删除用户装扮记录信息
     * 
     * @param id 用户装扮记录主键
     * @return 结果
     */
    public int deleteAttireDressiupById(Long id);
}
