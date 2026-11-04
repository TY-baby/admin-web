package com.feitu.money.service.impl;


import com.feitu.board.utils.RankingUtil;
import com.feitu.board.utils.RoomRankingUtil;
import com.feitu.common.exception.RestAssert;
import com.feitu.money.mapper.OrderMapper;
import com.feitu.money.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private RankingUtil rankingUtil;
    @Autowired
    private RoomRankingUtil roomRankingUtil;

    /**
     * 加钻
     *
     * @param userid
     * @param amount      获得的钻石数
     * @param type        获得类型，如送礼是gift
     * @param orderId     外部业务订单id
     * @param description 描述（选填）
     * @param time        时间yyyy-MM-dd HH:mm:ss DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now())
     * @param status      状态0正常1删除
     * @return
     */
    @Override
    public int addDiamond(Long userid, BigDecimal amount, String type, String orderId, String description, String time, Long status) {
        log.info("minusDiamond" + " " + userid + " " + amount.toString() + " " + type + orderId + " " + description + " " + type + " " + status);
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        BigDecimal afterBalance = beforeBalance.add(amount);
        //加钻
        int i = orderMapper.addDiamond(userid, amount);
        //加钻记录
        //int m = orderMapper.addOrder(userid, amount, type, orderId, description, time, status, beforeBalance, afterBalance);
        RestAssert.fail(i == 0, "获得钻石异常");
        return 1;
    }

    /**
     * 扣钻
     *
     * @param userid
     * @param consumeDiamond 消费的钻石数
     * @param type           消费类型，如送礼是gift
     * @param orderId        外部业务订单id
     * @param description    描述（选填）
     * @param time           时间yyyy-MM-dd HH:mm:ss DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now())
     * @param status         状态0正常1删除
     * @return
     */
    @Override
    @Transactional
    public int minusDiamond(Long userid, BigDecimal consumeDiamond, String type, String orderId, String description, String time, Long status) {
        log.info("minusDiamond" + " " + userid + " " + consumeDiamond.toString() + " " + type + orderId + " " + description + " " + type + " " + status);
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(consumeDiamond) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(consumeDiamond);
        //扣钻
        int i = orderMapper.decreaseDiamond(userid, consumeDiamond);
        //扣钻记录
        int m = orderMapper.addOrder(userid, consumeDiamond, type, orderId, description, time, status, beforeBalance, afterBalance);
        if (i == 0 || m == 0) {
            throw new RuntimeException("更新异常");
        }
        try {
            //添加一个退出工会惩罚扣款
            if (type.equals("exchange")
                    || type.equals("punish")
                    || "hunt".equals(type)
                    || type.equals("box")
                    || "redpacket".equals(type)) {

            } else {
                rankingUtil.addOrUpdateUserWealth(userid, consumeDiamond);
            }
        } catch (Exception e) {
            System.out.println("排行榜数据插入失败");
        }
        return 1;

    }


    @Override
    @Transactional
    public int minusDiamond(Long userid, BigDecimal amount, String type, String orderId, String description, String time, Long status, Long roomId) {
        log.info("minusDiamond" + " " + userid + " " + amount.toString() + " " + type + orderId + " " + description + " " + type + " " + status);
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(amount) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(amount);
        //扣钻
        int i = orderMapper.decreaseDiamond(userid, amount);
        //扣钻记录
        int m = orderMapper.addOrder(userid, amount, type, orderId, description, time, status, beforeBalance, afterBalance);
        if (i == 0 || m == 0) {
            throw new RuntimeException("更新异常");
        }
        try {
            if (type.equals("exchange") || "hunt".equals(type)) {

            } else {
                rankingUtil.addOrUpdateUserWealth(userid, amount);
                roomRankingUtil.addOrUpdateUserWealth(userid, roomId, amount);
            }
        } catch (Exception e) {
            System.out.println("排行榜数据插入失败");
        }
        return 1;
    }

    /**
     * 星币操作
     *
     * @param userid
     * @param amount  数额
     * @param type    类型 0转入1使用2获得
     * @param orderId 外部业务订单id
     * @param time    时间 yyyy-MM-dd HH:mm:ss DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now())
     * @return
     */
    @Override
    @Transactional
    public int editCoin(Long userid, BigDecimal amount, Long type, Long orderId, String time) {
        log.info("editCoin" + " " + userid + " " + amount.toString() + " " + type + " " + orderId + " " + time);
        if (type == 1) {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(amount) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(amount);
            //扣币
            int i = orderMapper.decreaseCoin(userid, amount);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, amount, type, orderId, time, beforeBalance, afterBalance);
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }

