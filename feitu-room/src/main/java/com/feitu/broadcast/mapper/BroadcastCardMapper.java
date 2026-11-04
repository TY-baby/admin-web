package com.feitu.broadcast.mapper;

import java.util.List;
import java.util.Map;

import com.feitu.broadcast.domain.BroadcastCard;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import org.apache.ibatis.annotations.Param;

/**
 * 热门卡Mapper接口
 * 
 * @author LJ
 * @date 2023-11-14
 */
public interface BroadcastCardMapper extends BaseMapper<BroadcastCard>
{
    /**
     * 查询热门卡
     * 
     * @param cardId 热门卡主键
     * @return 热门卡
     */
    public BroadcastCardVo selectBroadcastCardByCardId(@Param("cardId") Long cardId);

    /**
     * 查询热门卡列表
     * 
     * @param broadcastCard 热门卡
     * @return 热门卡集合
     */
    public List<BroadcastCardVo> selectBroadcastCardList(BroadcastCard broadcastCard);

    /**
     * 新增热门卡
     * 
     * @param broadcastCard 热门卡
     * @return 结果
     */
    public int insertBroadcastCard(BroadcastCard broadcastCard);

    /**
     * 修改热门卡
     * 
     * @param broadcastCard 热门卡
     * @return 结果
     */
    public int updateBroadcastCard(BroadcastCard broadcastCard);

    /**
     * 删除热门卡
     * 
     * @param cardId 热门卡主键
     * @return 结果
     */
    public int deleteBroadcastCardByCardId(Long cardId);

    /**
     * 批量删除热门卡
     * 
     * @param cardIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastCardByCardIds(Long[] cardIds);
}
