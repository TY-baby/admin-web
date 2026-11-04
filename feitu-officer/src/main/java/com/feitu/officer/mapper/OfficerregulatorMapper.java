package com.feitu.officer.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.officer.domain.OfficerreguLator;

import java.util.List;

/**
 * 客服管理Mapper接口
 *
 * @author feitu
 * @date 2024-01-02
 */
public interface OfficerregulatorMapper extends BaseMapper<OfficerreguLator>
{
    /**
     * 查询客服管理
     *
     * @param id 客服管理主键
     * @return 客服管理
     */
    public OfficerreguLator selectOfficerregulatorById(Long id);

    /**
     * 查询客服管理列表
     *
     * @param officerregulator 客服管理
     * @return 客服管理集合
     */
    public List<OfficerreguLator> selectOfficerregulatorList(OfficerreguLator officerregulator);

    /**
     * 新增客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    public int insertOfficerregulator(OfficerreguLator officerregulator);

    /**
     * 修改客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    public int updateOfficerregulator(OfficerreguLator officerregulator);

    /**
     * 删除客服管理
     *
     * @param id 客服管理主键
     * @return 结果
     */
    public int deleteOfficerregulatorById(Long id);

    /**
     * 批量删除客服管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOfficerregulatorByIds(Long[] ids);

    /**
     * 根据userId查询客服
     * @param id
     * @return
     */
    OfficerreguLator selectByUserId(Long id);

    /**
     *
     * 获取所有被激活客服
     * @return
     */
    List<OfficerreguLator> getAllOfficer();

    /**
     * 获取所有刚注册的客服
     * @return
     */
    List<SysUser> getOfficersOfNotOnline();

}
