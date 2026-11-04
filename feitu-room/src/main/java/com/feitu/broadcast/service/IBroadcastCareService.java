package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCare;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 关注Service接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastCareService extends IService<BroadcastCare>
{
    /**
     * 查询关注
     * 
     * @param careId 关注主键
     * @return 关注
     */
    public BroadcastCare selectBroadcastCareByCareId(Long careId);

    /**
     * 查询关注列表
     * 
     * @param broadcastCare 关注
     * @return 关注集合
     */
    public List<BroadcastCare> selectBroadcastCareList(BroadcastCare broadcastCare);

    /**
     * 新增关注
     * 
     * @param broadcastCare 关注
     * @return 结果
     */
    public int insertBroadcastCare(BroadcastCare broadcastCare);

    /**
     * 修改关注
     * 
     * @param broadcastCare 关注
     * @return 结果
     */
    public int updateBroadcastCare(BroadcastCare broadcastCare);

    /**
     * 批量删除关注
     * 
     * @param careIds 需要删除的关注主键集合
     * @return 结果
     */
    public int deleteBroadcastCareByCareIds(Long[] careIds);

    /**
     * 删除关注信息
     * 
     * @param careId 关注主键
     * @return 结果
     */
    public int deleteBroadcastCareByCareId(Long careId);
}
