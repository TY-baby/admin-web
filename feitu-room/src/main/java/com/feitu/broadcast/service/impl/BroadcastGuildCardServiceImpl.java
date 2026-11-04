package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastCardSendLog;
import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastCardSendLogService;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.exception.base.TransactionalExcepion;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastGuildCardMapper;
import com.feitu.broadcast.domain.BroadcastGuildCard;
import com.feitu.broadcast.service.IBroadcastGuildCardService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.BaseConstans.CARD_MESS_3;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 公会热门卡关联Service业务层处理
 *
 * @author feitu
 * @date 2023-11-16
 */
@Service
public class BroadcastGuildCardServiceImpl extends ServiceImpl<BroadcastGuildCardMapper, BroadcastGuildCard> implements IBroadcastGuildCardService {
    @Autowired
    private BroadcastGuildCardMapper broadcastGuildCardMapper;
    @Autowired
    private IBroadcastGuildService broadcastGuildService;

    @Autowired
    private IBroadcastCardSendLogService iBroadcastCardSendLogService;

    /**
     * 查询公会热门卡关联
     *
     * @param guildCardId 公会热门卡关联主键
     * @return 公会热门卡关联
     */
    @Override
    public BroadcastGuildCard selectBroadcastGuildCardByGuildCardId(Long guildCardId) {
        return broadcastGuildCardMapper.selectBroadcastGuildCardByGuildCardId(guildCardId);
    }

    /**
     * 查询公会热门卡关联列表
     *
     * @param broadcastGuildCard 公会热门卡关联
     * @return 公会热门卡关联
     */
    @Override
    public List<BroadcastGuildCard> selectBroadcastGuildCardList(BroadcastGuildCard broadcastGuildCard) {
        return broadcastGuildCardMapper.selectBroadcastGuildCardList(broadcastGuildCard);
    }

    /**
     * 新增公会热门卡关联
     *
     * @param broadcastGuildCard 公会热门卡关联
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBroadcastGuildCard(BroadcastGuildCard broadcastGuildCard) {
        Long userId=SecurityUtils.getUserId();
        //判断公会是否存在
        broadcastGuildService.ifExist(broadcastGuildCard.getGuildId());
        //判断赠送卡是否相同
        BroadcastGuildCard bgc = broadcastGuildCardMapper.selectOne(new LambdaQueryWrapper<BroadcastGuildCard>()
                .eq(BroadcastGuildCard::getGuildId, broadcastGuildCard.getGuildId())
                .eq(BroadcastGuildCard::getCardId, broadcastGuildCard.getCardId())
        );
        broadcastGuildCard.setCardAccess(ZERO_STRING);
        int i=0;
        try {
            //写入日志
            BroadcastCardSendLog broadcastCardSendLog = MyBeanUtils.entityListToVO(broadcastGuildCard, BroadcastCardSendLog.class);
            broadcastCardSendLog.setSendNumber(broadcastGuildCard.getCardTotal());
            broadcastCardSendLog.setCreateBy(userId);
            ResultUtiles.resultNumber(iBroadcastCardSendLogService.insertBroadcastCardSendLog(broadcastCardSendLog),INSERT);
            //没有新增
            if (bgc == null) {
                broadcastGuildCard.setCreateBy(userId);
                return  ResultUtiles.resultNumber(broadcastGuildCardMapper.insert(broadcastGuildCard),INSERT);
            }

            //存在修改
            broadcastGuildCard.setUpdateBy(userId);
            bgc.setCardTotal(bgc.getCardTotal() + broadcastGuildCard.getCardTotal());
            i=ResultUtiles.resultNumber(broadcastGuildCardMapper.updateById(bgc),UPDATE);
        } catch (TransactionalExcepion transactionalExcepion) {
            transactionalExcepion.printStackTrace();
        }
        return i;
    }

    /**
     * 修改公会热门卡关联
     *
     * @param broadcastGuildCard 公会热门卡关联
     * @return 结果
     */
    @Override
    public int updateBroadcastGuildCard(BroadcastGuildCard broadcastGuildCard) {
        return broadcastGuildCardMapper.updateBroadcastGuildCard(broadcastGuildCard);
    }

    /**
     * 根据热门卡ID批量查询公会热门卡关联
     *
     * @param cardIds 需要删除的公会热门卡关联主键集合
     * @return 结果
     */
    public List<String> selectBroadcastGuildCardByGuildCardIds(Long[] cardIds) {
        return broadcastGuildCardMapper.selectBroadcastGuildCardByGuildCardIds(cardIds);
    }

    ;

    /**
     * 批量删除公会热门卡关联
     *
     * @param guildCardIds 需要删除的公会热门卡关联主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildCardByGuildCardIds(Long[] guildCardIds) {
        return broadcastGuildCardMapper.deleteBroadcastGuildCardByGuildCardIds(guildCardIds);
    }

    /**
     * 删除公会热门卡关联信息
     *
     * @param guildCardId 公会热门卡关联主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastGuildCardByGuildCardId(Long guildCardId) {
        return broadcastGuildCardMapper.deleteBroadcastGuildCardByGuildCardId(guildCardId);
    }
    /**
     * 根据公会id获取卡片列表
     */
    @Override
    public  List<BroadcastGuildCard>  getCardInfo(Long guildId){
        //判断公会是否属于当前登录用户
        BroadcastGuild one = broadcastGuildService.getOne(
                new LambdaQueryWrapper<BroadcastGuild>()
                        .eq(BroadcastGuild::getGuildId, guildId)
                        .eq(BroadcastGuild::getUserId, SecurityUtils.getUserId()));
        if (one == null) throw new BaseException(CARD_MESS_3);
        return broadcastGuildCardMapper.getCardInfo(guildId);
    }

    /**
     * 根据公会id和卡片id修改使用数
     */
    @Override
    public int usingCard(Long guildCardId){
        return broadcastGuildCardMapper.usingCard(guildCardId);
    }
    /**
     * 根据公会id和卡片id获取公会剩余可使用卡片数
     */
    public  int getResidueCard(Long guildCardId){
        return broadcastGuildCardMapper.getResidueCard(guildCardId);
    }
}
