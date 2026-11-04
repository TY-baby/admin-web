package com.feitu.gift.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.common.domain.GiftDTO;

import java.math.BigDecimal;
import java.util.List;

/**
 * 订单日志Service接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface IGiftOrderLogService extends IService<GiftOrderLog>
{
    /**
     * 查询订单日志
     *
     * @param id 订单日志主键
     * @return 订单日志
     */
    public GiftOrderLog selectGiftOrderLogById(Long id);

    /**
     * 查询订单日志列表
     *
     * @param giftOrderLog 订单日志
     * @return 订单日志集合
     */
    public List<GiftOrderLog> selectGiftOrderLogList(GiftOrderLog giftOrderLog);

    /**
     * 新增订单日志
     *
     * @param giftOrderLog 订单日志
     * @return 结果
     */
    public int insertGiftOrderLog(GiftOrderLog giftOrderLog);

    /**
     * 修改订单日志
     *
     * @param giftOrderLog 订单日志
     * @return 结果
     */
    public int updateGiftOrderLog(GiftOrderLog giftOrderLog);

    /**
     * 批量删除订单日志
     *
     * @param ids 需要删除的订单日志主键集合
     * @return 结果
     */
    public int deleteGiftOrderLogByIds(Long[] ids);

    /**
     * 删除订单日志信息
     *
     * @param id 订单日志主键
     * @return 结果
     */
    public int deleteGiftOrderLogById(Long id);

    int insertGiftUserLog(GiftDTO giftDTO, Long userId,Long anchorId, BigDecimal giftPrice,int temp,Long snowFlakeId,Long kindId);

    int insertGiftAnchorLog(GiftDTO giftDTO,Long anchorId,Long userId, BigDecimal giftPrice,Long deButLogId,int temp,BigDecimal giftDeserved,Long state,Long snowFlakeId,Long giftKindId);

    int insertBatchGiftOrderLog(GiftOrderLog giftOrderLog);

    int insertBoxGiftAnchorLog(Long anchorId, Long anchorGuildId, Long roomId, Long userId, Long id, Long debutLogId, Long temp, BigDecimal anchorSubtract, int i, Long snowFlakeId, int i1,int giftNum,BigDecimal giftPrice);

    int insertBoxGiftUserLog(Long anchorGuildId, Long roomId, Long userId, Long anchorId, BigDecimal giftPrice, Long temp, Long snowFlakeId, long l,Long giftId,Long giftNum);
}
