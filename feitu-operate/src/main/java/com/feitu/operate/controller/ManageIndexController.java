package com.feitu.operate.controller;

import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.utils.DateTimeUtil;
import com.feitu.operate.mapper.IndexMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PreDestroy;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.*;

@Slf4j
@RestController
@RequestMapping("/index")
public class ManageIndexController {
    @Autowired
    private IndexMapper indexMapper;
    private ExecutorService executorService = Executors.newFixedThreadPool(100);

    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/3/9 11:32
     * @Author Predator
     * @Description 主页数据请求
     **/
    @PostMapping("/data")
    public AjaxResult data() {
        Long userId = SecurityUtils.getUserId();
        //查询后台登录权限
        Long role = indexMapper.findRole(userId);

        //1超级管理员   5运营
        if (role != 1L && role != 5L) {
            Map<String, Object> map = new HashMap<>();
            map.put("code", 400);
            map.put("msg", "欢迎访问飞兔管理后台！您没有财务数据访问权限");
            return AjaxResult.success(map);
        }

        //获取 今天 的时间
//        Map<String, String> today = DateTimeUtil.getTodayStartEnd();

        //1 获取今天数据
        Future<Map<String, BigDecimal>> futureFirst = executorService.submit(() -> {
            //获取 今天 的时间
            Map<String, String> today = DateTimeUtil.getTodayStartEnd();
            String startTime = today.get("startTime");
            String endTime = today.get("endTime");

            //查找用户充值总额（排除首冲总计金额（人民币））
            BigDecimal todayRecharge = indexMapper.findRechargeTotal(startTime, endTime);
            //查找用户消费总额
            BigDecimal todayConsume = indexMapper.findConsumeTotal(startTime, endTime);
            //查找用户收益兑换
            BigDecimal todayExchange = indexMapper.todayExchange(startTime, endTime);


            Map<String, BigDecimal> first = new LinkedHashMap<>();
            // 钱乘10
            first.put("todayRecharge", todayRecharge.multiply(new BigDecimal("10")));
            first.put("todayExchange", todayExchange);
            first.put("todayConsume", todayConsume);
            return first;
        });

        //获取 本周 的时间
        Map<String, String> weekEveryDay = DateTimeUtil.getWeekEveryDayStartEndTimes();
        //2 获取本周的消费和充值
        Future<List<Map<String, BigDecimal>>> futureSecond = executorService.submit(new Callable<List<Map<String, BigDecimal>>>() {
            public List<Map<String, BigDecimal>> call() throws Exception {
                Map<String, BigDecimal> monday = new LinkedHashMap<>();
                monday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("mondayStartTime"), weekEveryDay.get("mondayEndTime")).multiply(new BigDecimal("10")));
                monday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("mondayStartTime"), weekEveryDay.get("mondayEndTime")));
                Map<String, BigDecimal> tuesday = new LinkedHashMap<>();
                tuesday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("tuesdayStartTime"), weekEveryDay.get("tuesdayEndTime")).multiply(new BigDecimal("10")));
                tuesday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("tuesdayStartTime"), weekEveryDay.get("tuesdayEndTime")));
                Map<String, BigDecimal> wednesday = new LinkedHashMap<>();
                wednesday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("wednesdayStartTime"), weekEveryDay.get("wednesdayEndTime")).multiply(new BigDecimal("10")));
                wednesday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("wednesdayStartTime"), weekEveryDay.get("wednesdayEndTime")));
                Map<String, BigDecimal> thursday = new LinkedHashMap<>();
                thursday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("thursdayStartTime"), weekEveryDay.get("thursdayEndTime")).multiply(new BigDecimal("10")));
                thursday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("thursdayStartTime"), weekEveryDay.get("thursdayEndTime")));
                Map<String, BigDecimal> friday = new LinkedHashMap<>();
                friday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("fridayStartTime"), weekEveryDay.get("fridayEndTime")).multiply(new BigDecimal("10")));
                friday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("fridayStartTime"), weekEveryDay.get("fridayEndTime")));
                Map<String, BigDecimal> saturday = new LinkedHashMap<>();
                saturday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("saturdayStartTime"), weekEveryDay.get("saturdayEndTime")).multiply(new BigDecimal("10")));
                saturday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("saturdayStartTime"), weekEveryDay.get("saturdayEndTime")));
                Map<String, BigDecimal> sunday = new LinkedHashMap<>();
                sunday.put("recharge", indexMapper.findRechargeTotal(weekEveryDay.get("sundayStartTime"), weekEveryDay.get("sundayEndTime")).multiply(new BigDecimal("10")));
                sunday.put("consume", indexMapper.findConsumeTotal(weekEveryDay.get("sundayStartTime"), weekEveryDay.get("sundayEndTime")));
                List<Map<String, BigDecimal>> second = new ArrayList<>();
                second.add(monday);
                second.add(tuesday);
                second.add(wednesday);
                second.add(thursday);
                second.add(friday);
                second.add(saturday);
                second.add(sunday);
                return second;
            }
        });
        //3
        Future<List<Map<String, Integer>>> futureThird = executorService.submit(new Callable<List<Map<String, Integer>>>() {
            public List<Map<String, Integer>> call() throws Exception {
                List<Map<String, Integer>> third = new ArrayList<>();
                Map<String, Integer> mondayUser = new LinkedHashMap<>();
                mondayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("mondayStartTime"), weekEveryDay.get("mondayEndTime")));
                mondayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("mondayStartTime"), weekEveryDay.get("mondayEndTime")));
                Map<String, Integer> tuesdayUser = new LinkedHashMap<>();
                tuesdayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("tuesdayStartTime"), weekEveryDay.get("tuesdayEndTime")));
                tuesdayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("tuesdayStartTime"), weekEveryDay.get("tuesdayEndTime")));
                Map<String, Integer> wednesdayUser = new LinkedHashMap<>();
                wednesdayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("wednesdayStartTime"), weekEveryDay.get("wednesdayEndTime")));
                wednesdayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("wednesdayStartTime"), weekEveryDay.get("wednesdayEndTime")));
                Map<String, Integer> thursdayUser = new LinkedHashMap<>();
                thursdayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("thursdayStartTime"), weekEveryDay.get("thursdayEndTime")));
                thursdayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("thursdayStartTime"), weekEveryDay.get("thursdayEndTime")));
                Map<String, Integer> fridayUser = new LinkedHashMap<>();
                fridayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("fridayStartTime"), weekEveryDay.get("fridayEndTime")));
                fridayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("fridayStartTime"), weekEveryDay.get("fridayEndTime")));
                Map<String, Integer> saturdayUser = new LinkedHashMap<>();
                saturdayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("saturdayStartTime"), weekEveryDay.get("saturdayEndTime")));
                saturdayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("saturdayStartTime"), weekEveryDay.get("saturdayEndTime")));
                Map<String, Integer> sundayUser = new LinkedHashMap<>();
                sundayUser.put("registerNum", indexMapper.findRegister(weekEveryDay.get("sundayStartTime"), weekEveryDay.get("sundayEndTime")));
                sundayUser.put("userNum", indexMapper.findUser(weekEveryDay.get("sundayStartTime"), weekEveryDay.get("sundayEndTime")));
                third.add(mondayUser);
                third.add(tuesdayUser);
                third.add(wednesdayUser);
                third.add(thursdayUser);
                third.add(fridayUser);
                third.add(saturdayUser);
                third.add(sundayUser);
                return third;
            }
        });
        //4
        Future<List<Map<String, BigDecimal>>> futureFourth = executorService.submit(new Callable<List<Map<String, BigDecimal>>>() {
            public List<Map<String, BigDecimal>> call() throws Exception {
                List<Map<String, String>> monthEverydayStartEnd = DateTimeUtil.getMonthEverydayStartEndTimes();
                List<Map<String, BigDecimal>> fourth = new ArrayList<>();
                for (Map<String, String> day : monthEverydayStartEnd) {
                    BigDecimal dayTodayRecharge = indexMapper.findRechargeTotal(day.get("startTime"), day.get("endTime"));
                    BigDecimal dayTodayConsume = indexMapper.findConsumeTotal(day.get("startTime"), day.get("endTime"));
                    Map<String, BigDecimal> dayMap = new LinkedHashMap<>();
                    dayMap.put("recharge", dayTodayRecharge.multiply(new BigDecimal("10")));
                    dayMap.put("consume", dayTodayConsume);
                    fourth.add(dayMap);
                }
                return fourth;
            }
        });


        try {
            Map<String, BigDecimal> first = futureFirst.get();
            List<Map<String, BigDecimal>> second = futureSecond.get();
            List<Map<String, Integer>> third = futureThird.get();
            List<Map<String, BigDecimal>> fourth = futureFourth.get();

            Map<String, Object> map = new LinkedHashMap<>();
            map.put("first", first);
            map.put("second", second);
            map.put("third", third);
            map.put("fourth", fourth);
            map.put("code", 200);
            return AjaxResult.success(map);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    @PreDestroy
    public void destroy() {
        executorService.shutdown(); // 关闭线程池
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException ex) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
