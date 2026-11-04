package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Gashaponguarantee;

import java.util.List;

/**
 * 扭蛋机保底Service接口
 *
 * @author feitu
 * @date 2024-01-16
 */
public interface IGashaponguaranteeService extends IService<Gashaponguarantee>
{
    /**
     * 查询扭蛋机保底
     *
     * @param id 扭蛋机保底主键
     * @return 扭蛋机保底
     */
    public Gashaponguarantee selectGashaponguaranteeById(Long id);

    /**
     * 查询扭蛋机保底列表
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 扭蛋机保底集合
     */
    public List<Gashaponguarantee> selectGashaponguaranteeList(Gashaponguarantee gashaponguarantee);

    /**
     * 新增扭蛋机保底
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 结果
     */
    public int insertGashaponguarantee(Gashaponguarantee gashaponguarantee);

    /**
     * 修改扭蛋机保底
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 结果
     */
    public int updateGashaponguarantee(Gashaponguarantee gashaponguarantee);

    /**
     * 批量删除扭蛋机保底
     *
     * @param ids 需要删除的扭蛋机保底主键集合
     * @return 结果
     */
    public int deleteGashaponguaranteeByIds(Long[] ids);

    /**
     * 删除扭蛋机保底信息
     *
     * @param id 扭蛋机保底主键
     * @return 结果
     */
    public int deleteGashaponguaranteeById(Long id);
}
