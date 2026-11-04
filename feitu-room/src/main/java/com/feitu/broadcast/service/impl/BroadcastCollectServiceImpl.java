package com.feitu.broadcast.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.dto.BroadcastCollectDto;
import com.feitu.broadcast.domain.vo.BroadcastCollectVo;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.common.annotation.Log;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.redis.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastCollectMapper;
import com.feitu.broadcast.domain.BroadcastCollect;
import com.feitu.broadcast.service.IBroadcastCollectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.feitu.broadcast.constant.BaseConstans.COLLEC_MESS_0;
import static com.feitu.broadcast.constant.BaseConstans.COLLEC_MESS_1;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.RedisKeyConstant.GIFT_NUMBER;
import static com.feitu.common.constant.RedisKeyConstant.ROOM_COUNT;

/**
 * 收藏Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
@Slf4j
public class BroadcastCollectServiceImpl extends ServiceImpl<BroadcastCollectMapper, BroadcastCollect> implements IBroadcastCollectService {
    @Autowired
    private BroadcastCollectMapper broadcastCollectMapper;
    @Autowired
    private BroadcastMemberServiceImpl broadcastMemberService;
    @Autowired
    private BroadcastRoomServiceImpl broadcastRoomService;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private RedisUtils redisUtils;

    /**
     * 查询收藏
     *
     * @param collectId 收藏主键
     * @return 收藏
     */
    @Override
    public BroadcastCollect selectBroadcastUserIdCollectId(Long collectId, Long guildId) {
        return broadcastCollectMapper.selectBroadcastUserIdCollectId(collectId, guildId);
    }

    /**
     * 查询收藏列表
     *
     * @param broadcastCollectDto 收藏
     * @return 收藏
     */
    @Override
    public List<BroadcastCollectVo> selectBroadcastCollectList(BroadcastCollectDto broadcastCollectDto) {
        return broadcastCollectMapper.selectBroadcastCollectList(broadcastCollectDto);
    }

    /**
     * 新增收藏
     *
     * @param broadcastCollect 收藏
     * @return 结果
     */
    @Override
    public int insertBroadcastCollect(BroadcastCollectDto broadcastCollect) {
        BroadcastMember one = broadcastMemberService.getOne(new LambdaQueryWrapper<BroadcastMember>()
                .eq(BroadcastMember::getGuildId, broadcastCollect.getGuildId())
                .eq(BroadcastMember::getUserId, broadcastCollect.getUserId())
        );
        if (one == null) throw new BaseException(COLLEC_MESS_0);
        return broadcastCollectMapper.insertBroadcastCollect(broadcastCollect);
    }

    /**
     * 修改收藏
     *
     * @param broadcastCollect 收藏
     * @return 结果
     */
    @Override
    public int updateBroadcastCollect(BroadcastCollect broadcastCollect) {
        //判断是否自己收藏自己
        BroadcastRoom one = broadcastRoomService.getOne(
                new LambdaQueryWrapper<BroadcastRoom>()
                        .eq(BroadcastRoom::getOccupantId, broadcastCollect.getUserId())
                        .eq(BroadcastRoom::getRoomId, broadcastCollect.getRoomId())
        );
        if (one != null) throw new BaseException(COLLEC_MESS_1);
        broadcastCollect.setUpdateTime(null);
        LambdaQueryWrapper<BroadcastCollect> lambda = new LambdaQueryWrapper<>();
        lambda.eq(BroadcastCollect::getRoomId, broadcastCollect.getRoomId())
                .eq(BroadcastCollect::getUserId, broadcastCollect.getUserId());
        BroadcastCollect br = broadcastCollectMapper.selectOne(lambda);
        //如果首次收藏进行添加
        if (br == null) {
            broadcastCollect.setCollectType(ZERO_STRING);
            return broadcastCollectMapper.insert(broadcastCollect);
        }
        //非首次收藏进行状态修改
        broadcastCollect.setCollectType(ZERO_STRING.equals(br.getCollectType()) ? ONE_STRING : ZERO_STRING);
        if (ZERO_STRING.equals(br.getCollectType())) broadcastCollect.setCreateTime(LocalDateTime.now());
        else broadcastCollect.setUpdateTime(LocalDateTime.now());
        return broadcastCollectMapper.update(broadcastCollect, lambda);
    }

    /**
     * 查看收藏
     */
    public List<BroadcastCollect> findByCollect(BroadcastCollect broadcastCollect) {
        List<BroadcastCollect> byCollect = broadcastCollectMapper.findByCollect(broadcastCollect);
        byCollect.forEach(l -> {
            if (ZERO_STRING.equals(l.getDebutStatus())) {
                //访客累计数
                List<Integer> arr = null;
                try {
                    arr = roomRest.describeUserNum(l.getRoomId());
                } catch (Exception e) {
                    log.info("获取房间在线人数失败");
                }
                int hget = ZERO;
                if (arr != null && arr.size() != ZERO)
                    hget = arr.get(ZERO);
                //获取礼物数
                Object gift = redisUtils.hget(String.format(ROOM_COUNT,l.getDebutLogId()), GIFT_NUMBER);
                int g = gift == null ? ZERO : ConversionTypeUtiles.getBigDecimal(gift).intValue();
                int i = Math.addExact(Math.multiplyExact(hget, TWO), g);
                l.setDebutActivePop(i);
            }
        });
        return byCollect;

    }

    /**
     * 批量删除收藏
     *
     * @param collectIds 需要删除的收藏主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCollectByCollectIds(Long[] collectIds) {
        return broadcastCollectMapper.deleteBroadcastCollectByCollectIds(collectIds);
    }

    /**
     * 删除收藏信息
     *
     * @param collectId 收藏主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCollectByCollectId(Long collectId) {
        return broadcastCollectMapper.deleteBroadcastCollectByCollectId(collectId);
    }
}
