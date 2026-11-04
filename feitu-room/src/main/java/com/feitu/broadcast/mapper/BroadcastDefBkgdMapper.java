package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastDefBkgd;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 系统默认房间背景图Mapper接口
 * 
 * @author feitu
 * @date 2023-12-18
 */
public interface BroadcastDefBkgdMapper extends BaseMapper<BroadcastDefBkgd>
{
    /**
     * 查询系统默认房间背景图
     * 
     * @param defBkgdId 系统默认房间背景图主键
     * @return 系统默认房间背景图
     */
    public BroadcastDefBkgd selectBroadcastDefBkgdByDefBkgdId(Long defBkgdId);

    /**
     * 查询系统默认房间背景图列表
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 系统默认房间背景图集合
     */
    public List<BroadcastDefBkgd> selectBroadcastDefBkgdList(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 新增系统默认房间背景图
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    public int insertBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 修改系统默认房间背景图
     * 
     * @param broadcastDefBkgd 系统默认房间背景图
     * @return 结果
     */
    public int updateBroadcastDefBkgd(BroadcastDefBkgd broadcastDefBkgd);

    /**
     * 删除系统默认房间背景图
     * 
     * @param defBkgdId 系统默认房间背景图主键
     * @return 结果
     */
    public int deleteBroadcastDefBkgdByDefBkgdId(Long defBkgdId);

    /**
     * 批量删除系统默认房间背景图
     * 
     * @param defBkgdIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastDefBkgdByDefBkgdIds(Long[] defBkgdIds);
    /**
     * 获取系统默认房间背景图详细信息
     */
    public int updateDefBkgd(@Param("defBkgdId") Long defBkgdId, @Param("roomId") Long roomId);
    /**
     * 获取一张默认图
     */
    public String getDefOne();
}
