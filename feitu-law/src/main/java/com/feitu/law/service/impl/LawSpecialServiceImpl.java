package com.feitu.law.service.impl;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.uuid.UUID;
import com.feitu.law.config.LawCustomSender;
import com.feitu.law.constant.NumberConstant;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.enums.OrderNameEnum;
import com.feitu.law.enums.SpecialEnum;
import com.feitu.law.service.ILawRoomSpecialService;
import com.feitu.money.service.OrderService;
import net.sf.jsqlparser.expression.LongValue;
import org.elasticsearch.common.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.law.mapper.LawSpecialMapper;
import com.feitu.law.domain.LawSpecial;
import com.feitu.law.service.ILawSpecialService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.common.constant.NumberConstant.THIRTY;
import static com.feitu.law.constant.BaseConstans.*;
import static com.feitu.law.constant.BaseConstans.SPECIAL_MESS_2;
import static com.feitu.law.constant.NumberConstant.*;

/**
 * 靓号管理Service业务层处理
 *
 * @author LJ
 * @date 2023-12-04
 */
@Service
public class LawSpecialServiceImpl extends ServiceImpl<LawSpecialMapper, LawSpecial> implements ILawSpecialService {
    @Autowired
    private LawSpecialMapper lawSpecialMapper;
    @Autowired
    private LawCustomSender roomCustomSender;
    @Autowired
    private ILawRoomSpecialService lawRoomSpecialService;
    @Autowired
    private OrderService orderService;

    /**
     * 查询靓号管理
     *
     * @param specialId 靓号管理主键
     * @return 靓号管理
     */
    @Override
    public LawSpecial selectBroadcastSpecialBySpecialId(Long specialId) {
        return lawSpecialMapper.selectById(specialId);
    }

    /**
     * 查询靓号管理列表
     *
     * @param lawSpecial 靓号管理
     * @return 靓号管理
     */
    @Override
    public List<LawSpecial> selectBroadcastSpecialList(LawSpecial lawSpecial) {

        return lawSpecialMapper.selectBroadcastSpecialList(lawSpecial);
    }

    /**
     * 新增靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    @Override
    public int insertBroadcastSpecial(LawSpecial lawSpecial) {
        //判断靓号是否瞒满足规则
//        String rule = UUID.rule(lawSpecial.getSpecialValue().toString(), Boolean.TRUE);
//        if (Strings.isEmpty(rule))throw new BaseException(String.format(SPECIAL_MESS_8, lawSpecial.getSpecialValue()));
        LambdaQueryWrapper<LawSpecial> lam = new LambdaQueryWrapper<>();
        lam.eq(LawSpecial::getSpecialValue, lawSpecial.getSpecialValue());
        lam.eq(LawSpecial::getSpecialType, lawSpecial.getSpecialType());
        LawSpecial one = lawSpecialMapper.selectOne(lam);
        if (one != null) throw new BaseException(String.format(SPECIAL_MESS_3, lawSpecial.getSpecialValue()));
        lawSpecial.setCreateBy(SecurityUtils.getUserId());

        return lawSpecialMapper.insert(lawSpecial);
    }

    /**
     * 修改靓号管理
     *
     * @param lawSpecial 靓号管理
     * @return 结果
     */
    @Override
    public int updateBroadcastSpecial(LawSpecial lawSpecial) {
        lawSpecial.setSpecialValue(null);
        lawSpecial.setUpdateBy(SecurityUtils.getUserId());
        int i = lawSpecialMapper.updateById(lawSpecial);
        return i;
    }

