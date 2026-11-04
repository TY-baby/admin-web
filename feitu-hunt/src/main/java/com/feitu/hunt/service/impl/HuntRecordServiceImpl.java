package com.feitu.hunt.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.hunt.mapper.HuntRecordMapper;
import com.feitu.hunt.pojo.entity.HuntRecord;
import com.feitu.hunt.pojo.vo.HuntMoneyRecordVO;
import com.feitu.hunt.pojo.vo.HuntRecordVO;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.service.IHuntRecordService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author 达旭东
 * @description 针对表【feitu_hunt_record(幸运夺宝记录表 夺宝-礼物-用户关联表)】的数据库操作Service实现
 * @createDate 2024-02-29 10:39:31
 */
@Service
public class HuntRecordServiceImpl extends ServiceImpl<HuntRecordMapper, HuntRecord>
        implements IHuntRecordService {

    @Override
    public boolean records(Long orderId, Long huntId, List<LuckyHuntGiftVO> vos, Long userId, BigDecimal pay) {
        List<HuntRecord> records = new ArrayList<>();
        for (LuckyHuntGiftVO vo : vos) {
            for (int integer = 0; integer < vo.getCount(); integer++) {
                HuntRecord record = new HuntRecord();
                record.setOrderId(orderId);
                record.setHuntId(huntId);
                record.setHuntGiftId(vo.getId());
                record.setUserId(userId);
                record.setCTime(new Date());
                record.setPay(pay);
                record.setPrice(vo.getPrice());
                records.add(record);
            }
        }
        return super.saveBatch(records);
    }

    @Override
    public List<HuntRecordVO> getVOListByUserId(Long huntId, Long userId) {
        return baseMapper.getVOListByUserId(huntId, userId);
    }

    @Override
    public List<HuntRecordVO> getVOList(HuntRecord huntRecord) {
        return baseMapper.getVOList(huntRecord);
    }

    @Override
    public List<HuntRecord> listRecord(HuntRecord dto) {
        return baseMapper.listRecord(dto);
    }


    @Override
    public HuntMoneyRecordVO huntStatistics() {
        HuntMoneyRecordVO huntMoneyRecordVO = baseMapper.huntStatistics();
        if (null == huntMoneyRecordVO) {
            return HuntMoneyRecordVO.nullGenerate();
        }
        return huntMoneyRecordVO;
    }

    @Override
    public HuntMoneyRecordVO huntStatisticsHis() {
        HuntMoneyRecordVO huntMoneyRecordVO = baseMapper.huntStatisticsHis();
        if (null == huntMoneyRecordVO) {
            return HuntMoneyRecordVO.nullGenerate();
        }
        return huntMoneyRecordVO;
    }
}




