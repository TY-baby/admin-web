package com.feitu.redpacket.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.redpacket.mapper.RedpacketRecordMapper;
import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import com.feitu.redpacket.pojo.vo.RedpacketRecordVO;
import com.feitu.redpacket.service.IRedpacketRecordService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 红包领取记录Service业务层处理
 *
 * @author feitu
 * @date 2024-03-04
 */
@Service
public class RedpacketRecordServiceImpl extends ServiceImpl<RedpacketRecordMapper, RedpacketRecord> implements IRedpacketRecordService {

    /**
     * 红包领取记录
     *
     * @param id     红包id
     * @param userId 用户id
     * @param money  领取金额
     * @return
     */
    @Override
    public boolean record(Long id, Long userId, BigDecimal money) {
        RedpacketRecord record = new RedpacketRecord();
        record.setRedpacketId(id);
        record.setCTime(new Date());
        record.setCollectUserId(userId);
        record.setCollectMoney(money);
        return super.save(record);
    }

    /**
     * 查询红包领取记录
     *
     * @param id 红包领取记录主键
     * @return 红包领取记录
     */
    @Override
    public RedpacketRecord selectRedpacketRecordById(Long id) {
        return baseMapper.selectRedpacketRecordById(id);
    }

    /**
     * 查询红包领取记录列表
     *
     * @param redpacketRecord 红包领取记录
     * @return 红包领取记录
     */
    @Override
    public List<RedpacketRecordVO> selectRedpacketRecordList(RedpacketRecord redpacketRecord) {
        return baseMapper.selectRedpacketRecordList(redpacketRecord);
    }

}