//            rankingUtil.addOrUpdateUserWealth(userid, amount);

            return 1;
        } else if (type == 0 || type == 2) {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            BigDecimal afterBalance = beforeBalance.add(amount);
            //加币
            int i = orderMapper.coinPlus(amount, userid);
            //加币记录
            int m = orderMapper.addCoinOrder(userid, amount, type, orderId, time, beforeBalance, afterBalance);
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            return 1;
        }
        throw new RuntimeException("参数type错误");
    }

    @Override
    public int editCoin(Long userid, BigDecimal amount, Long type, Long orderId, String time, Long roomId) {
        log.info("editCoin" + " " + userid + " " + amount.toString() + " " + type + " " + orderId + " " + time);
        if (type == 1) {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(amount) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(amount);
            //扣币
            int i = orderMapper.decreaseCoin(userid, amount);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, amount, type, orderId, time, beforeBalance, afterBalance);
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            if (!(null == roomId)) {
                try {
                    rankingUtil.addOrUpdateUserWealth(userid, amount);
                    roomRankingUtil.addOrUpdateUserWealth(userid, roomId, amount);
                } catch (Exception e) {
                    System.out.println("排行榜数据插入失败");
                }
            }
            return 1;
        } else if (type == 0 || type == 2) {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            BigDecimal afterBalance = beforeBalance.add(amount);
            //加币
            int i = orderMapper.coinPlus(amount, userid);
            //加币记录
            int m = orderMapper.addCoinOrder(userid, amount, type, orderId, time, beforeBalance, afterBalance);
            if (i == 0 || m == 0) {
                throw new RuntimeException("更新异常");
            }
            return 1;
        }
        throw new RuntimeException("参数type错误");
    }

    /**
     * 送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    @Override
    @Transactional
    public int userToAnchor(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid, Long type) {
        log.info("userToAnchor" + " " + userid + " " + consume.toString() + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive.toString() + " " + time + " " + orderid + " " + type);
        int z = 0;
        if (consume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }
            try {
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(consume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(consume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, consume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, consume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }
            try {

                if (liveRoomId != null) {
                    roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                    roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
                }
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);

            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    @Override
    @Transactional
    public int userCoinToAnchor(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid) {
        log.info("userCoinToAnchor" + " " + userid + " " + consume + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive + " " + time + " " + orderid);
        int z = 0;
        if (consume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(consume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(consume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, consume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, consume, 3L, orderid, time, beforeBalance, afterBalance);
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    public BigDecimal findCoin(Long userid) {
        return orderMapper.findCoin(userid);
    }

    @Override
    public BigDecimal userDiamondQuery(Long userid) {
        return orderMapper.userDiamondQuery(userid);
    }

    @Override
    @Transactional
    public int userToMany(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid) throws RuntimeException {
        log.info("userToMany" + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, userConsume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, userConsume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    /**
     * 酷币一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     * @throws RuntimeException
     */
    @Override
    @Transactional
    public int userCoinToMany(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid) throws RuntimeException {
        log.info("userCoinToMany" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, userConsume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    @Transactional
    public int userToTwo(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid) {
        log.info("userToTwo" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, userConsume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, userConsume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }

            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    @Transactional
    public int userCoinToTwo(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid) {
        log.info("userCoinToTwo" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid);

        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }

            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, userConsume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }
            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    private String getTime() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }


//------------------------------------------------------------


    /**
     * 送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    @Override
    @Transactional
    public int userToAnchor(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid, Long type, BigDecimal value) {
        log.info("userToAnchor" + " " + userid + " " + consume.toString() + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive.toString() + " " + time + " " + orderid + " " + type);
        int z = 0;
        if (consume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }
            try {
                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }

            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(consume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(consume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, consume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, consume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }
            try {
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    @Override
    @Transactional
    public int userCoinToAnchor(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid, BigDecimal value) {
        log.info("userCoinToAnchor" + " " + userid + " " + consume + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive + " " + time + " " + orderid);
        int z = 0;
        if (consume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(consume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(consume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, consume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, consume, 3L, orderid, time, beforeBalance, afterBalance);
            if (null != familyid) {
                String mode = orderMapper.findGuildMode(familyid);
                int n = 0;
                //主播加收益
                if (mode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(receive, anchorid);
                } else {
                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
                }
                //收益记录
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            } else {
                String mode = "0";
                int n = 0;
                //主播加收益
                n = orderMapper.anchorBeanPlus(receive, anchorid);
                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
                z = orderMapper.companyAccept(consume.subtract(receive));
                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                    throw new RuntimeException("更新异常");
                }
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, consume);
                rankingUtil.addOrUpdateAnchorCharm(anchorid, consume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, consume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, consume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }


    @Override
    @Transactional
    public int userToMany(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid, BigDecimal value) throws RuntimeException {
        log.info("userToMany" + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, userConsume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, userConsume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    /**
     * 酷币一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     * @throws RuntimeException
     */
    @Override
    @Transactional
    public int userCoinToMany(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid, BigDecimal value) throws RuntimeException {
        log.info("userCoinToMany" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, userConsume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            int r = 0;
            int s = 0;
            if (null != leaderGuildId) {
                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
                //公会长加收益
                if (leaderMode.equals("0")) {
                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                } else {
                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
                }
                //公会长收益记录
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

            } else {
                String leaderMode = "0";
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
            }

            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    @Transactional
    public int userToTwo(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid, BigDecimal value) {
        log.info("userToTwo" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid);
        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }


            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
//                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣钻
            int i = orderMapper.decreaseDiamond(userid, userConsume);
            //扣钻记录
            int m = orderMapper.addOrder(userid, userConsume, "gift", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }

            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    @Transactional
    public int userCoinToTwo(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid, BigDecimal value) {
        log.info("userCoinToTwo" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid);

        String time = getTime();
        int z = 0;
        if (userConsume.equals(BigDecimal.valueOf(0))) {
            int i = 1;
            int m = 1;
            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }

            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
//                rankingUtil.addOrUpdateUserWealth(userid, value);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        } else {
            BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
            if (beforeBalance.compareTo(userConsume) < 0) {
                return -1;
            }
            BigDecimal afterBalance = beforeBalance.subtract(userConsume);
            //扣币
            int i = orderMapper.decreaseCoin(userid, userConsume);
            //扣币记录
            int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

            int n = 0;
            int o = 0;
            if (null != anchorGuildId) {
                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
                //主播加收益
                if (anchorMode.equals("0")) {
                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                } else {
                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
                }
                //主播收益记录
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

            } else {
                String anchorMode = "0";
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
            }


            int p = 0;
            int q = 0;
            if (null != masterGuildId) {
                String masterMode = orderMapper.findGuildMode(masterGuildId);
                //厅主加收益
                if (masterMode.equals("0")) {
                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                } else {
                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
                }
                //厅主收益记录
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

            } else {
                String masterMode = "0";
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
            }
            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }

            try {
                rankingUtil.addOrUpdateUserWealth(userid, userConsume);
                rankingUtil.addOrUpdateAnchorCharm(anchorId, userConsume);
                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, userConsume);
            } catch (Exception e) {
                log.error("排行榜数据插入失败" + e.getMessage());
            }
            return 1;
        }
    }

    @Override
    public int addCompanyCoin(BigDecimal amount) {
        return orderMapper.addCompanyCoin(amount);
    }
    /**
     * ##########################################################################################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     * #############################################仅适用于直播间内开宝箱立刻送#######################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     */
    /**
     * 送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    @Override
    @Transactional
    public int userToAnchorBoxInRoom(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid, Long type, BigDecimal value) {
        log.info("userToAnchorBoxInRoom" + " " + userid + " " + consume.toString() + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive.toString() + " " + time + " " + orderid + " " + type + " " + value);
        int z = 0;
//        if (consume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            if (null != familyid) {
//                String mode = orderMapper.findGuildMode(familyid);
//                int n = 0;
//                //主播加收益
//                if (mode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(receive, anchorid);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
//                }
//                //收益记录
//                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
//                z = orderMapper.companyAccept(consume.subtract(receive));
//                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
//                    throw new RuntimeException("更新异常");
//                }
//            } else {
//                String mode = "0";
//                int n = 0;
//                //主播加收益
//                n = orderMapper.anchorBeanPlus(receive, anchorid);
//                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
//                z = orderMapper.companyAccept(consume.subtract(receive));
//                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
//                    throw new RuntimeException("更新异常");
//                }
//            }
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(consume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(consume);
        //扣钻
        int i = orderMapper.decreaseDiamond(userid, consume);
        //扣钻记录
        int m = orderMapper.addOrder(userid, consume, "box", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);
        if (null != familyid) {
            String mode = orderMapper.findGuildMode(familyid);
            int n = 0;
            //主播加收益
            if (mode.equals("0")) {
                n = orderMapper.anchorBeanPlus(receive, anchorid);
            } else {
                n = orderMapper.anchorBeanLockPlus(receive, anchorid);
            }
            //收益记录
            int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
            z = orderMapper.companyAccept(consume.subtract(receive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }
        } else {
            String mode = "0";
            int n = 0;
            //主播加收益
            n = orderMapper.anchorBeanPlus(receive, anchorid);
            int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
            z = orderMapper.companyAccept(consume.subtract(receive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }
        }
        try {
            rankingUtil.addOrUpdateUserWealth(userid, value);
            rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    @Override
    @Transactional
    public int userCoinToAnchorBoxInRoom(Long userid, BigDecimal consume, Long anchorid, Long familyid, Long liveRoomId, BigDecimal receive, String time, Long orderid, BigDecimal value) {
        log.info("userCoinToAnchorBoxInRoom" + " " + userid + " " + consume + " " + anchorid + " " + familyid + " " + liveRoomId + " " + receive + " " + time + " " + orderid + " " + value);
        int z = 0;
//        if (consume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            if (null != familyid) {
//                String mode = orderMapper.findGuildMode(familyid);
//                int n = 0;
//                //主播加收益
//                if (mode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(receive, anchorid);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(receive, anchorid);
//                }
//                //收益记录
//                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
//                z = orderMapper.companyAccept(consume.subtract(receive));
//                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
//                    throw new RuntimeException("更新异常");
//                }
//            } else {
//                String mode = "0";
//                int n = 0;
//                //主播加收益
//                n = orderMapper.anchorBeanPlus(receive, anchorid);
//                int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
//                z = orderMapper.companyAccept(consume.subtract(receive));
//                if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
//                    throw new RuntimeException("更新异常");
//                }
//            }
//
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
        if (beforeBalance.compareTo(consume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(consume);
        //扣币
        int i = orderMapper.decreaseCoin(userid, consume);
        //扣币记录
        int m = orderMapper.addCoinOrder(userid, consume, 3L, orderid, time, beforeBalance, afterBalance);
        if (null != familyid) {
            String mode = orderMapper.findGuildMode(familyid);
            int n = 0;
            //主播加收益
            if (mode.equals("0")) {
                n = orderMapper.anchorBeanPlus(receive, anchorid);
            } else {
                n = orderMapper.anchorBeanLockPlus(receive, anchorid);
            }
            //收益记录
            int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
            z = orderMapper.companyAccept(consume.subtract(receive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }
        } else {
            String mode = "0";
            int n = 0;
            //主播加收益
            n = orderMapper.anchorBeanPlus(receive, anchorid);
            int o = orderMapper.anchorBeanRecord(userid, anchorid, familyid, liveRoomId, receive, time, orderid, 0L, Integer.parseInt(mode));
            z = orderMapper.companyAccept(consume.subtract(receive));
            if (i == 0 || m == 0 || n == 0 || o == 0 || z == 0) {
                throw new RuntimeException("更新异常");
            }
        }

        try {
            rankingUtil.addOrUpdateUserWealth(userid, value);
            rankingUtil.addOrUpdateAnchorCharm(anchorid, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorid, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }


    @Override
    @Transactional
    public int userToManyBoxInRoom(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid, BigDecimal value) throws RuntimeException {
        log.info("userToManyBoxInRoom" + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid + " " + value);
        String time = getTime();
        int z = 0;
//        if (userConsume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            int n = 0;
//            int o = 0;
//            if (null != anchorGuildId) {
//                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
//                //主播加收益
//                if (anchorMode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
//                }
//                //主播收益记录
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//
//            } else {
//                String anchorMode = "0";
//                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//            }
//
//
//            int p = 0;
//            int q = 0;
//            if (null != masterGuildId) {
//                String masterMode = orderMapper.findGuildMode(masterGuildId);
//                //厅主加收益
//                if (masterMode.equals("0")) {
//                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                } else {
//                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
//                }
//                //厅主收益记录
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//
//            } else {
//                String masterMode = "0";
//                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//            }
//
//
//            int r = 0;
//            int s = 0;
//            if (null != leaderGuildId) {
//                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
//                //公会长加收益
//                if (leaderMode.equals("0")) {
//                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
//                } else {
//                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
//                }
//                //公会长收益记录
//                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
//
//            } else {
//                String leaderMode = "0";
//                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
//                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
//            }
//
//            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
//            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
//                throw new RuntimeException("更新异常");
//            }
//
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(userConsume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(userConsume);
        //扣钻
        int i = orderMapper.decreaseDiamond(userid, userConsume);
        //扣钻记录
        int m = orderMapper.addOrder(userid, userConsume, "box", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

        int n = 0;
        int o = 0;
        if (null != anchorGuildId) {
            String anchorMode = orderMapper.findGuildMode(anchorGuildId);
            //主播加收益
            if (anchorMode.equals("0")) {
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            } else {
                n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
            }
            //主播收益记录
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

        } else {
            String anchorMode = "0";
            n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
        }


        int p = 0;
        int q = 0;
        if (null != masterGuildId) {
            String masterMode = orderMapper.findGuildMode(masterGuildId);
            //厅主加收益
            if (masterMode.equals("0")) {
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            } else {
                p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
            }
            //厅主收益记录
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

        } else {
            String masterMode = "0";
            p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
        }


        int r = 0;
        int s = 0;
        if (null != leaderGuildId) {
            String leaderMode = orderMapper.findGuildMode(leaderGuildId);
            //公会长加收益
            if (leaderMode.equals("0")) {
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
            } else {
                r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
            }
            //公会长收益记录
            s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

        } else {
            String leaderMode = "0";
            r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
            s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
        }

        z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
        if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
            throw new RuntimeException("更新异常");
        }

        try {
            rankingUtil.addOrUpdateUserWealth(userid, value);
            rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }

    /**
     * 酷币一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     * @throws RuntimeException
     */
    @Override
    @Transactional
    public int userCoinToManyBoxInRoom(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long leaderId, Long leaderGuildId, BigDecimal leaderReceive, Long liveRoomId, Long orderid, BigDecimal value) throws RuntimeException {
        log.info("userCoinToManyBoxInRoom" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + leaderId + " " + leaderGuildId + " " + leaderReceive + " " + liveRoomId + " " + orderid + " " + value);
        String time = getTime();
        int z = 0;
//        if (userConsume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            int n = 0;
//            int o = 0;
//            if (null != anchorGuildId) {
//                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
//                //主播加收益
//                if (anchorMode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
//                }
//                //主播收益记录
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//
//            } else {
//                String anchorMode = "0";
//                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//            }
//
//
//            int p = 0;
//            int q = 0;
//            if (null != masterGuildId) {
//                String masterMode = orderMapper.findGuildMode(masterGuildId);
//                //厅主加收益
//                if (masterMode.equals("0")) {
//                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                } else {
//                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
//                }
//                //厅主收益记录
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//
//            } else {
//                String masterMode = "0";
//                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//            }
//
//
//            int r = 0;
//            int s = 0;
//            if (null != leaderGuildId) {
//                String leaderMode = orderMapper.findGuildMode(leaderGuildId);
//                //公会长加收益
//                if (leaderMode.equals("0")) {
//                    r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
//                } else {
//                    r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
//                }
//                //公会长收益记录
//                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
//
//            } else {
//                String leaderMode = "0";
//                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
//                s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
//            }
//
//            z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
//            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
//                throw new RuntimeException("更新异常");
//            }
//
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
        if (beforeBalance.compareTo(userConsume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(userConsume);
        //扣币
        int i = orderMapper.decreaseCoin(userid, userConsume);
        //扣币记录
        int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

        int n = 0;
        int o = 0;
        if (null != anchorGuildId) {
            String anchorMode = orderMapper.findGuildMode(anchorGuildId);
            //主播加收益
            if (anchorMode.equals("0")) {
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            } else {
                n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
            }
            //主播收益记录
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

        } else {
            String anchorMode = "0";
            n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
        }


        int p = 0;
        int q = 0;
        if (null != masterGuildId) {
            String masterMode = orderMapper.findGuildMode(masterGuildId);
            //厅主加收益
            if (masterMode.equals("0")) {
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            } else {
                p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
            }
            //厅主收益记录
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

        } else {
            String masterMode = "0";
            p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
        }


        int r = 0;
        int s = 0;
        if (null != leaderGuildId) {
            String leaderMode = orderMapper.findGuildMode(leaderGuildId);
            //公会长加收益
            if (leaderMode.equals("0")) {
                r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
            } else {
                r = orderMapper.anchorBeanLockPlus(leaderReceive, leaderId);
            }
            //公会长收益记录
            s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));

        } else {
            String leaderMode = "0";
            r = orderMapper.anchorBeanPlus(leaderReceive, leaderId);
            s = orderMapper.anchorBeanRecord(userid, leaderId, leaderGuildId, liveRoomId, leaderReceive, time, orderid, 4L, Integer.parseInt(leaderMode));
        }

        z = orderMapper.companyAccept(((userConsume.subtract(anchorReceive)).subtract(masterReceive)).subtract(leaderReceive));
        if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || r == 0 || s == 0 || z == 0) {
            throw new RuntimeException("更新异常");
        }

        try {
            rankingUtil.addOrUpdateUserWealth(userid, value);
            rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }

    @Override
    @Transactional
    public int userToTwoBoxInRoom(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid, BigDecimal value) {
        log.info("userToTwoBoxInRoom" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid + " " + value);
        String time = getTime();
        int z = 0;
//        if (userConsume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            int n = 0;
//            int o = 0;
//            if (null != anchorGuildId) {
//                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
//                //主播加收益
//                if (anchorMode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
//                }
//                //主播收益记录
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//
//            } else {
//                String anchorMode = "0";
//                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//            }
//
//
//            int p = 0;
//            int q = 0;
//            if (null != masterGuildId) {
//                String masterMode = orderMapper.findGuildMode(masterGuildId);
//                //厅主加收益
//                if (masterMode.equals("0")) {
//                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                } else {
//                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
//                }
//                //厅主收益记录
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//
//            } else {
//                String masterMode = "0";
//                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//            }
//
//
//            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
//            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
//                throw new RuntimeException("更新异常");
//            }
//
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userDiamondQuery(userid);
        if (beforeBalance.compareTo(userConsume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(userConsume);
        //扣钻
        int i = orderMapper.decreaseDiamond(userid, userConsume);
        //扣钻记录
        int m = orderMapper.addOrder(userid, userConsume, "box", String.valueOf(orderid), "", time, 0L, beforeBalance, afterBalance);

        int n = 0;
        int o = 0;
        if (null != anchorGuildId) {
            String anchorMode = orderMapper.findGuildMode(anchorGuildId);
            //主播加收益
            if (anchorMode.equals("0")) {
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            } else {
                n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
            }
            //主播收益记录
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

        } else {
            String anchorMode = "0";
            n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
        }


        int p = 0;
        int q = 0;
        if (null != masterGuildId) {
            String masterMode = orderMapper.findGuildMode(masterGuildId);
            //厅主加收益
            if (masterMode.equals("0")) {
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            } else {
                p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
            }
            //厅主收益记录
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

        } else {
            String masterMode = "0";
            p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
        }

        z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
        if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
            throw new RuntimeException("更新异常");
        }

        try {
            rankingUtil.addOrUpdateUserWealth(userid, userConsume);
            rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }

    @Override
    @Transactional
    public int userCoinToTwoBoxInRoom(Long userid, BigDecimal userConsume, Long anchorId, Long anchorGuildId, BigDecimal anchorReceive, Long masterId, Long masterGuildId, BigDecimal masterReceive, Long liveRoomId, Long orderid, BigDecimal value) {
        log.info("userCoinToTwoBoxInRoom" + " " + userid + " " + userConsume + " " + anchorId + " " + anchorGuildId + " " + anchorReceive + " " + masterId + " " + masterGuildId + " " + masterReceive + " " + liveRoomId + " " + orderid + " " + value);

        String time = getTime();
        int z = 0;
//        if (userConsume.equals(BigDecimal.valueOf(0))) {
//            int i = 1;
//            int m = 1;
//            int n = 0;
//            int o = 0;
//            if (null != anchorGuildId) {
//                String anchorMode = orderMapper.findGuildMode(anchorGuildId);
//                //主播加收益
//                if (anchorMode.equals("0")) {
//                    n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                } else {
//                    n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
//                }
//                //主播收益记录
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//
//            } else {
//                String anchorMode = "0";
//                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
//                o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
//            }
//
//
//            int p = 0;
//            int q = 0;
//            if (null != masterGuildId) {
//                String masterMode = orderMapper.findGuildMode(masterGuildId);
//                //厅主加收益
//                if (masterMode.equals("0")) {
//                    p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                } else {
//                    p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
//                }
//                //厅主收益记录
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//
//            } else {
//                String masterMode = "0";
//                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
//                q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
//            }
//
//            z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
//            if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
//                throw new RuntimeException("更新异常");
//            }
//
//            try {
////                rankingUtil.addOrUpdateUserWealth(userid, value);
//                rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
//                roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, value);
//                roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
//            } catch (Exception e) {
//                log.error("排行榜数据插入失败" + e.getMessage());
//            }
//            return 1;
//        } else {
        BigDecimal beforeBalance = orderMapper.userCoinQuery(userid);
        if (beforeBalance.compareTo(userConsume) < 0) {
            return -1;
        }
        BigDecimal afterBalance = beforeBalance.subtract(userConsume);
        //扣币
        int i = orderMapper.decreaseCoin(userid, userConsume);
        //扣币记录
        int m = orderMapper.addCoinOrder(userid, userConsume, 3L, orderid, time, beforeBalance, afterBalance);

        int n = 0;
        int o = 0;
        if (null != anchorGuildId) {
            String anchorMode = orderMapper.findGuildMode(anchorGuildId);
            //主播加收益
            if (anchorMode.equals("0")) {
                n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            } else {
                n = orderMapper.anchorBeanLockPlus(anchorReceive, anchorId);
            }
            //主播收益记录
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));

        } else {
            String anchorMode = "0";
            n = orderMapper.anchorBeanPlus(anchorReceive, anchorId);
            o = orderMapper.anchorBeanRecord(userid, anchorId, anchorGuildId, liveRoomId, anchorReceive, time, orderid, 0L, Integer.parseInt(anchorMode));
        }


        int p = 0;
        int q = 0;
        if (null != masterGuildId) {
            String masterMode = orderMapper.findGuildMode(masterGuildId);
            //厅主加收益
            if (masterMode.equals("0")) {
                p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            } else {
                p = orderMapper.anchorBeanLockPlus(masterReceive, masterId);
            }
            //厅主收益记录
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));

        } else {
            String masterMode = "0";
            p = orderMapper.anchorBeanPlus(masterReceive, masterId);
            q = orderMapper.anchorBeanRecord(userid, masterId, masterGuildId, liveRoomId, masterReceive, time, orderid, 3L, Integer.parseInt(masterMode));
        }
        z = orderMapper.companyAccept((userConsume.subtract(anchorReceive)).subtract(masterReceive));
        if (i == 0 || m == 0 || n == 0 || o == 0 || p == 0 || q == 0 || z == 0) {
            throw new RuntimeException("更新异常");
        }

        try {
            rankingUtil.addOrUpdateUserWealth(userid, userConsume);
            rankingUtil.addOrUpdateAnchorCharm(anchorId, value);
            roomRankingUtil.addOrUpdateUserWealth(userid, liveRoomId, userConsume);
            roomRankingUtil.addOrUpdateAnchorCharm(anchorId, liveRoomId, value);
        } catch (Exception e) {
            log.error("排行榜数据插入失败" + e.getMessage());
        }
        return 1;
//        }
    }
}
