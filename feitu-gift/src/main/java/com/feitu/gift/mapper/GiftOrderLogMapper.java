package com.feitu.gift.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.gift.domain.GiftOrderLog;
import com.feitu.common.domain.GiftDTO;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 订单日志Mapper接口
 *
 * @author feitu
 * @date 2023-11-11
 */
public interface GiftOrderLogMapper extends BaseMapper<GiftOrderLog>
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
     * 删除订单日志
     *
     * @param id 订单日志主键
     * @return 结果
     */
    public int deleteGiftOrderLogById(Long id);

    /**
     * 批量删除订单日志
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGiftOrderLogByIds(Long[] ids);

    int insertGiftUserLog(@Param("giftDTO") GiftDTO giftDTO, @Param("userId") Long userId, @Param("anchorId") Long anchorId, @Param("giftPrice") BigDecimal giftPrice, @Param("temp") int temp, @Param("snowFlakeId") Long snowFlakeId,@Param("kindId") Long kindId);

    int insertGiftAnchorLog(@Param("giftDTO") GiftDTO giftDTO,@Param("anchorId") Long anchorId, @Param("userId") Long userId, @Param("giftPrice") BigDecimal giftPrice, @Param("deButLogId") Long deButLogId, @Param("temp") int temp, @Param("giftDeserved") BigDecimal giftDeserved, @Param("state") Long state, @Param("snowFlakeId") Long snowFlakeId,@Param("giftKindId") Long giftKindId);

    int insertBatchGiftOrderLog(GiftOrderLog giftOrderLog);

    int insertBoxGiftAnchorLog(@Param("anchorId") Long anchorId,@Param("anchorGuildId") Long anchorGuildId,@Param("roomId") Long roomId,@Param("userId") Long userId,@Param("id") Long id,@Param("debutLogId") Long debutLogId,@Param("temp") Long temp,@Param("anchorSubtract") BigDecimal anchorSubtract,@Param("i") int i,@Param("snowFlakeId") Long snowFlakeId,@Param("i1") int i1,@Param("giftNum") int giftNum,@Param("giftPrice") BigDecimal giftPrice);

    int insertBoxGiftUserLog(@Param("anchorGuildId")Long anchorGuildId,@Param("roomId") Long roomId,@Param("userId") Long userId,@Param("anchorId") Long anchorId,@Param("giftPrice") BigDecimal giftPrice,@Param("temp") Long temp,@Param("snowFlakeId") Long snowFlakeId,@Param("l") long l,@Param("giftId") Long giftId,@Param("giftNum") Long giftNum);
}
