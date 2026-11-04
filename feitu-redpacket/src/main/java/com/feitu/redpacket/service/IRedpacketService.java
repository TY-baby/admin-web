package com.feitu.redpacket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.redpacket.pojo.entity.Redpacket;
import com.feitu.redpacket.pojo.vo.RedpacketVO;

import java.util.List;

/**
 * 发送红包Service接口
 *
 * @author feitu
 * @date 2024-03-04
 */
public interface IRedpacketService extends IService<Redpacket> {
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

    /**
     * 新增发送红包
     *
     * @param redpacket 发送红包
     * @return 结果
     */
    Long insertRedpacket(Redpacket redpacket);

    /**
     * 红包过期
     *
     * @param id 红包id
     * @return
     */
    boolean expired(Long id);

    RedpacketVO receive(Long id);
}
