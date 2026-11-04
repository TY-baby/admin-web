package com.feitu.hunt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.hunt.pojo.entity.HuntRecord;
import com.feitu.hunt.pojo.vo.HuntMoneyRecordVO;
import com.feitu.hunt.pojo.vo.HuntRecordVO;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_hunt_record(幸运夺宝记录表 夺宝-礼物-用户关联表)】的数据库操作Service
 * @createDate 2024-02-29 10:39:31
 */
public interface IHuntRecordService extends IService<HuntRecord> {

    boolean records(Long orderId, Long id, List<LuckyHuntGiftVO> vos, Long userId, BigDecimal pay);

    List<HuntRecordVO> getVOListByUserId(Long huntId, Long userId);

    HuntMoneyRecordVO huntStatisticsHis();

    HuntMoneyRecordVO huntStatistics();

    List<HuntRecordVO> getVOList(HuntRecord huntRecord);

    List<HuntRecord> listRecord(HuntRecord dto);
}
