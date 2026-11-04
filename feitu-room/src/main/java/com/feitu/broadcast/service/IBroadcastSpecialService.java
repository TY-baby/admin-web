package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastSpecial;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 靓号管理Service接口
 * 
 * @author feitu
 * @date 2023-10-19
 */
public interface IBroadcastSpecialService extends IService<BroadcastSpecial>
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
     * 赠送
     *
     * @param broadcastSpecial 靓号管理
     * @return 结果
     */
    public int giveSpecial(BroadcastSpecial broadcastSpecial);
    /**
     * 批量删除靓号管理
     * 
     * @param specialIds 需要删除的靓号管理主键集合
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialIds(List<Long> specialIds);

    /**
     * 删除靓号管理信息
     * 
     * @param specialId 靓号管理主键
     * @return 结果
     */
    public int deleteBroadcastSpecialBySpecialId(Long specialId);
}
