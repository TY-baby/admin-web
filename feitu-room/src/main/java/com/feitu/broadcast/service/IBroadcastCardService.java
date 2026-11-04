package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCard;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.dto.BroadcastCardDto;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import com.feitu.common.core.page.TableDataInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 热门卡Service接口
 * 
 * @author LJ
 * @date 2023-11-14
 */
public interface IBroadcastCardService extends IService<BroadcastCard>
{
    /**
     * 查询热门卡
     * 
     * @param cardId 热门卡主键
     * @return 热门卡
     */
    public BroadcastCardVo selectBroadcastCardByCardId(Long cardId);

    /**
     * 查询热门卡列表
     * 
     * @param broadcastCard 热门卡
     * @return 热门卡集合
     */
    public List<BroadcastCardVo> selectBroadcastCardList(BroadcastCardDto broadcastCard);

    /**
     * 新增热门卡
     * 
     * @param broadcastCard 热门卡
     * @return 结果
     */
    public int insertBroadcastCard(BroadcastCardDto broadcastCard);

    /**
     * 修改热门卡
     * 
     * @param broadcastCard 热门卡
     * @return 结果
     */
    public int updateBroadcastCard(BroadcastCardDto broadcastCard);

    /**
     * 批量删除热门卡
     * 
     * @param cardIds 需要删除的热门卡主键集合
     * @return 结果
     */
    public int deleteBroadcastCardByCardIds(Long[] cardIds);

    /**
     * 删除热门卡信息
     * 
     * @param cardId 热门卡主键
     * @return 结果
     */
    public int deleteBroadcastCardByCardId(Long cardId);

}
