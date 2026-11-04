package com.feitu.redpacket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import com.feitu.redpacket.pojo.vo.RedpacketRecordVO;

import java.util.List;

/**
 * 红包领取记录Mapper接口
 *
 * @author feitu
 * @date 2024-03-04
 */
public interface RedpacketRecordMapper extends BaseMapper<RedpacketRecord> {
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

}
