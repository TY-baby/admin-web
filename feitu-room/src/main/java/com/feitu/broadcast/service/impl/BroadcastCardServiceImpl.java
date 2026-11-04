package com.feitu.broadcast.service.impl;

import java.util.List;

import com.feitu.broadcast.domain.dto.BroadcastCardDto;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import com.feitu.broadcast.service.IBroadcastGuildCardService;
import com.feitu.broadcast.utils.ProcessDateTimeUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastCardMapper;
import com.feitu.broadcast.domain.BroadcastCard;
import com.feitu.broadcast.service.IBroadcastCardService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.feitu.broadcast.constant.BaseConstans.CARD_MESS_0;
import static com.feitu.broadcast.constant.BaseConstans.CARD_MESS_1;
import static com.feitu.common.constant.NumberConstant.ZERO;

/**
 * 热门卡Service业务层处理
 *
 * @author LJ
 * @date 2023-11-14
 */
@Service
public class BroadcastCardServiceImpl extends ServiceImpl<BroadcastCardMapper, BroadcastCard> implements IBroadcastCardService {
    @Autowired
    private BroadcastCardMapper broadcastCardMapper;
   @Autowired
    private IBroadcastGuildCardService broadcastGuildCardService;

    /**
     * 查询热门卡
     *
     * @param cardId 热门卡主键
     * @return 热门卡
     */
    @Override
    public BroadcastCardVo selectBroadcastCardByCardId(Long cardId) {
        return broadcastCardMapper.selectBroadcastCardByCardId(cardId);
    }

    /**
     * 查询热门卡列表
     *
     * @param broadcastCard 热门卡
     * @return 热门卡
     */
    @Override
    public List<BroadcastCardVo> selectBroadcastCardList(BroadcastCardDto broadcastCard) {
        BroadcastCard bc = new BroadcastCard();
        BeanUtils.copyProperties(broadcastCard, bc);
        List<BroadcastCardVo> broadcastCards = broadcastCardMapper.selectBroadcastCardList(bc);
        return broadcastCards;
    }

    /**
     * 新增热门卡
     *
     * @param broadcastCard 热门卡
     * @return 结果
     */
    @Override
    public int insertBroadcastCard(BroadcastCardDto broadcastCard) {
        broadcastCard.setCreateBy(SecurityUtils.getUserId());
        return broadcastCardMapper.insert(ProcessDateTimeUtiles.dtoTopo(broadcastCard));
    }

    /**
     * 修改热门卡
     *
     * @param broadcastCard 热门卡
     * @return 结果
     */
    @Override
    public int updateBroadcastCard(BroadcastCardDto broadcastCard) {
        int i = broadcastCardMapper.updateBroadcastCard(ProcessDateTimeUtiles.dtoTopo(broadcastCard));
        if(i==ZERO)throw new BaseException(String.format(CARD_MESS_1,broadcastCard.getCardName()));
        return i;
    }

    /**
     * 批量删除热门卡
     *
     * @param cardIds 需要删除的热门卡主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardByCardIds(Long[] cardIds) {
        List<String> longs = broadcastGuildCardService.selectBroadcastGuildCardByGuildCardIds(cardIds);
        if (longs.size()!=0) throw new BaseException(String.format(CARD_MESS_0,longs.toString()));
        return broadcastCardMapper.deleteBroadcastCardByCardIds(cardIds);
    }

    /**
     * 删除热门卡信息
     *
     * @param cardId 热门卡主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardByCardId(Long cardId) {
        return broadcastCardMapper.deleteBroadcastCardByCardId(cardId);
    }

}
