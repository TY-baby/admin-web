package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastRoleArrange;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 主持人管理Mapper接口
 * 
 * @author LJ
 * @date 2023-11-14
 */
public interface BroadcastRoleArrangeMapper extends BaseMapper<BroadcastRoleArrange>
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
     */
    public List<BroadcastRoleArrange> findByRoleId(@Param("roomRoleKey") String roomRoleKey,@Param("roomId")  Long roomId);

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
     * 删除主持人管理
     * 
     * @param arrangeId 主持人管理主键
     * @return 结果
     */
    public int deleteBroadcastRoleArrangeByArrangeId(Long arrangeId);

    /**
     * 批量删除主持人管理
     * 
     * @param arrangeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRoleArrangeByArrangeIds(Long[] arrangeIds);
    /**
     * 插入日志
     *
     * @param arrangeId
     * @return 结果
     */
    public int addLog(Long arrangeId);
    /**
     * 验证用户是否为房间主持人或管理
     */
    public List<BroadcastRoleArrange> checkUserIdForRoom(BroadcastRoleArrange broadcastRoleArrange);

}
