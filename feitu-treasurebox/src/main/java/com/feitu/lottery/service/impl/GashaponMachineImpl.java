package com.feitu.lottery.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.common.utils.HttpUtil;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.gift.service.impl.GiftGiftServiceImpl;
import com.feitu.lottery.constant.GameConstant;
import com.feitu.lottery.domain.GashDTO;
import com.feitu.lottery.domain.GashaponDTO;
import com.feitu.lottery.domain.GashaponVO;
import com.feitu.lottery.domain.GetBack;
import com.feitu.lottery.exception.DrawException;
import com.feitu.lottery.exception.DrawExceptionCode;
import com.feitu.lottery.service.IGashaponMachine;
import com.feitu.lottery.util.SnowflakeIdGenerator;
import com.feitu.money.service.OrderService;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.domain.Gashaponguarantee;
import com.feitu.treasurebox.domain.Gashaponrecord;
import com.feitu.treasurebox.domain.GlobalGuarantee;
import com.feitu.treasurebox.mapper.GashaponMapper;
import com.feitu.treasurebox.mapper.GashaponguaranteeMapper;
import com.feitu.treasurebox.mapper.GashaponrecordMapper;
import com.feitu.treasurebox.mapper.GlobalGuaranteeMapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.security.SecureRandom;
import java.sql.Array;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

import static com.feitu.common.constant.BaseConstans.BaseGift.GIFT_REDIS_BILLBOARD;
import static com.feitu.lottery.constant.GameConstant.*;

/**
 * 扭蛋机
 */
@Service
@Slf4j
public class GashaponMachineImpl implements IGashaponMachine {

    @Autowired
    private OrderService orderService;
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private GashaponMapper gashaponMapper;
    @Autowired
    private GashaponrecordMapper gashaponrecordMapper;
    @Autowired
    private GlobalGuaranteeMapper globalGuaranteeMapper;
    private Lock lock = new ReentrantLock();
    private AtomicBoolean idGenerated = new AtomicBoolean(false);
    private static String snowBatchNum = "0";
    private SnowflakeIdGenerator snowflakeIdGenerator = new SnowflakeIdGenerator(1, 2);
    @Autowired
    private RedisUtils redisUtils;
    //当前redis中的ip

    private static int localToken = 0;
    private static int temp = 0;
    private static Long qiuId = 0L;


