package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.common.core.domain.AjaxResult;
import org.springframework.validation.annotation.Validated;

/**
 * 主持人管理Service接口
 * 
 * @author LJ
 * @date 2023-11-14
 */
public interface IBroadcastRoleArrangeService extends IService<BroadcastRoleArrange>
{
    /**
     * 查询主持人管理
     * 
     * @param arrangeId 主持人管理主键
     * @return 主持人管理
     */
    public BroadcastRoleArrange selectBroadcastRoleArrangeByArrangeId(Long arrangeId);
    /**
     * 查询角色管理列表
     *
     * @return 主持人管理
     */
    public List<BroadcastRoleArrange>  findByRoleId(String roomRoleKey,Long roomId);
    /**
     * 查询主持人管理列表
     * 
     * @param broadcastRoleArrange 主持人管理
     * @return 主持人管理集合
     */
    public List<BroadcastRoleArrange> selectBroadcastRoleArrangeList(BroadcastRoleArrange broadcastRoleArrange);

    /**
     * 新增主持人管理
     * 
     * @param broadcastRoleArrange 主持人管理
     * @return 结果
     */
    public int insertBroadcastRoleArrange(BroadcastRoleArrange broadcastRoleArrange);

    /**
     * 修改主持人管理
     * 
     * @param broadcastRoleArrange 主持人管理
     * @return 结果
     */
    public int updateBroadcastRoleArrange(BroadcastRoleArrange broadcastRoleArrange);

    /**
     * 批量删除主持人管理
     * 
     * @param arrangeIds 需要删除的主持人管理主键集合
     * @return 结果
     */
    public int deleteBroadcastRoleArrangeByArrangeIds(Long[] arrangeIds);

    /**
     * 删除主持人管理信息
     * 
     * @param arrangeId 主持人管理主键
     * @return 结果
     */
    public int deleteBroadcastRoleArrangeByArrangeId(Long arrangeId);
    /**
     * 操作主持人
     */
    String operateRole(BroadcastRoleArrange broadcastRoleArrange);
    /**
     * 验证用户是否为房间主持人
     */
    List<BroadcastRoleArrange>  checkUserIdForRoom(BroadcastRoleArrange broadcastRoleArrange);
}
