package com.feitu.redpacket.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.redpacket.pojo.entity.Redpacket;

import java.util.List;

/**
 * 发送红包Mapper接口
 *
 * @author feitu
 * @date 2024-03-04
 */
public interface RedpacketMapper extends BaseMapper<Redpacket> {
    /**
     * 查询发送红包
     *
     * @param id 发送红包主键
     * @return 发送红包
     */
    Redpacket selectRedpacketById(Long id);

    /**
     * 查询发送红包列表
     *
     * @param redpacket 发送红包
     * @return 发送红包集合
     */
    List<Redpacket> selectRedpacketList(Redpacket redpacket);

}
