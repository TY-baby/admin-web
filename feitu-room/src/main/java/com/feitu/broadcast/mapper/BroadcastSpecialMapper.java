package com.feitu.broadcast.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.BroadcastSpecial;

import java.util.List;

/**
 * 靓号管理Mapper接口
 *
 * @author feitu
 * @date 2023-10-19
 */
public interface BroadcastSpecialMapper extends BaseMapper<BroadcastSpecial>
{
    /**
     * 查询靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 靓号管理
     */
    public BroadcastSpecial selectBroadcastSpecialBySpecialId(Long specialId);

    /**
     * 查询靓号管理列表
     *
     * @param broadcastSpecial 靓号管理
     * @return 靓号管理集合
     */
    public List<BroadcastSpecial> selectBroadcastSpecialList(BroadcastSpecial broadcastSpecial);

    /**
     * 新增靓号管理
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    public int insertBroadcastSpecial(BroadcastSpecial broadcastSpecial);

    /**
     * 修改靓号管理
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    public int updateBroadcastSpecial(BroadcastSpecial broadcastSpecial);
    /**
     * 靓号绑定
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    public int giveSpecial(BroadcastSpecial broadcastSpecial);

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

    int specialExpireTime(BroadcastSpecial msg);
}