    /**
     * 靓号绑定
     *
     * @param lrs 靓号管理
     * @return 结果
     */
    @Override
    @Transactional
    public int giveSpecial(LawRoomSpecial lrs) {
        Long userId = SecurityUtils.getUserId();
        lrs.setUserId(userId);
        //查看靓号
        LawSpecial bs = lawSpecialMapper.selectById(lrs.getSpecialId());
        if (bs == null) throw new BaseException(SPECIAL_MESS_6);
        //房间号
        Long roomId = null;
        if (lrs.getRoomId() != null) roomId = lrs.getRoomId();
        else {
            roomId = lawRoomSpecialService.getRoomIdByuserId(lrs);
            lrs.setRoomId(roomId);
            if (roomId == null)
                throw new BaseException(String.format(SPECIAL_MESS_7, ONE_STRING.equals(lrs.getSpecialType()) ? "厅播" : "个播"));
        }
        //判断是否被使用
        LawRoomSpecial one = lawRoomSpecialService.getOne(
                new LambdaQueryWrapper<LawRoomSpecial>()
                        .eq(LawRoomSpecial::getSpecialId, bs.getSpecialId())
        );
        if (one != null) throw new BaseException(String.format(SPECIAL_MESS_4, bs.getSpecialValue()));
        //查看靓号有效期
        if (lrs.getSpecialSustain() == 0)
            lrs.setSpecialSustain(bs.getSpecialSustain());
        //查看当前房间类型
        String roomType = lawRoomSpecialService.getOneByRoomId(roomId);
        //订单id
        String orderName = OrderNameEnum.getName(roomType);
        String orderId = orderName + UUID.NormalOrderID();
//        String orderId = orderName + UUI
        lrs.setOrderId(orderId);
        if (roomType.isEmpty()) throw new BaseException(String.format(SPECIAL_MESS_1, roomId));
        //查看靓号类型是否与房间类型一致
        if (!bs.getSpecialType().equals(roomType))
            throw new BaseException(String.format(SPECIAL_MESS_0, roomId, SpecialEnum.getName(roomType), bs.getSpecialValue(), SpecialEnum.getName(bs.getSpecialType())));
        //验证房间是否已绑定靓号
//        LawRoomSpecial lawRoomSpecial = lawRoomSpecialService.checkBind(roomId);
//        if (lawRoomSpecial != null)
//            throw new BaseException(String.format(SPECIAL_MESS_2, roomId, bs.getSpecialValue()));


        //购买
        if (ONE_STRING.equals(lrs.getObtainType()))
            lrs.setObtainType(NumberConstant.ONE_STRING);
            //赠送
        else
            lrs.setObtainType(NumberConstant.ZERO_STRING);
        lrs.setGiveBy(userId);
        //处理过期时间
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime localDateTime = LocalDateTime.now().plusDays(lrs.getSpecialSustain());
        lrs.setBuyTime(now);
        lrs.setExpireTime(localDateTime);
//        lrs.setExpireTime(LocalDateTime.now().plusMinutes(1));
        //扣除购买砖石
        if (ONE_STRING.equals(lrs.getObtainType())) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            int i = orderService.minusDiamond(userId, bs.getSpecialPrice().multiply(new BigDecimal("10")), orderName, orderId, "", lrs.getBuyTime().format(formatter), ZERO_LONG);
            if (i == -1) throw new BaseException(SPECIAL_MESS_5);
        }
        //绑定用户
        int i = lawRoomSpecialService.giveRoomSpecial(lrs);
        LocalDateTime state;
        //判断有效期是否大于30天
        if (lrs.getSpecialSustain()>THIRTY)
            state= LocalDateTime.now().plusDays(THIRTY);
        else
            state=localDateTime;
        //异步处理过期
//        Date date1 = Date.from(state.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
//        Date date2 = Date.from(now.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
        Duration duration = Duration.between(state, now );
        long time = duration.getSeconds();
//        roomCustomSender.sendMsg(lrs, 1l);
        roomCustomSender.sendMsg(lrs, time);
        return i;
    }


    /**
     * 批量删除靓号管理
     *
     * @param specialIds 需要删除的靓号管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSpecialBySpecialIds(List<Long> specialIds) {
        if (specialIds==null || specialIds.size()==0) throw new BaseException(SPECIAL_MESS_9);
        //判断靓号是否被使用
        List<Long> bySpecialIds = lawRoomSpecialService.getBySpecialIds(specialIds);
        List<Long> result =null;
        if (bySpecialIds!=null || bySpecialIds.size()!=0)
             result = specialIds.stream()
                    .filter(a -> !bySpecialIds.contains(a)) // 过滤掉在listB中的元素
                    .collect(Collectors.toList());
        else result=specialIds;
        return lawSpecialMapper.deleteBatchIds(result);
    }


    /**
     * 删除靓号管理信息
     *
     * @param specialId 靓号管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastSpecialBySpecialId(Long specialId) {
        return lawSpecialMapper.deleteById(specialId);
    }

    /**
     * 我的靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public List<LawSpecial> mySpecial(LawSpecial lawSpecial) {
        Long userId = SecurityUtils.getUserId();
        lawSpecial.setUserId(userId);
        return lawSpecialMapper.mySpecial(lawSpecial);
    }

    /**
     * 使用靓号
     *
     * @param lawSpecial
     * @return 结果
     */
    public int useSpecial(LawSpecial lawSpecial) {
        return lawSpecialMapper.useSpecial(lawSpecial);
    }

    /**
     * 查询靓号管理列表
     */

    public List<LawSpecial> findList(LawSpecial lawSpecial){
        return lawSpecialMapper.findList(lawSpecial);
    }
    /**
     * 定时清理过期靓号
     */
    public int jobSpecial(){
        return lawSpecialMapper.jobSpecial();
    }
    /**
     * 随机生成靓号
     */
    public List<Long> randomSpecial(String specialType, Integer value){
        List<Long> result = new ArrayList<>();
        List<Long> collect = lawSpecialMapper.selectList(
                new LambdaQueryWrapper<LawSpecial>()
                        .eq(LawSpecial::getSpecialType, specialType)
        ).stream().map(l -> l.getSpecialValue()).collect(Collectors.toList());
        for (Integer i = 0; i < value; i++) {
            int a=i;
            Long l = Long.valueOf(UUID.ruleID());
            if (collect.contains(l)) i=a;
            else result.add(l);
        }

        return result;
    }
    /**
     * 获取购买历史记录
     * @param lawSpecial
     * @return
     */
    public  List<LawSpecial> purchaseRecord(LawSpecial lawSpecial){
       return lawSpecialMapper.purchaseRecord(lawSpecial);
    }
}
