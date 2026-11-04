package com.feitu.law.mapper;

import java.util.List;

import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.domain.LawSpecial;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 靓号管理Mapper接口
 * 
 * @author LJ
 * @date 2023-12-04
 */
public interface LawSpecialMapper extends BaseMapper<LawSpecial>
{
    /**
     * 查询靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 靓号管理
     */
    public LawSpecial selectBroadcastSpecialBySpecialId(Long specialId);

    /**
     * 查询靓号管理列表
     *
     * @param lawSpecial 靓号管理
     * @return 靓号管理集合
     */
    public List<LawSpecial> selectBroadcastSpecialList(LawSpecial lawSpecial);

    /**
     * 新增靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    public int insertBroadcastSpecial(LawSpecial lawSpecial);

    /**
     * 修改靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    public int updateBroadcastSpecial(LawSpecial lawSpecial);


    /**
     * 删除靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialId(Long specialId);

    /**
     * 批量删除靓号管理
     *
     * @param specialIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialIds(Long[] specialIds);
    /**
     * 我的靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public  List<LawSpecial> mySpecial(LawSpecial lawSpecial);
    /**
     * 使用靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public  int useSpecial(LawSpecial lawSpecial);
    /**
     * 查询靓号管理列表
     */

    public List<LawSpecial> findList(LawSpecial lawSpecial);
    /**
     * 定时清理过期靓号
     */
    public int jobSpecial();
    /**
     * 获取购买历史记录
     */
    public  List<LawSpecial> purchaseRecord(LawSpecial lawSpecial);
}
