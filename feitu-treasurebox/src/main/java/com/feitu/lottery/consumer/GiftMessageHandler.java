package com.feitu.lottery.consumer;

import com.feitu.lottery.config.GameRabbitmqConfig;
import com.feitu.lottery.constant.GameConstant;
import com.feitu.lottery.domain.GashaponVO;
import com.feitu.lottery.domain.MagicDTO;
import com.feitu.lottery.domain.SeaPeopleDTO;
import com.feitu.money.service.OrderService;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.domain.Gashaponrecord;
import com.feitu.treasurebox.mapper.GashaponrecordMapper;
import com.feitu.treasurebox.mapper.MagicrecordMapper;
import com.feitu.treasurebox.mapper.SeapeoplerecordMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 塔罗牌和扭人鱼的消费者
 */
@Component
public class GiftMessageHandler {

    @Autowired
    private OrderService orderService;
    @Autowired
    private MagicrecordMapper magicrecordMapper;
    @Autowired
    private SeapeoplerecordMapper seapeoplerecordMapper;
    @Autowired
    private GashaponrecordMapper gashaponrecordMapper;

    /**
     * 塔罗牌
     * @param magicDTO
     */
    @RabbitListener(queues = GameRabbitmqConfig.MAGIC_GAME_QUEUE)
    public void handleMessageMagic(MagicDTO magicDTO) {
        System.out.println("我是塔罗牌消费者");
        // 根据酷币状态调用酷币相关接口
//        if (magicDTO.getType() == 2l) {
//            orderService.editCoin(magicDTO.getUserid(), magicDTO.getAmount(), magicDTO.getType(), magicDTO.getOrderId(), magicDTO.getTime());
//        } else {
            magicrecordMapper.updateMagicrecord(magicDTO.getMagicrecord());
//            orderService.editCoin(magicDTO.getUserid(), magicDTO.getAmount(), magicDTO.getType(), magicDTO.getOrderId(), magicDTO.getTime());
//        }
    }

//    /**
//     * 人鱼游戏
//     * @param seaPeopleDTO
//     */
//    @RabbitListener(queues = GameRabbitmqConfig.SEAPEOPLE_GAME_QUEUE)
//    public void handMessageSeapeople(SeaPeopleDTO seaPeopleDTO) {
//        System.out.println("我是人鱼消费者");
//        // 根据酷币状态调用酷币相关接口
//        if (seaPeopleDTO.getType() == 2l) {
//            orderService.editCoin(seaPeopleDTO.getUserid(), seaPeopleDTO.getAmount(), seaPeopleDTO.getType(), seaPeopleDTO.getOrderId(), seaPeopleDTO.getTime());
//        } else {
//            seapeoplerecordMapper.updateSeapeoplerecord(seaPeopleDTO.getSeapeoplerecord());
//            orderService.editCoin(seaPeopleDTO.getUserid(), seaPeopleDTO.getAmount(), seaPeopleDTO.getType(), seaPeopleDTO.getOrderId(), seaPeopleDTO.getTime());
//        }
//    }

    /**
     * 扭蛋机
     * @param registrar
     */
    @RabbitListener(queues = GameRabbitmqConfig.GASHAPON_MACHINE_QUEUE)
    public void handMessageGashapon(List<GashaponVO> registrar){
        System.out.println("我是扭蛋机消费者");
        List<Gashaponrecord> recordsToUpdate = new ArrayList<>();
        for (GashaponVO gashaponVO : registrar) {
            Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(gashaponVO.getUserId(), gashaponVO.getBatchNum());
            int winnerValue = (gashaponVO.getCode() == GameConstant.SUCCESS_CODE) ? 1 : 0;
            gashaponrecord.setWinner(winnerValue);
            gashaponrecord.setPayMoney(gashaponVO.getPayment());
            gashaponrecord.setRoomId(gashaponVO.getRoomId());
            gashaponrecord.setPrizeCurrency(gashaponVO.getBonus());
            gashaponrecord.setWriteMoment(new Date());
            gashaponrecord.setLuckGashapon(gashaponVO.getLuckGashapon());
            BigDecimal bigDecimal = gashaponVO.getGashapons().stream()
                    .map(Gashapon::getUserDefined)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            gashaponrecord.setUserDefined(bigDecimal);
            gashaponrecordMapper.updateGashaponrecord(gashaponrecord);
//            recordsToUpdate.add(gashaponrecord);
        }
//        gashaponrecordMapper.batchUpdateGashapo nrecords(recordsToUpdate);
    }

}
