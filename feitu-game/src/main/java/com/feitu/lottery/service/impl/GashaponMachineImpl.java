package com.feitu.lottery.service.impl;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.feitu.lottery.constant.GameConstant;
import com.feitu.lottery.domain.*;
import com.feitu.lottery.mapper.GashaponMapper;
import com.feitu.lottery.mapper.GashaponrecordMapper;
import com.feitu.lottery.mapper.GlobalGuaranteeMapper;
import com.feitu.lottery.service.IGashaponMachine;
import com.feitu.lottery.util.HttpUtil;
import com.feitu.lottery.util.SnowflakeIdGenerator;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

import static com.feitu.lottery.constant.GameConstant.*;

/**
 * 扭蛋机
 */
@Service
public class GashaponMachineImpl implements IGashaponMachine {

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
    //当前redis中的ip

    private static int localToken = 0;
    private static Long qiuId = 0L;
    private static boolean bool1 = false;
    private static boolean bool2 = false;
    private static boolean bool3 = false;


    @Scheduled(cron = "* * * * * *")
    public void statrtTask() {
        int remainingTimeInSeconds = 0;
        try {
            ValueOperations valueOperations = redisTemplate.opsForValue();
            Object id = valueOperations.get(TOKEN_ID);
            // 判断redis中是否存有令牌
            if (!redisTemplate.hasKey(TOKEN)) {
                redisTemplate.delete(PRIZE_POOL);
//                redisTemplate.opsForValue().deleteObject(GameConstant.PRIZE_POOL);
                System.out.println("当前服务获取到令牌");
                if (Objects.isNull(id)) {
                    valueOperations.set(TOKEN_ID, 1);
                    localToken = 1;
                } else {
                    localToken = valueOperations.increment(TOKEN_ID, 1).intValue();
                    System.out.println("当前服务获取到令牌参数:" + localToken);
                    if (localToken > 100) {
                        valueOperations.set(TOKEN_ID, 1);
                        localToken = 1;
                    }
                }
                valueOperations.set(TOKEN, localToken, 61L, TimeUnit.SECONDS);
                snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
                valueOperations.set("snowBatchNum", snowflakeIdGenerator);
            } else {
                System.out.println("当前令牌");
                remainingTimeInSeconds = redisTemplate.getExpire(TOKEN).intValue();
                // 判断当前服务器是否拥有令牌
                int nowToken = (int) valueOperations.get(TOKEN);
                System.out.println("当前令牌：" + localToken + "redis中的令牌:" + nowToken + "剩余时间:" + remainingTimeInSeconds);
                if (remainingTimeInSeconds <= 1) {
                    valueOperations.set(TOKEN, localToken, 61L, TimeUnit.SECONDS);
                }
                Set<String> keys = redisTemplate.opsForHash().keys(PRIZE_POOL + localToken);
                if (localToken == nowToken) {
                    if (remainingTimeInSeconds <= 10 && remainingTimeInSeconds > 6 && !bool1) {
//                        Set<String> keys = redisTemplate.opsForHash().keys(PRIZE_POOL + localToken);
                        for (String key : keys) {
                            new Thread(new GameHttpThread(key,0)).start();
                        }
                        bool1 = true;
                    }
                    if (remainingTimeInSeconds <= 6 && !bool2) {
//                            log.info("开始游戏：{}", remainingTimeInSeconds);
                        openGashaponGame();
                        bool2 = true;
                    }
                    if (remainingTimeInSeconds <= 2 && !bool3) {
                        bool3 = true;
                        for (String key : keys) {
                            new Thread(new GameHttpThread(key,1)).start();
                        }
                    }
                    if (remainingTimeInSeconds <= 1) {
                        bool1 = false;
                        bool2 = false;
                        bool3 = false;
                        restartCountdown();
                    }
                } else {
                    localToken = (int) valueOperations.get(TOKEN);
                    snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
                    valueOperations.set("snowBatchNum", snowflakeIdGenerator);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    class GameHttpThread implements Runnable {

        private String userId;
        private int status;

        public GameHttpThread(String userId,int status) {
            this.userId = userId;
            this.status = status;
        }

        @Override
        public void run() {
            if(status == 0){
                System.out.println(userId);
//                String url = "http://127.0.0.1:8080/treasurebox/gashapon/putInRedisBylist/" + userId;
                String url = "http://8.137.96.82:8080/treasurebox/gashapon/putInRedisBylist/" + userId;
                String s = HttpUtil.httpPost(url);
                System.out.println(s);
            }else if(status ==1){
//                String url = "http://127.0.0.1:8080/treasurebox/gashapon/isOpen/" + userId;
                String url = "http://8.137.96.82:8080/treasurebox/gashapon/isOpen/" + userId;
                String s = HttpUtil.httpGet(url);
                System.out.println(s);
            }
        }
    }
//    @Override
//    public void run() {
//        if(status == 0){
//            System.out.println(userId);
//            String url = "http://43.139.127.57:8080/treasurebox/gashapon/putInRedisBylist/" + userId;
//            String s = HttpUtil.httpPost(url);
//            System.out.println(s);
//        }else if(status ==1){
//            String url = "http://43.139.127.57:8080/treasurebox/gashapon/isOpen/" + userId;
//            String s = HttpUtil.httpGet(url);
//            System.out.println(s);
//        }
//    }
//}

    private void restartCountdown() {
        redisTemplate.delete(TEMP);
        redisTemplate.delete(TOKEN);
//        redisTemplate.delete("GASHAPON_COST:"+localToken);
//        redisTemplate.delete("user_id");
//        redisTemplate.delete("MINIMUM_GUARANTEE:"+localToken);
    }

    /**
     * 将每种扭蛋的总价格取出来加在一起
     *
     * @return
     */
//    @Override
//    public BigDecimal screenUserPirze() {
//        BigDecimal bigDecimal = new BigDecimal(0.00);
//        bigDecimal = e();
//        Map<Object, Object> entries = redisTemplate.opsForHash().entries("GASHAPON_COST");
//        Iterator<Map.Entry<Object,Object>> iterator = entries.entrySet().iterator();
//        while (iterator.hasNext()){
//            Map.Entry<Object, Object> entry = iterator.next();
//            bigDecimal = bigDecimal.add(BigDecimal.valueOf((Integer) entry.getValue()));
//        }
//        BigDecimal bigDecimal = e();
//        return e();
//    }


    @Data
    private class Gshapon {
        private BigDecimal userDefined;
        private Long gashaponId;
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
        //        private OrderService orderService;
        private GashaponMapper gashaponMapper;
        private CountDownLatch latch;

        public GameThread(RedisTemplate redisTemplate,
                          GashaponrecordMapper gashaponrecordMapper,
                          Long aLong, List<Gashapon> gashapons,
                          String snowBatchNum, Long id, int status,
                          int localToken,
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
            this.gashaponMapper = gashaponMapper;
            this.latch = latch;
            this.globalGuaranteeMapper = globalGuaranteeMapper;
        }

        @Override
        public void run() {
            try {
                List<Gashapon> gashaponList = new ArrayList<>();
                JSONArray jsonArray = (JSONArray) redisTemplate.opsForHash().get(PRIZE_POOL + localToken, aLong.toString());
                for (int i = 0; i < jsonArray.size(); i++) {
                    com.alibaba.fastjson.JSONObject gashaponJson = jsonArray.getJSONObject(i);
                    Gashapon gashapon = Gashapon.fromJson(JSONObject.from(gashaponJson));
                    gashaponList.add(gashapon);
                }
                gashaponList = gashaponList.stream()
                        .filter(g -> g.getUserDefined().longValue() != 0)
                        .collect(Collectors.toList());
                // 处理保底，去掉中奖球，其他球95
                BigDecimal bigDecimal1 = null;
                BigDecimal zhong = null;
                int winner = -1;
                Date date = new Date();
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
                        //加钱
//                        orderService.editCoin(aLong, zhong, 2L, gashaponrecord.getId(), format);
                        globalGuaranteeMapper.updateGlobal(zhong.toString()); //中奖，减保底池
                        gashaponrecord.setPrizeCurrency(zhong);
                        flag = true;
                    } else {
//                        BigDecimal multiply = gashapon2.getUserDefined().multiply(new BigDecimal(0.95));
//                        bigDecimal1 =e(multiply);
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
//                bigDecimal1 = e(bigDecimal1);
//                redisTemplate.opsForValue().set("MINIMUM_GUARANTEE", bigDecimal1); // 一个用户的保底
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
            gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
            qiuId = gashaponrecord.getId();
            redisTemplate.opsForValue().set("GASHAPON_ID", gashapon.getId().toString());
            return registrar;
        }
        BigDecimal bigDecimal = e(); // 所有用户的
        GlobalGuarantee globalGuarantee = globalGuaranteeMapper.selectGlobalGuaranteeById(null);  // 保底池总金额,不包含本轮
        System.out.println("概论游戏的总酷币:" + globalGuarantee);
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
//            add = add.add(gashaponBigDecimal);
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
            new Thread(new GameThread(redisTemplate, gashaponrecordMapper, Long.parseLong(aLong), gashapons, snowBatchNum, id, status, localToken, gashaponMapper, countDownLatch, globalGuaranteeMapper)).start();
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//        BigDecimal bigDecimal1 = e();
        bigDecimal = bigDecimal.multiply(new BigDecimal(0.95));
        int i = globalGuaranteeMapper.updateGlobalAdd(bigDecimal);
        return registrar;
    }

    @Override
    public Map<String, Object> getToken() {
        Map<String, Object> stringObjectHashMap = new HashMap<>();
        stringObjectHashMap.put("localToken", localToken);
        stringObjectHashMap.put("snowBatchNum", snowBatchNum);
        return stringObjectHashMap;
    }

    @Override
    public int countdown() {
        return redisTemplate.getExpire(TOKEN).intValue();
    }


}
