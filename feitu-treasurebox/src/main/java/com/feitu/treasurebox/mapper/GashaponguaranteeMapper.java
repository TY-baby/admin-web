package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.treasurebox.domain.Gashaponguarantee;

import java.util.List;

/**
 * 扭蛋机保底Mapper接口
 *
 * @author feitu
 * @date 2024-01-16
 */
public interface GashaponguaranteeMapper extends BaseMapper<Gashaponguarantee>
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
     * 删除扭蛋机保底
     *
     * @param id 扭蛋机保底主键
     * @return 结果
     */
    public int deleteGashaponguaranteeById(Long id);

    /**
     * 批量删除扭蛋机保底
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGashaponguaranteeByIds(Long[] ids);

    /**
     * 查询当前用户的保底次数
     * @return
     */
    Gashaponguarantee selectByUserId(Long userId);



}
