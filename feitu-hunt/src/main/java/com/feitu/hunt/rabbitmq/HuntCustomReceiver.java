package com.feitu.hunt.rabbitmq;

import com.feitu.gift.domain.GiftBackpack;
import com.feitu.gift.service.IGiftBackpackService;
import com.feitu.hunt.pojo.dto.LuckyHuntDTO;
import com.feitu.hunt.pojo.vo.LuckyHuntGiftVO;
import com.feitu.hunt.rabbitmq.config.HuntMQConfiguration;
import com.feitu.hunt.rabbitmq.dto.HuntMQDTO;
import com.feitu.hunt.service.IHuntRecordService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Component
public class HuntCustomReceiver {
    @Autowired
    private IHuntRecordService huntRecordService;
    @Autowired
    private IGiftBackpackService giftBackpackService;

    @RabbitListener(queues = HuntMQConfiguration.HUNT_AFTER_QUEUE)
    @Transactional
    public void doAfterLottery(HuntMQDTO mqdto) {
        LuckyHuntDTO dto = mqdto.getDto();
        Long orderId = mqdto.getOrderId();
        List<LuckyHuntGiftVO> vos = mqdto.getVos();
        //生成幸运夺宝记录
        huntRecordService.records(orderId, dto.getId(), vos, dto.getUserId(), dto.getPrice());
        //礼物入背包,兔币入钱包
        //礼物
//        List<LuckyHuntGiftVO> giftVOList = vos.stream().filter(f -> f.getType() == 0).collect(toList());
//        List<GiftBackpack> giftBackpackList = giftVOList.stream().map(f -> {
//            GiftBackpack giftBackpack = new GiftBackpack();
//            giftBackpack.setGiftId(f.getGiftId());
//            giftBackpack.setUserId(dto.getUserId());
//            return giftBackpack;
//        }).collect(toList());
        List<GiftBackpack> giftBackpackList = new ArrayList<>();
        for (LuckyHuntGiftVO vo : vos) {
            for (int integer = 0; integer < vo.getCount(); integer++) {
                GiftBackpack giftBackpack = new GiftBackpack();
                giftBackpack.setGiftId(vo.getGiftId());
                giftBackpack.setUserId(dto.getUserId());
                giftBackpackList.add(giftBackpack);
            }
        }
        giftBackpackService.giftToBackpackBatch(giftBackpackList);
        //兔币 v2版本删除
//        BigDecimal allDiamond = vos.stream().filter(f -> f.getType() == 1).map(LuckyHuntGiftVO::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
//        if (!new BigDecimal("0").equals(allDiamond)) {
//            orderService.addDiamond(dto.getUserId(), allDiamond, "hunt", String.valueOf(orderId), "幸运夺宝获得的兔币", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 3L);
//        }
    }

}
