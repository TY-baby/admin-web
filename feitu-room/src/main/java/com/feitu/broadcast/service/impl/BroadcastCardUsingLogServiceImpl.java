package com.feitu.broadcast.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.config.RoomCustomSender;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.vo.BroadcastCardVo;
import com.feitu.broadcast.service.IBroadcastCardService;
import com.feitu.broadcast.service.IBroadcastGuildCardService;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.exception.base.BaseException;
import lombok.ToString;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastCardUsingLogMapper;
import com.feitu.broadcast.domain.BroadcastCardUsingLog;
import com.feitu.broadcast.service.IBroadcastCardUsingLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.broadcast.constant.BaseConstans.*;
import static com.feitu.broadcast.constant.CURDConstant.INSERT;
import static com.feitu.broadcast.constant.CURDConstant.UPDATE;
import static com.feitu.common.constant.NumberConstant.*;

/**
 * 推热门记录（卡片使用记录）Service业务层处理
 *
 * @author LJ
 * @date 2023-11-19
 */
@ToString
@Service
public class BroadcastCardUsingLogServiceImpl extends ServiceImpl<BroadcastCardUsingLogMapper, BroadcastCardUsingLog> implements IBroadcastCardUsingLogService {
    @Autowired
    private BroadcastCardUsingLogMapper broadcastCardUsingLogMapper;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    @Autowired
    private IBroadcastCardService broadcastCardService;
    @Autowired
    private IBroadcastGuildCardService broadcastGuildCardService;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private RoomCustomSender roomCustomSender;

    /**
     * 查询推热门记录（卡片使用记录）
     *
     * @param cardUsingId 推热门记录（卡片使用记录）主键
     * @return 推热门记录（卡片使用记录）
     */
    @Override
    public BroadcastCardUsingLog selectBroadcastCardUsingLogByCardUsingId(Long cardUsingId) {
        return broadcastCardUsingLogMapper.selectBroadcastCardUsingLogByCardUsingId(cardUsingId);
    }

    /**
     * 查询推热门记录（卡片使用记录）列表
     *
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 推热门记录（卡片使用记录）
     */
    @Override
    public List<BroadcastCardUsingLog> selectBroadcastCardUsingLogList(BroadcastCardUsingLog broadcastCardUsingLog) {
        return broadcastCardUsingLogMapper.selectBroadcastCardUsingLogList(broadcastCardUsingLog);
    }

    /**
     * 新增推热门记录（卡片使用记录）
     *
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBroadcastCardUsingLog(BroadcastCardUsingLog broadcastCardUsingLog) {
        //所有房间限制使用热门卡不超过4张
        int count = broadcastRoomService.countByActive();
        if (count>FOUR) throw new BaseException(USING_MESS_2);

        Long guildCardId =broadcastCardUsingLog.getGuildCardId();
        Long roomId=broadcastCardUsingLog.getRoomId();
        // 判断是否还有卡可使用
        int residueCard = broadcastGuildCardService.getResidueCard(guildCardId);
        if (residueCard<=ZERO) throw new BaseException(USING_MESS_1);
        //判断当前卡的使用时间
        BroadcastCardVo vo = broadcastCardService.selectBroadcastCardByCardId(broadcastCardUsingLog.getCardId());
        //判断是否过期
        if (vo.getEffectiveDateEnd().isBefore(LocalDate.now()) && vo.getEffectiveDateStart().isAfter(LocalDate.now()))
            throw new BaseException(String.format(USING_MESS_0,vo.getEffectiveDateEnd(),vo.getEffectiveTimeEnd()));
        if (vo.getEffectiveTimeEnd().isBefore(LocalTime.now()) && vo.getEffectiveTimeStart().isBefore(LocalTime.now()))
            throw new BaseException(String.format(USING_MESS_0,vo.getEffectiveDateEnd(),vo.getEffectiveTimeEnd()));
        BroadcastRoom broadcastRoom = broadcastRoomService.getOne(new LambdaQueryWrapper<BroadcastRoom>()
                .eq(BroadcastRoom::getRoomId, roomId));
        //不能叠加使用热门卡
        if (ONE_STRING.equals(broadcastRoom.getRoomActive())) throw new BaseException(String.format(CARD_MESS_2,roomId));
        int i=0;
        try {
        //修改房间为热门
        ResultUtiles.resultNumber(broadcastRoomService.changeState(roomId,ONE_STRING), UPDATE);
        // 使用数加一
            broadcastGuildCardService.usingCard(guildCardId);
        //加入推送记录
            broadcastCardUsingLog.setCreateTime(LocalDateTime.now());
        i= ResultUtiles.resultNumber(broadcastCardUsingLogMapper.insertBroadcastCardUsingLog(broadcastCardUsingLog), INSERT);
            //线程池生产者发送消息
            long time = vo.getCardAgeing()*60000;
            roomCustomSender.sendMsgCard(broadcastCardUsingLog,time);
//            rabbitTemplate.convertAndSend(CARD_EXCHANGE, AGING_KEY, broadcastCardUsingLog, new MessagePostProcessor() {
//                @Override
//                public Message postProcessMessage(Message message) throws AmqpException {
////                    message.getMessageProperties().setDelay(vo.getCardAgeing()*60*1000);
//                    message.getMessageProperties().setDelay(60*1000);
//                    return message;
//                }
//            });

        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }
    /**
     * 修改推热门记录（卡片使用记录）
     *
     * @param broadcastCardUsingLog 推热门记录（卡片使用记录）
     * @return 结果
     */
    @Override
    public int updateBroadcastCardUsingLog(BroadcastCardUsingLog broadcastCardUsingLog) {
        return broadcastCardUsingLogMapper.updateBroadcastCardUsingLog(broadcastCardUsingLog);
    }

    /**
     * 批量删除推热门记录（卡片使用记录）
     *
     * @param cardUsingIds 需要删除的推热门记录（卡片使用记录）主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardUsingLogByCardUsingIds(Long[] cardUsingIds) {
        return broadcastCardUsingLogMapper.deleteBroadcastCardUsingLogByCardUsingIds(cardUsingIds);
    }

    /**
     * 删除推热门记录（卡片使用记录）信息
     *
     * @param cardUsingId 推热门记录（卡片使用记录）主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCardUsingLogByCardUsingId(Long cardUsingId) {
        return broadcastCardUsingLogMapper.deleteBroadcastCardUsingLogByCardUsingId(cardUsingId);
    }
}
