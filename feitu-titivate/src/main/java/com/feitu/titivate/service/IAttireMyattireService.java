package com.feitu.titivate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.titivate.domain.dto.AttireMyAttireDTO;

import java.util.List;

/**
 * 我的装扮Service接口
 *
 * @author feitu
 * @date 2023-10-12
 */
public interface IAttireMyattireService
{
    /**
     * 查询我的装扮
     *
     * @param id 我的装扮主键
     * @return 我的装扮
     */
    public AttireMyattire selectAttireMyattireById(Long id);

    /**
     * 查询我的装扮列表
     *
     * @param attireMyattire 我的装扮
     * @return 我的装扮集合
     */
    public List<AttireMyattire> selectAttireMyattireList(AttireMyattire attireMyattire);

    /**
     * 新增我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    public int insertAttireMyattire(AttireMyattire attireMyattire);

    /**
     * 修改我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    public int updateAttireMyattire(AttireMyattire attireMyattire);

    /**
     * 批量删除我的装扮
     *
     * @param ids 需要删除的我的装扮主键集合
     * @return 结果
     */
    public int deleteAttireMyattireByIds(Long[] ids);

    /**
     * 删除我的装扮信息
     *
     * @param id 我的装扮主键
     * @return 结果
     */
    public int deleteAttireMyattireById(Long id);

    int updateAttireMyattireUserId(AttireMyattire attireMyattire);

    SysUserInformation use(AttireMyAttireDTO myAttireId);

    List<AttireMyattire> myAttireList(Long type);

    void cancellation();

//    int updateBatchByUserIdAndShopId(List<AttireMyattire> updates);
}
