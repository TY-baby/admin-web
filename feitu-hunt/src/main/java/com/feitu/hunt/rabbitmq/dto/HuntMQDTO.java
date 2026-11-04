package com.feitu.hunt.rabbitmq.dto;

import com.feitu.hunt.pojo.dto.LuckyHuntDTO;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
@Data
public class HuntMQDTO implements Serializable {
    private LuckyHuntDTO dto;
    private List<LuckyHuntGiftVO> vos;
    private Long orderId;
}
