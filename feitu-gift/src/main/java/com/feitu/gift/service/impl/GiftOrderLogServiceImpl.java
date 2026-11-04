package com.feitu.gift.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.common.domain.GiftDTO;
import com.feitu.gift.mapper.GiftOrderLogMapper;
import com.feitu.gift.service.IGiftOrderLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 订单日志Service业务层处理
 *
 * @author feitu
 * @date 2023-11-11
 */
@Service
public class GiftOrderLogServiceImpl extends ServiceImpl<GiftOrderLogMapper, GiftOrderLog> implements IGiftOrderLogService {
    @Autowired
    private GiftOrderLogMapper giftOrderLogMapper;

    /**
     * 查询订单日志
     *
     * @param id 订单日志主键
     * @return 订单日志
     */
    @Override
    public GiftOrderLog selectGiftOrderLogById(Long id) {
        return giftOrderLogMapper.selectGiftOrderLogById(id);
    }

    /**
     * 查询订单日志列表
     *
     * @param giftOrderLog 订单日志
     * @return 订单日志
     */
    @Override
    public List<GiftOrderLog> selectGiftOrderLogList(GiftOrderLog giftOrderLog) {
        List<GiftOrderLog> giftOrderLogs = giftOrderLogMapper.selectGiftOrderLogList(giftOrderLog);
        return giftOrderLogs;
    }

    /**
     * 新增订单日志
     *
     * @param giftOrderLog 订单日志
     * @return 结果
     */
    @Override
    public int insertGiftOrderLog(GiftOrderLog giftOrderLog) {
            return giftOrderLogMapper.insertGiftOrderLog(giftOrderLog);
    }

    /**
     * 修改订单日志
     *
     * @param giftOrderLog 订单日志
     * @return 结果
     */
    @Override
    public int updateGiftOrderLog(GiftOrderLog giftOrderLog) {
        return giftOrderLogMapper.updateGiftOrderLog(giftOrderLog);
    }

    /**
     * 批量删除订单日志
     *
     * @param ids 需要删除的订单日志主键
     * @return 结果
     */
    @Override
    public int deleteGiftOrderLogByIds(Long[] ids) {
        return giftOrderLogMapper.deleteGiftOrderLogByIds(ids);
    }

    /**
     * 删除订单日志信息
     *
     * @param id 订单日志主键
     * @return 结果
     */
    @Override
    public int deleteGiftOrderLogById(Long id) {
        return giftOrderLogMapper.deleteGiftOrderLogById(id);
    }

    @Override
    public int insertGiftUserLog(GiftDTO giftDTO, Long userId,Long anchorId, BigDecimal giftPrice,int temp,Long snowFlakeId,Long kindId) {
        return giftOrderLogMapper.insertGiftUserLog(giftDTO,userId,anchorId, giftPrice,temp,snowFlakeId,kindId);
    }

    @Override
    public int insertGiftAnchorLog(GiftDTO giftDTO,Long anchorId,Long userId, BigDecimal giftPrice,Long deButLogId,int temp,BigDecimal giftDeserved,Long state,Long snowFlakeId,Long giftKindId) {
        return giftOrderLogMapper.insertGiftAnchorLog(giftDTO,anchorId,userId,giftPrice,deButLogId,temp,giftDeserved,state,snowFlakeId,giftKindId);
    }

    @Override
    public int insertBatchGiftOrderLog(GiftOrderLog giftOrderLog) {
        return giftOrderLogMapper.insertBatchGiftOrderLog(giftOrderLog);
    }

    @Override
    public int insertBoxGiftAnchorLog(Long anchorId, Long anchorGuildId, Long roomId, Long userId, Long id, Long debutLogId, Long temp, BigDecimal anchorSubtract, int i, Long snowFlakeId, int i1,int giftNum,BigDecimal giftPrice) {
        return giftOrderLogMapper.insertBoxGiftAnchorLog(anchorId,anchorGuildId,roomId,userId,id,debutLogId,temp,anchorSubtract,i,snowFlakeId,i1,giftNum,giftPrice);
    }

    @Override
    public int insertBoxGiftUserLog(Long anchorGuildId, Long roomId, Long userId, Long anchorId, BigDecimal giftPrice, Long temp, Long snowFlakeId, long l,Long giftId,Long giftNum) {
        return giftOrderLogMapper.insertBoxGiftUserLog(anchorGuildId,roomId,userId,anchorId, giftPrice,temp,snowFlakeId,l,giftId,giftNum);
    }
}
