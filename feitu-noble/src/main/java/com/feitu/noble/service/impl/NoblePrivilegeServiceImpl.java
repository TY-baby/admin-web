package com.feitu.noble.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.DateUtils;
import com.feitu.noble.domain.NoblePrivilege;
import com.feitu.noble.mapper.NoblePrivilegeMapper;
import com.feitu.noble.service.INoblePrivilegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 贵族特权Service业务层处理
 *
 * @author feitu
 * @date 2023-11-03
 */
@Service
public class NoblePrivilegeServiceImpl extends ServiceImpl<NoblePrivilegeMapper, NoblePrivilege> implements INoblePrivilegeService {
    @Autowired
    private NoblePrivilegeMapper noblePrivilegeMapper;

    /**
     * 查询贵族特权
     *
     * @param privilegeId 贵族特权主键
     * @return 贵族特权
     */
    @Override
    public NoblePrivilege selectNoblePrivilegeByPrivilegeId(Long privilegeId) {
        return noblePrivilegeMapper.selectNoblePrivilegeByPrivilegeId(privilegeId);
    }

    /**
     * 查询贵族特权列表
     *
     * @param noblePrivilege 贵族特权
     * @return 贵族特权
     */
    @Override
    public List<NoblePrivilege> selectNoblePrivilegeList(NoblePrivilege noblePrivilege) {
        return noblePrivilegeMapper.selectNoblePrivilegeList(noblePrivilege);
    }

    /**
     * 新增贵族特权
     *
     * @param noblePrivilege 贵族特权
     * @return 结果
     */
    @Override
    public int insertNoblePrivilege(NoblePrivilege noblePrivilege) {
        noblePrivilege.setStatus(0);
        noblePrivilege.setIsDelete(0);
        noblePrivilege.setCreatedTime(DateUtils.getNowDate());
        return noblePrivilegeMapper.insertNoblePrivilege(noblePrivilege);
    }

    /**
     * 修改贵族特权
     *
     * @param noblePrivilege 贵族特权
     * @return 结果
     */
    @Override
    public int updateNoblePrivilege(NoblePrivilege noblePrivilege) {
        return noblePrivilegeMapper.updateNoblePrivilege(noblePrivilege);
    }

    /**
     * 批量删除贵族特权
     *
     * @param privilegeIds 需要删除的贵族特权主键
     * @return 结果
     */
    @Override
    public int deleteNoblePrivilegeByPrivilegeIds(Long[] privilegeIds) {
        return noblePrivilegeMapper.deleteNoblePrivilegeByPrivilegeIds(privilegeIds);
    }

    /**
     * 删除贵族特权信息
     *
     * @param privilegeId 贵族特权主键
     * @return 结果
     */
    @Override
    public int deleteNoblePrivilegeByPrivilegeId(Long privilegeId) {
        return noblePrivilegeMapper.deleteNoblePrivilegeByPrivilegeId(privilegeId);
    }
}
