package com.feitu.broadcast.mapper;

import java.util.List;
import java.util.Map;

import com.feitu.broadcast.domain.BroadcastGuildCard;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 公会热门卡关联Mapper接口
 * 
 * @author feitu
 * @date 2023-11-16
 */
public interface BroadcastGuildCardMapper extends BaseMapper<BroadcastGuildCard>
{
    /**
     * 查询公会热门卡关联
     * 
     * @param guildCardId 公会热门卡关联主键
     * @return 公会热门卡关联
     */
    public BroadcastGuildCard selectBroadcastGuildCardByGuildCardId(Long guildCardId);

    /**
     * 查询公会热门卡关联列表
     * 
     * @param broadcastGuildCard 公会热门卡关联
     * @return 公会热门卡关联集合
     */
    public List<BroadcastGuildCard> selectBroadcastGuildCardList(BroadcastGuildCard broadcastGuildCard);

    /**
     * 新增公会热门卡关联
     * 
     * @param broadcastGuildCard 公会热门卡关联
     * @return 结果
     */
    public int insertBroadcastGuildCard(BroadcastGuildCard broadcastGuildCard);

    /**
     * 修改公会热门卡关联
     * 
     * @param broadcastGuildCard 公会热门卡关联
     * @return 结果
     */
    public int updateBroadcastGuildCard(BroadcastGuildCard broadcastGuildCard);

    /**
     * 删除公会热门卡关联
     * 
     * @param guildCardId 公会热门卡关联主键
     * @return 结果
     */
    public int deleteBroadcastGuildCardByGuildCardId(Long guildCardId);
    /**
     * 根据公会id获取卡片列表
     */
    public  List<BroadcastGuildCard>  getCardInfo(Long guildId);
    /**
     * 根据热门卡ID批量查询公会热门卡关联
     *
     * @param cardIds 需要删除的公会热门卡关联主键集合
     * @return 结果
     */
    public List<String>  selectBroadcastGuildCardByGuildCardIds(Long[] cardIds);
    /**
     * 批量删除公会热门卡关联
     * 
     * @param guildCardIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastGuildCardByGuildCardIds(Long[] guildCardIds);
    /**
     * 根据公会id和卡片id修改使用数
     */
    public  int usingCard(Long guildCardId);
    /**
     * 根据公会id和卡片id获取公会剩余可使用卡片数
     */
    public  int getResidueCard(Long guildCardId);
}
