package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCollect;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.dto.BroadcastCollectDto;
import com.feitu.broadcast.domain.vo.BroadcastCollectVo;
import org.apache.ibatis.annotations.Param;

/**
 * 收藏Mapper接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface BroadcastCollectMapper extends BaseMapper<BroadcastCollect>
{
    /**
     * 查询收藏
     * 
     * @param collectId 收藏主键
     * @return 收藏
     */
    public BroadcastCollect selectBroadcastUserIdCollectId(@Param("collectId") Long collectId, @Param("guildId") Long guildId);

    /**
     * 查询收藏列表
     * 
     * @param broadcastCollectDto 收藏
     * @return 收藏集合
     */
    public List<BroadcastCollectVo> selectBroadcastCollectList(BroadcastCollectDto broadcastCollectDto);

    /**
     * 新增收藏
     * 
     * @param broadcastCollect 收藏
     * @return 结果
     */
    public int insertBroadcastCollect(BroadcastCollectDto broadcastCollect);

    /**
     * 修改收藏
     * 
     * @param broadcastCollect 收藏
     * @return 结果
     */
    public int updateBroadcastCollect(BroadcastCollect broadcastCollect);

    /**
     * 删除收藏
     * 
     * @param collectId 收藏主键
     * @return 结果
     */
    public int deleteBroadcastCollectByCollectId(Long collectId);
    /**
     * 查看收藏
     */
    public List<BroadcastCollect> findByCollect(BroadcastCollect broadcastCollect);

    /**
     * 批量删除收藏
     * 
     * @param collectIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastCollectByCollectIds(Long[] collectIds);
}
