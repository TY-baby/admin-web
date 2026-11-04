package com.feitu.noble.service;

import java.util.List;
import com.feitu.noble.domain.NoblePrivilege;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 贵族特权Service接口
 * 
 * @author feitu
 * @date 2023-11-03
 */
public interface INoblePrivilegeService extends IService<NoblePrivilege>
{
    /**
     * 查询贵族特权
     * 
     * @param privilegeId 贵族特权主键
     * @return 贵族特权
     */
    public NoblePrivilege selectNoblePrivilegeByPrivilegeId(Long privilegeId);

    /**
     * 查询贵族特权列表
     * 
     * @param noblePrivilege 贵族特权
     * @return 贵族特权集合
     */
    public List<NoblePrivilege> selectNoblePrivilegeList(NoblePrivilege noblePrivilege);

    /**
     * 新增贵族特权
     * 
     * @param noblePrivilege 贵族特权
     * @return 结果
     */
    public int insertNoblePrivilege(NoblePrivilege noblePrivilege);

    /**
     * 修改贵族特权
     * 
     * @param noblePrivilege 贵族特权
     * @return 结果
     */
    public int updateNoblePrivilege(NoblePrivilege noblePrivilege);

    /**
     * 批量删除贵族特权
     * 
     * @param privilegeIds 需要删除的贵族特权主键集合
     * @return 结果
     */
    public int deleteNoblePrivilegeByPrivilegeIds(Long[] privilegeIds);

    /**
     * 删除贵族特权信息
     * 
     * @param privilegeId 贵族特权主键
     * @return 结果
     */
    public int deleteNoblePrivilegeByPrivilegeId(Long privilegeId);
}
