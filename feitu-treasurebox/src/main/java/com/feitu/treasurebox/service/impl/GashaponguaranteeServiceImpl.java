package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Gashaponguarantee;
import com.feitu.treasurebox.mapper.GashaponguaranteeMapper;
import com.feitu.treasurebox.service.IGashaponguaranteeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 扭蛋机保底Service业务层处理
 *
 * @author feitu
 * @date 2024-01-16
 */
@Service
public class GashaponguaranteeServiceImpl extends ServiceImpl<GashaponguaranteeMapper, Gashaponguarantee> implements IGashaponguaranteeService {
    @Autowired
    private GashaponguaranteeMapper gashaponguaranteeMapper;

    /**
     * 查询扭蛋机保底
     *
     * @param id 扭蛋机保底主键
     * @return 扭蛋机保底
     */
    @Override
    public Gashaponguarantee selectGashaponguaranteeById(Long id) {
        return gashaponguaranteeMapper.selectGashaponguaranteeById(id);
    }

    /**
     * 查询扭蛋机保底列表
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 扭蛋机保底
     */
    @Override
    public List<Gashaponguarantee> selectGashaponguaranteeList(Gashaponguarantee gashaponguarantee) {
        return gashaponguaranteeMapper.selectGashaponguaranteeList(gashaponguarantee);
    }

    /**
     * 新增扭蛋机保底
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 结果
     */
    @Override
    public int insertGashaponguarantee(Gashaponguarantee gashaponguarantee) {
            return gashaponguaranteeMapper.insertGashaponguarantee(gashaponguarantee);
    }

    /**
     * 修改扭蛋机保底
     *
     * @param gashaponguarantee 扭蛋机保底
     * @return 结果
     */
    @Override
    public int updateGashaponguarantee(Gashaponguarantee gashaponguarantee) {
        return gashaponguaranteeMapper.updateGashaponguarantee(gashaponguarantee);
    }

    /**
     * 批量删除扭蛋机保底
     *
     * @param ids 需要删除的扭蛋机保底主键
     * @return 结果
     */
    @Override
    public int deleteGashaponguaranteeByIds(Long[] ids) {
        return gashaponguaranteeMapper.deleteGashaponguaranteeByIds(ids);
    }

    /**
     * 删除扭蛋机保底信息
     *
     * @param id 扭蛋机保底主键
     * @return 结果
     */
    @Override
    public int deleteGashaponguaranteeById(Long id) {
        return gashaponguaranteeMapper.deleteGashaponguaranteeById(id);
    }
}
