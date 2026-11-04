package com.feitu.redpacket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import com.feitu.redpacket.pojo.vo.RedpacketRecordVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * 红包领取记录Service接口
 *
 * @author feitu
 * @date 2024-03-04
 */
public interface IRedpacketRecordService extends IService<RedpacketRecord> {
    /**
     * 查询红包领取记录
     *
     * @param id 红包领取记录主键
     * @return 红包领取记录
     */
    RedpacketRecord selectRedpacketRecordById(Long id);

    /**
     * 查询红包领取记录列表
     *
     * @param redpacketRecord 红包领取记录
     * @return 红包领取记录集合
     */
    List<RedpacketRecordVO> selectRedpacketRecordList(RedpacketRecord redpacketRecord);

    /**
     * 红包领取记录
     *
     * @param id     红包id
     * @param userId 用户id
     * @param money  领取金额
     * @return
     */
    boolean record(Long id, Long userId, BigDecimal money);
}