    //    @Scheduled(cron = "* * * * * *")
    public void statrtTask() {
        int remainingTimeInSeconds = 0;
        try {
            Object id = redisUtils.get(TOKEN_ID);
            // 判断redis中是否存有令牌
            if (!redisUtils.hasKey(TOKEN)) {
                redisCache.deleteObject(GameConstant.PRIZE_POOL);
                log.info("当前服务获取到令牌");
                if (Objects.isNull(id)) {
                    redisUtils.set(TOKEN_ID, 1);
                    localToken = 1;
                } else {
                    localToken = (int) redisUtils.incr(TOKEN_ID, 1);
                    log.info("当前服务获取到令牌参数{}", localToken);
                    if (localToken > 100) {
                        redisUtils.set(TOKEN_ID, 1);
                        localToken = 1;
                    }
                }
                redisUtils.set(TOKEN, localToken, 61L);
                snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
                redisUtils.set("snowBatchNum", snowflakeIdGenerator);
                temp = 0;
            } else {
                log.info("当前令牌");
                remainingTimeInSeconds = redisTemplate.getExpire(TOKEN).intValue();
                // 判断当前服务器是否拥有令牌
                int nowToken = (int) redisUtils.get(TOKEN);
                log.info("当前令牌:{},redis中的令牌{},剩余时间{}", localToken, nowToken, remainingTimeInSeconds);
                if (remainingTimeInSeconds <= 1) {
                    redisUtils.set(TOKEN, localToken, 61L);
                }
                if (localToken == nowToken) {
                    if (remainingTimeInSeconds <= 5) {
                        if (temp == 0) {
//                            log.info("开始游戏：{}", remainingTimeInSeconds);
                            openGashaponGame();
                            temp = 1;
                        }
                    }
                    if (remainingTimeInSeconds <= 1) {
                        restartCountdown();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private void restartCountdown() {
//        redisCache.deleteObject(PRIZE_POOL + localToken);
        redisCache.deleteObject(TEMP);
        redisCache.deleteObject(TOKEN);
//        redisCache.deleteObject("GASHAPON_COST");
//        redisCache.deleteObject("user_id");
//        redisCache.deleteObject("MINIMUM_GUARANTEE");
    }

    private void deleteForNullData() {
        gashaponrecordMapper.deleteForNullData();
    }

    @Override
    @Transactional
    public int isOpen(Long userId) {
        // 扣款
        countdown();
        Object o = redisTemplate.opsForHash().get(PRIZE_POOL + localToken, userId.toString());
        if (Objects.nonNull(o)) {
            List<Gashapon> gashapons = (List<Gashapon>) o;
            long sum = gashapons.stream().mapToLong(g -> g.getUserDefined().longValue()).sum();
            Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(userId, snowBatchNum);
            Date date = new Date();
            String format = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(date);
            int i = orderService.editCoin(userId, new BigDecimal(sum), 1l, gashaponrecord.getId(), format);
            // 加钱
            gashapons = gashapons.stream().filter(g -> g.getUserDefined().longValue() != 0).collect(Collectors.toList());
            BigDecimal zhong = null;
            for (Gashapon gashapon2 : gashapons) {
                if (gashapon2.getId().equals(gashaponrecord.getLuckGashapon())) {
                    BigDecimal userDefined = gashapon2.getUserDefined();
                    Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
                    zhong = userDefined.multiply(new BigDecimal(gashapon.getOriginalDefined()));
                    orderService.editCoin(userId, zhong, 2L, gashaponrecord.getId(), format);
                }
            }
            MiaoYuAssert.insufficient(i, ResponseCode.RESPONSE_CODE_500);
        }

        return 1;
    }

    /**
     * 找到该玩家参与的游戏情况
     *
     * @param userId
     * @param gashaponVOS
     * @return
     */
    private static GashaponVO getGashaponVO(Long userId, List<GashaponVO> gashaponVOS) {
        GashaponVO vo = new GashaponVO();
        for (GashaponVO gashaponVO : gashaponVOS) {
            if (gashaponVO.getUserId() == userId || gashaponVO.getUserId().equals(userId)) {
                vo = gashaponVO;
            }
        }
        return vo;
    }

    /**
     * 之前的开启倒计时（暂时没啥用）
     *
     * @return
     */
    @Override
    public String startCountdown() {
        return null;
    }

    /**
     * 获取当前倒计时，每次玩家进来会调用
     *
     * @return
     */
    @Override
    public int countdown() {
//        String s = HttpUtil.httpGet("http://127.0.0.1:8079/treasurebox/gashapon/countdown");
//        String s1 = HttpUtil.httpGet("http://127.0.0.1:8079/treasurebox/gashapon");
        String s = HttpUtil.httpGet("http://8.137.96.82:8079/treasurebox/gashapon/countdown");
        String s1 = HttpUtil.httpGet("http://8.137.96.82:8079/treasurebox/gashapon");
//        String s = HttpUtil.httpGet("http://43.139.127.57:8079/treasurebox/gashapon/countdown");
//        String s1 = HttpUtil.httpGet("http://43.139.127.57:8079/treasurebox/gashapon");
        JSONObject token = JSONObject.parseObject(s1);
        JSONObject jsonObject = token.getJSONObject("data");
        snowBatchNum = jsonObject.getString("snowBatchNum");
        localToken = jsonObject.getInteger("localToken");
        JSONObject parse = JSONObject.parseObject(s);
        Integer data = parse.getInteger("data");
        return data.intValue();
    }

    /**
     * 将每种扭蛋的总价格取出来加在一起
     *
     * @return
     */
    @Override
    public BigDecimal screenUserPirze() {
        BigDecimal bigDecimal = new BigDecimal(0.00);
        for (int i = 1; i <= 8; i++) {
            // 1号扭蛋就是ballidentifier_1，2号扭蛋就是ballidentifier_2......
//            List<GashDTO> gashList = redisCache.getCacheList(GameConstant.BALL_IDENTIFIER + i);
            Map entries = redisTemplate.opsForHash().entries(PRIZE_POOL);
            System.out.println(entries);
            Iterator<Map.Entry<Object,Object>> iterator = entries.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<Object, Object> entry = iterator.next();
                bigDecimal = bigDecimal.add((BigDecimal) entry.getValue());
            }
        }
        return bigDecimal;
    }

    // 没用
    @Override
    public List<GashaponVO> playGashapon() {
        return null;
    }

    // 没用
    @Override
    public Long getListByRedis(GashaponDTO dto) {
        return null;
    }

    /**
     * 10秒倒计时内退出过再进来查看当前用户是否参与过（好像没用了）
     *
     * @param userId：用户id
     * @return
     */
//    @Override
//    public GetBack afaterGetBatchNum(Long userId) {
////        snowBatchNum = "236964697046392832";
////        snowBatchNum = redisCache.getCacheObject(GameConstant.TEMP);
//        GetBack getBack = new GetBack();
//        // 查看当前用户是否参加过游戏
//        Gashaponrecord byUserIdAndBatchNum = gashaponrecordMapper.findByUserIdAndBatchNum(userId, snowBatchNum);
//        if (byUserIdAndBatchNum == null) {
//            // 如果无人参与
//            if (gashaponrecordMapper.selectByBatchNumAndUserId(snowBatchNum) == null) {
//                // 返回虚构结果
//                GetBack open = isOpen(userId);
//                return open;
//            } else {
//                // 如果当前用户没有参与，但是有其他玩家参与
//                List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
//                for (Gashaponrecord gashaponrecord : gashaponrecords) {
//                    GashaponVO gashaponVO = new GashaponVO();
//                    Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
//                    gashaponVO.setPic(gashapon.getPic());
////                    if (gashaponrecord.getWinner() == 0) {
////                        gashaponVO.setCode(GameConstant.LOSE_CODE);
////                    } else if (gashaponrecord.getWinner() == 1) {
////                        gashaponVO.setCode(GameConstant.SUCCESS_CODE);
////                    }
//                    gashaponVO.setLuckGashapon(gashaponrecord.getLuckGashapon());
//                    getBack.setIsBoole(false);
//                    getBack.setGashaponVO(gashaponVO);
//                    break;
//                }
//                return getBack;
//            }
//        } else {
//            // 当前用户已经参与过游戏了
//            List<GashaponVO> gashaponVOS = new ArrayList<>();
//            Boolean originalKey = redisTemplate.hasKey(GameConstant.ORIGINAL_EGG_PRIZE_POOL);
//            Boolean eggKey = redisTemplate.hasKey(GameConstant.PRIZE_POOL);
//            // 如果没有执行的话手动执行开始游戏接口
//            if (originalKey && eggKey) {
//                gashaponVOS = playGashapon();
//                // 全部都退出的情况
//                for (GashaponVO gashaponVO : gashaponVOS) {
//                    // 查询当前用户的中奖情况
//                    if (gashaponVO.getUserId() == userId || gashaponVO.getUserId().equals(userId)) {
//                        GashaponVO gash = new GashaponVO();
//                        gash.setPic(gashaponVO.getPic());
//                        gash.setLuckGashapon(gashaponVO.getLuckGashapon());
//                        if (gashaponVO.getCode() == GameConstant.LOSE_CODE) {
//                            gash.setCode(GameConstant.LOSE_CODE);
//                        } else if (gashaponVO.getCode() == GameConstant.SUCCESS_CODE) {
//                            gash.setCode(GameConstant.SUCCESS_CODE);
//                        }
//                        gash.setBonus(gashaponVO.getBonus());
//                        getBack.setIsBoole(true);
//                        getBack.setGashaponVO(gash);
//                        return getBack;
//                    }
//                }
//            } else {
//                // 当前参与游戏的用户推出，但是游戏中还有其他用户的情况
//                Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(userId, snowBatchNum);
//                GashaponVO gashaponVO = new GashaponVO();
//                Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
//                gashaponVO.setPic(gashapon.getPic());
//                if (gashaponrecord.getWinner() == 1) {
//                    gashaponVO.setCode(GameConstant.SUCCESS_CODE);
//                } else if (gashaponrecord.getWinner() == 0) {
//                    gashaponVO.setCode(GameConstant.LOSE_CODE);
//                }
//                gashaponVO.setBonus(gashaponrecord.getPrizeCurrency());
//                gashaponVO.setLuckGashapon(gashaponrecord.getLuckGashapon());
//                getBack.setIsBoole(true);
//                getBack.setGashaponVO(gashaponVO);
//                return getBack;
//            }
//            return getBack;
//        }
//    }

    /**
     * 参与游戏50秒内退出过查看当前用户是否参与过
     *
     * @param userId：用户id
     * @return
     */
    @Override
    public GetBack beforeGetBatchNum(Long userId) {
        GetBack getBack = new GetBack();
        // 看redis中有没有人参与过
        Boolean originalKey = redisTemplate.hasKey(GameConstant.ORIGINAL_EGG_PRIZE_POOL);
        Boolean eggKey = redisTemplate.hasKey(GameConstant.PRIZE_POOL);
        // 没人参与
        if (!originalKey && !eggKey) {
            getBack.setIsBoole(false);
            return getBack;
        } else {
            // 有人参与
            List<GashaponDTO> GashaponDTOS = redisCache.getCacheList(GameConstant.PRIZE_POOL);
            for (GashaponDTO gashaponDTO : GashaponDTOS) {
                // 自己有参与
                if (gashaponDTO.getUserId() == userId || gashaponDTO.getUserId().equals(userId)) {
                    getBack.setIsBoole(true);
                    break;
//                    return getBack;
                } else {
                    // 自己没参与
                    getBack.setIsBoole(false);
//                    return getBack;
                }
            }
        }
        return getBack;
    }

    // 没用
    private static void renewingEgg(List<Gashapon> gashapons, StringJoiner idsStrJoiner) {
        for (Gashapon gash : gashapons) {
            if (gash.getUserDefined().compareTo(BigDecimal.ZERO) != 0) {
                idsStrJoiner.add(String.valueOf(gash.getId()));
            }
        }
    }

    @Data
    private class Gshapon {
        private BigDecimal userDefined;
        private Long gashaponId;
    }

    /**
     * 参与游戏  扣钱,将球放入redis
     *
     * @param userId:userId:用户id gashapon：玩家选择的扭蛋(单个)
     *                           roomId：房间的id
     * @return
     */
    @Override
//    @Transactional(isolation = READ_COMMITTED)
    public int putInRedisBylist(Long userId) {
        countdown();
        int nowToken = (int) redisTemplate.opsForValue().get(TOKEN);
        if (localToken != nowToken) {
            localToken = nowToken;
            SnowflakeIdGenerator snowflakeId = (SnowflakeIdGenerator) redisUtils.get("snowBatchNum");
            snowBatchNum = String.valueOf(snowflakeId.nextId());
        }
        Object o = redisTemplate.opsForHash().get(PRIZE_POOL + localToken, userId.toString());
        List<Gashapon> gashaponList = null;
        if (Objects.nonNull(o) && o instanceof List) {
            gashaponList = (List<Gashapon>) o;
        }
//        redisTemplate.opsForHash().put(PRIZE_POOL + localToken, oneGash.getUserId().toString(), oneGash.getGashaponList());
//        redisTemplate.expire(PRIZE_POOL + localToken, 2, TimeUnit.MINUTES);
        // 判断当前用户酷币是否充足
//        BigDecimal coin = orderService.findCoin(userId);
        long sum = gashaponList.stream().mapToLong(g -> g.getUserDefined().longValue()).sum(); //用户消费的
//        if (coin.longValue() < sum) {
//            throw new BusinessException(DrawExceptionCode.COOL_COIN_NOT_SUFFICIENT_FUNDS.getCode(), DrawExceptionCode.COOL_COIN_NOT_SUFFICIENT_FUNDS.getMessge());
//        }
        lock.lock();
        Date date = new Date();
        for (Gashapon gashapon : gashaponList) {
            redisTemplate.opsForValue().increment("MINIMUM_GUARANTEE:"+localToken,gashapon.getUserDefined().longValue());
            redisTemplate.opsForHash().increment("GASHAPON_COST:"+localToken, gashapon.getId().toString(), gashapon.getUserDefined().longValue());
        }
        redisTemplate.expire("MINIMUM_GUARANTEE:"+localToken,2,TimeUnit.MINUTES);
        redisTemplate.expire("GASHAPON_COST:"+localToken,2,TimeUnit.MINUTES);
        try {
            List<Gashapon> collect1 = gashaponList.stream().filter(g -> g.getUserDefined().signum() > 0).collect(Collectors.toList());
            String collect = "";
            if (collect1.size() > 0) {
                collect = collect1.stream().map(g -> g.getId().toString()).collect(Collectors.joining(","));
            }
            Gashaponrecord gashaponrecord = new Gashaponrecord();
            BigDecimal bigDecimal = new BigDecimal(sum);
            gashaponrecord.setUserId(userId);
            gashaponrecord.setBatchNum(snowBatchNum);
            gashaponrecord.setWriteMoment(date);
            gashaponrecord.setPositionSelected(collect);
            gashaponrecord.setPayMoney(bigDecimal);
            gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
        } catch (BusinessException e) {
            e.printStackTrace();
            throw new BusinessException(e.getCode(), e.getMessage());
        } finally {
            lock.unlock();
        }
        return 1;
    }

    class GameThread implements Runnable {

        private RedisTemplate redisTemplate;
        private GashaponrecordMapper gashaponrecordMapper;

        private GlobalGuaranteeMapper globalGuaranteeMapper;
        private Long aLong; // 用户id

        private String snowBatchNum; // 批号
        private List<Gashapon> gashapons; // 全部蛋
        private Long id; // 蛋id
        private int status; // 保底池够不够的状态 1 够， 0 球未全选（保底池不够） 2 球全选（保底池不够）

        private int localToken; // 令牌
        private OrderService orderService;
        private GashaponMapper gashaponMapper;
        private CountDownLatch latch;

        public GameThread(RedisTemplate redisTemplate,
                          GashaponrecordMapper gashaponrecordMapper,
                          Long aLong, List<Gashapon> gashapons,
                          String snowBatchNum, Long id, int status,
                          int localToken, OrderService orderService,
                          GashaponMapper gashaponMapper,
                          CountDownLatch latch,
                          GlobalGuaranteeMapper globalGuaranteeMapper) {
            this.redisTemplate = redisTemplate;
            this.gashaponrecordMapper = gashaponrecordMapper;
            this.aLong = aLong;
            this.gashapons = gashapons;
            this.snowBatchNum = snowBatchNum;
            this.id = id;
            this.status = status;
            this.localToken = localToken;
            this.orderService = orderService;
            this.gashaponMapper = gashaponMapper;
            this.latch = latch;
            this.globalGuaranteeMapper = globalGuaranteeMapper;
        }

        @Override
        public void run() {
            try {
                //hashOperations.increment(PRIZE_POOL + localToken + oneGash.getUserId().toString(), oneGash.getGashapon().getId().toString(), oneGash.getGashapon().getUserDefined().longValue());
                List<Gashapon> gashaponList = (List<Gashapon>) redisTemplate.opsForHash().get(PRIZE_POOL + localToken, aLong.toString());
                gashaponList = gashaponList.stream().filter(g -> g.getUserDefined().longValue() != 0).collect(Collectors.toList());
                // 处理保底，去掉中奖球，其他球95
                BigDecimal bigDecimal1 = e();
                BigDecimal zhong = null;
                int winner = -1;
                Date date = new Date();
                String format = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(date);
                Gashaponrecord gashaponrecord = gashaponrecordMapper.selectByUserId(aLong, snowBatchNum);
                boolean flag = false;
                for (Gashapon gashapon2 : gashaponList) {
                    if (gashapon2.getId().equals(id)) {
                        // 这个用户中奖了
                        BigDecimal userDefined = gashapon2.getUserDefined();
                        Gashapon gashapon = gashaponMapper.selectGashaponById(id.longValue());
                        zhong = userDefined.multiply(new BigDecimal(gashapon.getOriginalDefined()));
                        winner = 1;
//                            payMoney = payMoney.add(bigDecimal);
//                        orderService.editCoin(aLong, zhong, 2L, gashaponrecord.getId(), format);
                        globalGuaranteeMapper.updateGlobal(zhong.toString());
                        gashaponrecord.setPrizeCurrency(zhong);
                        flag = true;
                    } else {
                        BigDecimal multiply = gashapon2.getUserDefined().multiply(new BigDecimal(0.95));
                        bigDecimal1 = bigDecimal1.add(multiply);
                        winner = 0;
                    }
                }
                if (flag) {
                    gashaponrecord.setWinner(1);
                    gashaponrecord.setPrizeCurrency(zhong);
                } else {
                    gashaponrecord.setWinner(winner);
                    gashaponrecord.setPrizeCurrency(new BigDecimal(0));
                }
                gashaponrecord.setWriteMoment(date);
                gashaponrecordMapper.updateGashaponrecord(gashaponrecord);
//                redisTemplate.opsForValue().set("MINIMUM_GUARANTEE:"+localToken, bigDecimal1); // 一个用户的保底
            } finally {
                latch.countDown();
            }
        }
    }

    public BigDecimal e() {
        Object value = redisTemplate.opsForValue().get("MINIMUM_GUARANTEE:"+localToken);
        BigDecimal bigDecimal1 = null;
        if (Objects.isNull(value)) {
            bigDecimal1 = new BigDecimal(0);
        } else {
            if (value instanceof BigDecimal) {
                bigDecimal1 = (BigDecimal) value;
            } else if (value instanceof String) {
                bigDecimal1 = new BigDecimal((String) value);
            } else if (value instanceof BigInteger) {
                bigDecimal1 = new BigDecimal((BigInteger) value);
            } else if (value instanceof Number) {
                bigDecimal1 = new BigDecimal(((Number) value).doubleValue());
            } else if (value instanceof Integer) {
                bigDecimal1 = new BigDecimal((Integer) value);
            }
        }
        return bigDecimal1;
    }


    /**
     * 开启游戏
     *
     * @return
     */
//(isolation = READ_COMMITTED)
    @Override
//    @Transactional
    public List<GashaponVO> openGashaponGame() {
        // TODO 进入公司账户
//        Date date = new Date();
        List<GashaponVO> registrar = new ArrayList<>();
        Set keys = redisTemplate.opsForHash().keys(PRIZE_POOL + localToken);
        List<String> userIds = (List<String>) keys.stream().collect(Collectors.toList());
        // 如果当前没有任何人参与那么就返回一个虚构的扭蛋，如果isEgg和isOgg都为空则表示没人参与
        if (userIds.size() == 0) {
            // 当前无人参加
//            snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
            SecureRandom secureRandom = new SecureRandom();
            Long randomIndex = (long) (secureRandom.nextInt(8) + 1);
            Gashapon gashapon = gashaponMapper.selectGashaponById(randomIndex);
            Gashaponrecord gashaponrecord = new Gashaponrecord();
            gashaponrecord.setLuckGashapon(gashapon.getId());
            gashaponrecord.setBatchNum(snowBatchNum);
            gashaponrecord.setWriteMoment(new Date());
            gashaponrecord.setWinner(2);
//            gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
            qiuId = gashaponrecord.getId();
            redisTemplate.opsForValue().set("GASHAPON_ID", gashapon.getId().toString());
            return registrar;
        }
        BigDecimal bigDecimal = screenUserPirze(); // 所有用户的
        GlobalGuarantee globalGuarantee = globalGuaranteeMapper.selectGlobalGuaranteeById(null);  // 保底池总金额,不包含本轮
        log.info("概论游戏的总酷币:{}", globalGuarantee);
        BigDecimal guaranteeMoney = globalGuarantee.getGuaranteeMoney();  // 保底池总金额,不包含本轮
        BigDecimal add = bigDecimal.add(guaranteeMoney); // 保底总金额
//            redisTemplate.opsForHash().increment("GASHAPON_COST",oneGash.getGashapon().getId().toString(),oneGash.getGashapon().getUserDefined().longValue());
        List<Gashapon> gashapons = gashaponMapper.selectGashaponList(new Gashapon());
        List<Long> ids = new ArrayList<>();
        List<Long> longs1 = new ArrayList<>();
        boolean bool = false;
        List<Gashapon> maxBigDecimal = new ArrayList<>();
        for (Gashapon gashapon : gashapons) {
            Integer temp = (Integer) redisTemplate.opsForHash().get("GASHAPON_COST:"+localToken, gashapon.getId().toString());
            BigDecimal gashaponBigDecimal = null;
            if (temp.equals(0)) {
                gashaponBigDecimal = new BigDecimal(0);
                longs1.add(gashapon.getId());
                bool = true;
            } else {
                gashaponBigDecimal = new BigDecimal(temp);
            }
            BigDecimal multiply = gashaponBigDecimal.multiply(new BigDecimal(gashapon.getOriginalDefined())); // 单个球,用户所选择的总金额
            //与保底池进行比较
            if (add.compareTo(multiply) >= 0 && multiply.intValue() != 0) { // 说明保底池够
                ids.add(gashapon.getId());
            }
            gashapon.setMaxBigDecimal(multiply);
            maxBigDecimal.add(gashapon);
        }

        // 比较所有的球总价值,取出最小的
        List<Gashapon> collect = maxBigDecimal.stream().filter(m -> m.getMaxBigDecimal().intValue() != 0).collect(Collectors.toList());
        Comparator<Gashapon> contributionSumComparator = (p1, p2) -> Long.compare(p2.getMaxBigDecimal().longValue(), p1.getMaxBigDecimal().longValue());
        Collections.sort(collect, contributionSumComparator);
        Gashapon gashapon = null;
        if (collect.size() > 0) {
            gashapon = collect.get(collect.size() - 1); //选择后最少的蛋蛋
        }
        Long id = -1L;
        // 处理具体的球 随机
        SecureRandom secureRandom = new SecureRandom();
        int status = -1;
        if (ids.size() != 0) { //保底池够
            int index = (secureRandom.nextInt(ids.size()) + 1);
            id = ids.get(index - 1); //随机出来的球
            status = 1;
        } else { // 保底池不够
            if (bool) { //球未全选
                int index = (secureRandom.nextInt(longs1.size()) + 1);
                id = longs1.get(index - 1); //随机出来的球
                status = 0;
            } else {
                id = gashapon.getId();
                status = 2;
                // 处理保底池
            }
        }
        redisTemplate.opsForValue().set("GASHAPON_ID", id.toString());
        Gashaponrecord gashaponrecord = new Gashaponrecord();
        gashaponrecord.setBatchNum(snowBatchNum);
        gashaponrecord.setLuckGashapon(id);
        gashaponrecordMapper.updateGashaponrecords(gashaponrecord);
        CountDownLatch countDownLatch = new CountDownLatch(userIds.size());
        // 开奖 异步
        for (String aLong : userIds) {
//            new Thread(new GameThread(redisTemplate, gashaponrecordMapper, Long.parseLong(aLong), gashapons, snowBatchNum, id, status, localToken, orderService, gashaponMapper, countDownLatch, globalGuaranteeMapper)).start();
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal bigDecimal1 = e();
        int i = globalGuaranteeMapper.updateGlobalAdd(bigDecimal1);
        return registrar;
    }

    @Override
    public int clearRedisGameInformation() {
        return 0;
    }

    /**
     * 用户查询中奖信息，中奖信息由用户倒计时还剩4秒的时候调用这个接口查询自己的中奖情况
     *
     * @param userId
     * @return
     */
    @Override
    public GashaponVO selectGameResult(Long userId) {
        GashaponVO gashaponVO = new GashaponVO();
//        Date date = new Date();
//        String format = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(date);
        try {
            String temp = snowBatchNum;
            Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(userId, temp);
            // 判断当前用户是否参与过游戏，为null表示没参与
            if (gashaponrecord == null) {
                // 返回别人的中奖信息，主要是中奖的扭蛋
                List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(temp);
                for (Gashaponrecord record : gashaponrecords) {
                    gashaponVO.setLuckGashapon(record.getLuckGashapon());
                    Gashapon gashapon = gashaponMapper.selectGashaponById(record.getLuckGashapon());
                    gashaponVO.setPic(gashapon.getPic());
                    break;
                }
                return gashaponVO;
            } else {
                // 当前用户参与过本轮游戏
                gashaponVO.setBonus(gashaponrecord.getPrizeCurrency());
                gashaponVO.setBatchNum(gashaponrecord.getBatchNum());
                gashaponVO.setLuckGashapon(gashaponrecord.getLuckGashapon());
                Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
                gashaponVO.setPic(gashapon.getPic());
                gashaponVO.setCode(gashaponrecord.getWinner() == 1 ? GameConstant.SUCCESS_CODE : GameConstant.LOSE_CODE);
                gashaponVO.setUserId(gashaponrecord.getUserId());
                return gashaponVO;
//            throw new BusinessException("");
            }
        } catch (Exception e) {
            e.printStackTrace();
//            Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(userId, snowBatchNum);
//            orderService.editCoin(gashaponrecord.getUserId(), gashaponrecord.getUserDefined(), 2l, gashaponrecord.getId(), format);
        }
        return gashaponVO;
    }

    @Override
    public String getWhite() {
        return globalGuaranteeMapper.getWhite();
    }

    /**
     * 将球存入redis
     *
     * @param oneGash
     * @return
     */
    @Override
    public int saveGashapon(GashDTO oneGash) {
        redisTemplate.opsForHash().put(PRIZE_POOL + localToken, oneGash.getUserId().toString(), oneGash.getGashaponList());
        redisTemplate.expire(PRIZE_POOL + localToken, 2, TimeUnit.MINUTES);
//        String s = HttpUtil.httpGet("http://localhost:8079/treasurebox/gashapon/countdown");
//        JSONObject parse = JSONObject.parseObject(s);
//        Integer data = parse.getInteger("data");
//        if(data.intValue()<=11){
//            putInRedisBylist(oneGash.getUserId());
//        }
        return 1;
    }

    private void getBack(Gashaponrecord gashaponrecord, String format, String msg) {
        log.error("报错，酷币回滚：{}", msg);
        Long temp = -1l;
        if (gashaponrecord == null || temp.equals(gashaponrecord.getLuckGashapon())) {
            List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
            GlobalGuarantee globalGuarantee = globalGuaranteeMapper.selectGlobalGuaranteeById(null);
            for (Gashaponrecord record : gashaponrecords) {
                globalGuarantee.setGuaranteeMoney(globalGuarantee.getGuaranteeMoney().subtract(record.getUserDefined()));
                globalGuaranteeMapper.updateGlobalGuarantee(globalGuarantee);
//                orderService.editCoin(record.getUserId(), record.getUserDefined(), 2l, record.getId(), format);
            }
            throw new BusinessException("网络异常，本轮游戏终止，已扣酷币原路返回");
        }
    }

    //    /**
//     * 参与游戏的单个玩家扣款
//     *
//     * @param dto：玩家单轮游戏信息 userId：用户id
//     *                     gashapon：用户所选扭蛋集合
//     *                     roomId：房间id
//     */
    private void deductionOneCoin(GashDTO dto, Gashaponrecord gashaponrecord) {
        int i = checkoutOneRabbitCoin(dto);
        if (i == 0) {
            Date date = new Date();
            String format = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(date);
//            orderService.editCoin(dto.getUserId(), dto.getGashapon().getUserDefined(), 1l, gashaponrecord.getId(), format);
        } else {
            throw new DrawException(DrawExceptionCode.THE_NETWORK_IS_BUSY_PLEASE_TRY_AGAIN_LATER);
        }
    }

    //
//    /**
//     * 单个玩家单轮游戏资格校验
//     *
//     * @param dto：玩家单轮游戏信息 userId：用户id
//     *                     gashapon：用户所选扭蛋集合
//     *                     roomId：房间id
//     * @return
//     */
    private int checkoutOneRabbitCoin(GashDTO dto) {
        Gashapon gashapon = dto.getGashapon();
        BigDecimal coin = orderService.findCoin(dto.getUserId());
        if (coin == null) {
            throw new DrawException(DrawExceptionCode.ACCOUNT_EXCEPTION);
        }
        if (coin.compareTo(gashapon.getUserDefined()) < 0.00) {
            throw new DrawException(DrawExceptionCode.COOL_COIN_NOT_SUFFICIENT_FUNDS);
        }
        return 0;
    }
}
