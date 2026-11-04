package com.feitu.redpacket.rabbitmq;


import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.rabbitmq.TitivateRoomRabbitMQConfiguration;
import com.feitu.common.utils.zego.message.MessageBody;
import com.feitu.money.service.OrderService;
import com.feitu.redpacket.pojo.entity.Redpacket;
import com.feitu.redpacket.rabbitmq.config.RedpacketMQConfiguration;
import com.feitu.redpacket.rabbitmq.dto.RedpacketMQDTO;
import com.feitu.redpacket.service.IRedpacketRecordService;
import com.feitu.redpacket.service.IRedpacketService;
import com.feitu.redpacket.service.impl.RedpacketServiceImpl;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RedpacketCustomReceiver {

    @Autowired
    private IRedpacketRecordService redpacketRecordService;

    @Autowired
    private IRedpacketService redpacketService;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private OrderService orderService;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private RoomRest roomRest;

    //红包池前缀
    private static final String RED_PACKET_POOL_PREFIX = "red_packet_pool_";
    private static final String RED_PACKET_RECEIVE_PREFIX = "red_packet_receive_";


    @RabbitListener(queues = RedpacketMQConfiguration.RED_PACKET_AFTER_QUEUE)
    @Transactional
    public void doAfterLottery(RedpacketMQDTO mqdto) {
        Long id = mqdto.getId();
        if (mqdto.getExpired() == 1){
            Redpacket redpacket = new Redpacket();
            redpacket.setId(id);
            redpacket.setExpired(1);
            redpacket.setUTime(new Date());
            redpacket.setExpireTime(new Date());
            redpacketService.updateById(redpacket);
        }
    }

    @RabbitListener(queues = RedpacketMQConfiguration.DELAY_RED_QUEUE)
    // 延迟
    @Transactional
    public void receive(Long id) {
        System.out.println("-------------------------------------过期-----------------------------------");
        RestAssert.nonNull(id, "主键不能为空!");
        Redpacket dbRecord = redpacketService.getById(id);
        RestAssert.nonNull(dbRecord, "数据不存在!");
        SysUserInformation sysUserInformation = sysUserInformationService.getById(dbRecord.getUserId());
        //红包已抢完不做处理
        if (dbRecord.getExpired() == 1){
            return;
        }
        //更新数据
        Redpacket newRecord = new Redpacket();
        newRecord.setId(id);
        newRecord.setExpired(1);
        newRecord.setUTime(new Date());
        newRecord.setExpireTime(new Date());
        //查看红包是否抢空
        List<Integer> cacheList = redisCache.getCacheList(RED_PACKET_POOL_PREFIX + id);
        redisCache.deleteObject(RED_PACKET_POOL_PREFIX + id);
        if (CollectionUtils.isEmpty(cacheList)) {
            redpacketService.updateById(newRecord);
        }else{
            int money = cacheList.stream().mapToInt(Integer::intValue).sum();
            switch (dbRecord.getPayType()) {
                //兔币
                case 0:
                    orderService.addDiamond(dbRecord.getUserId(), new BigDecimal(money), "redpacket", String.valueOf(id), "红包返还", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), 3L);
                    break;
                case 1:
                    orderService.editCoin(dbRecord.getUserId(), new BigDecimal(money), 2L, dbRecord.getId(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()), dbRecord.getRoomId());
                    break;
            }
            redpacketService.updateById(newRecord);
        }
        MessageBody messageBody = new MessageBody();
        messageBody.setMessage(sysUserInformation.getNickName() + "的红包已过期!");
        RedpacketServiceImpl.CloseRedpacket closeRedpacket = new RedpacketServiceImpl.CloseRedpacket();
        closeRedpacket.setType(101);
        closeRedpacket.setNickName(sysUserInformation.getNickName());
        closeRedpacket.setRedpacketId(id);
        messageBody.setExtendedData(closeRedpacket.toJson());
        Map<String, Object> map = new HashMap<>();
        map.put("FromUserId", dbRecord.getUserId().toString());
        map.put("RoomId", dbRecord.getRoomId().toString());
        map.put("MessageType", 1L);
        map.put("Priority", 3L);
        map.put("MessageBody", messageBody);
        roomRest.sendRoomSysMsg(dbRecord.getRoomId(), dbRecord.getUserId(), map);

    }
}
