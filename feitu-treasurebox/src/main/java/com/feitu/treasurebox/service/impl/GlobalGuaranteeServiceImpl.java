package com.feitu.treasurebox.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.treasurebox.mapper.GlobalGuaranteeMapper;
import com.feitu.treasurebox.domain.GlobalGuarantee;
import com.feitu.treasurebox.service.IGlobalGuaranteeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 扭蛋机全局保底Service业务层处理
 *
 * @author feitu
 * @date 2024-01-23
 */
@Service
public class GlobalGuaranteeServiceImpl extends ServiceImpl<GlobalGuaranteeMapper, GlobalGuarantee> implements IGlobalGuaranteeService {
    @Autowired
    private GlobalGuaranteeMapper globalGuaranteeMapper;

    /**
     * 查询扭蛋机全局保底
     *
     * @param id 扭蛋机全局保底主键
     * @return 扭蛋机全局保底
     */
    @Override
    public GlobalGuarantee selectGlobalGuaranteeById(Long id) {
        return globalGuaranteeMapper.selectGlobalGuaranteeById(id);
    }

    /**
     * 查询扭蛋机全局保底列表
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 扭蛋机全局保底
     */
    @Override
    public List<GlobalGuarantee> selectGlobalGuaranteeList(GlobalGuarantee globalGuarantee) {
        return globalGuaranteeMapper.selectGlobalGuaranteeList(globalGuarantee);
    }

    /**
     * 新增扭蛋机全局保底
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 结果
     */
    @Override
    public int insertGlobalGuarantee(GlobalGuarantee globalGuarantee) {
            return globalGuaranteeMapper.insertGlobalGuarantee(globalGuarantee);
    }

    /**
     * 修改扭蛋机全局保底
     *
     * @param globalGuarantee 扭蛋机全局保底
     * @return 结果
     */
    @Override
    public int updateGlobalGuarantee(GlobalGuarantee globalGuarantee) {
        return globalGuaranteeMapper.updateGlobalGuarantee(globalGuarantee);
    }

    /**
     * 批量删除扭蛋机全局保底
     *
     * @param ids 需要删除的扭蛋机全局保底主键
     * @return 结果
     */
    @Override
    public int deleteGlobalGuaranteeByIds(Long[] ids) {
        return globalGuaranteeMapper.deleteGlobalGuaranteeByIds(ids);
    }

    /**
     * 删除扭蛋机全局保底信息
     *
     * @param id 扭蛋机全局保底主键
     * @return 结果
     */
    @Override
    public int deleteGlobalGuaranteeById(Long id) {
        return globalGuaranteeMapper.deleteGlobalGuaranteeById(id);
    }
}
