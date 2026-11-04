package com.feitu.operate.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.feitu.common.utils.RoomNumberUtils;
import com.feitu.money.utils.DateTimeUtil;
import com.feitu.operate.domain.RoomDailyData;
import com.feitu.operate.domain.RoomRewards;
import com.feitu.operate.mapper.DailyTimeMapper;
import com.feitu.operate.service.DailyTimeService;

import org.codehaus.jettison.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.*;

import org.json.JSONObject;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DailyTimeServiceImpl implements DailyTimeService {
    @Autowired
    private DailyTimeMapper dailyTimeMapper;
    @Autowired
    private RoomNumberUtils roomNumberUtils;

    @Override
    public int createDailyRoomData() {
        Map<String, String> map = DateTimeUtil.getYesterday();
        String startTime = map.get("startTime");
        String endTime = map.get("endTime");
        List<RoomDailyData> timeList = dailyTimeMapper.findTotalTime(startTime, endTime);
        List<RoomDailyData> revenueList = dailyTimeMapper.findTotalFunds(startTime, endTime);
        List<RoomDailyData> result = mergeRoomData(timeList, revenueList, DateTimeUtil.getYesterdaysDateFormatted());
        //每日统计房间累计人数
        roomNumber(result);
        int i = 0;

        if (ObjectUtil.isNotEmpty(result)) {
            i = dailyTimeMapper.addRoomDailyDataList(result);
        }
        return i;
    }

    /**
     * @param result 数据集合
     * @Date 2024/2/18 10:41
     * @Author Predator
     * @Description 每日统计房间累计人数
     **/
    private void roomNumber(List<RoomDailyData> result) {
        for (RoomDailyData roomDailyData : result) {
            //从redis中拿取房间人数并重新统计
            Long num = roomNumberUtils.cleanUp(roomDailyData.getRoomId());
            roomDailyData.setNumberPeople(num);
        }
    }

    public static List<RoomDailyData> mergeRoomData(List<RoomDailyData> totalTimeList, List<RoomDailyData> totalFundsList, String date) {
        Map<Map<Long, Long>, RoomDailyData> mergedData = new HashMap<>();

        for (RoomDailyData data : totalTimeList) {
            Map<Long, Long> key = new HashMap<>();
            key.put(data.getRoomId(), data.getGuildId());

            RoomDailyData newData = new RoomDailyData(null, data.getRoomId(), data.getGuildId(), data.getTotalSeconds(),
                    BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, date, 0L);
            mergedData.put(key, newData);
        }

        for (RoomDailyData data : totalFundsList) {
            Map<Long, Long> key = new HashMap<>();
            key.put(data.getRoomId(), data.getGuildId());
            RoomDailyData existingData = mergedData.get(key);

            if (existingData != null) {
                existingData.setTotalRevenue(data.getTotalRevenue());
                existingData.setValidRevenue(data.getValidRevenue());
                existingData.setInvalidRevenue(data.getInvalidRevenue());
                existingData.setDate(date); // 设置日期
            } else {
                RoomDailyData newData = new RoomDailyData(null, data.getRoomId(), data.getGuildId(), 0,
                        data.getTotalRevenue(), data.getValidRevenue(), data.getInvalidRevenue(), date, 0L);
                mergedData.put(key, newData);
            }
        }
        return new ArrayList<>(mergedData.values());
    }

    @Override
    @Transactional
    public int createWeeklyRoomRewards() {
        Map<String, String> result = DateTimeUtil.getLastWeekDD();
        String startTime = result.get("startTime");
        String endTime = result.get("endTime");
        //查询一周的所有房间流水
        List<RoomDailyData> roomDailyDataList = dailyTimeMapper.findRoomData(startTime, endTime);

        Map<Map<Long, Long>, RoomRewards> rewardsMap = new HashMap<>();

        //循环遍历 按房间、工会分组数据
        for (RoomDailyData data : roomDailyDataList) {
            Map<Long, Long> key = new HashMap<>();
            key.put(data.getRoomId(), data.getGuildId());
            RoomRewards rewards = rewardsMap.getOrDefault(key,
                    new RoomRewards(data.getRoomId(), data.getGuildId(), null, startTime, endTime, "", BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));

            //计算房间 周期总有效流水
            rewards.setCycleValidRevenue(rewards.getCycleValidRevenue().add(data.getValidRevenue()));

            rewardsMap.put(key, rewards);
        }

        //计算给工会长的返点奖励
        for (RoomRewards rewards : rewardsMap.values()) {
            BigDecimal totalReturnPoint = new BigDecimal("0");
            //周期总有效流水
            BigDecimal cycleValidRevenue = rewards.getCycleValidRevenue();
            if (cycleValidRevenue.compareTo(new BigDecimal("10000")) >= 0) {
                //周期总有效流水  乘2%
                BigDecimal returnPoint = cycleValidRevenue.multiply(new BigDecimal("0.02"));
                totalReturnPoint = totalReturnPoint.add(returnPoint);
            }

            //总计奖励 （只添加2%） 3%判断选择
            BigDecimal bigDecimal = totalReturnPoint.setScale(2, RoundingMode.DOWN);
            //添加总奖励和流水奖励统计
            rewards.setTotalDailyRewards(bigDecimal);
            rewards.setTotalRewards(bigDecimal);

            //计算3%统计奖励
            rewards.setCycleRewards(cycleValidRevenue.multiply(new BigDecimal("0.03")).setScale(2, RoundingMode.DOWN));

            //获取房间使用人userId加入记录
            rewards.setUserId(dailyTimeMapper.findMaster(rewards.getRoomId()));
        }

        List<RoomRewards> finalRewardsList = new ArrayList<>(rewardsMap.values());

        int i = 0;
        //插入房间返点记录表中
        i = dailyTimeMapper.insertRoomRewardsList(finalRewardsList);
        if (i == 0) {
            throw new RuntimeException("周奖励插入异常");
        }
        return i;
    }

    //旧版的
//    @Override
//    @Transactional
//    public int createWeeklyRoomRewards() {
//        Map<String, String> result = DateTimeUtil.getLastWeekDD();
//        String startTime = result.get("startTime");
//        String endTime = result.get("endTime");
//        //查询一周的所有房间流水
//        List<RoomDailyData> roomDailyDataList = dailyTimeMapper.findRoomData(startTime, endTime);
//
//        Map<Map<Long, Long>, RoomRewards> rewardsMap = new HashMap<>();
//
//        //循环遍历 按房间、工会分组数据
//        for (RoomDailyData data : roomDailyDataList) {
//            Map<Long, Long> key = new HashMap<>();
//            key.put(data.getRoomId(), data.getGuildId());
//            RoomRewards rewards = rewardsMap.getOrDefault(key,
//                    new RoomRewards(data.getRoomId(), data.getGuildId(), null, startTime, endTime, "", BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO));
//
//            BigDecimal dailyReward = BigDecimal.ZERO;
//            // 直播时长大于12小时 小于23小时
//            if (data.getTotalSeconds() >= 43200 && data.getTotalSeconds() < 82800) {
//                //乘以比例 1%
//                dailyReward = data.getValidRevenue().multiply(new BigDecimal("0.01"));
//            } else if (data.getTotalSeconds() >= 82800) { //直播时长大于23小时
//                //乘以比例 2%
//                dailyReward = data.getValidRevenue().multiply(new BigDecimal("0.02"));
//            }
//
//            try {
//                updateDailyRewards(rewards, data.getDate(), dailyReward);
//            } catch (JSONException e) {
//                throw new RuntimeException(e);
//            }
//
//            //计算房间 周期总有效流水
//            rewards.setCycleValidRevenue(rewards.getCycleValidRevenue().add(data.getValidRevenue()));
//            //将钱加入 周期日总有效流水奖励
//            rewards.setTotalDailyRewards(rewards.getTotalDailyRewards().add(dailyReward));
//
//            rewardsMap.put(key, rewards);
//        }
//
//        //计算给工会长的返点奖励
//        for (RoomRewards rewards : rewardsMap.values()) {
//            BigDecimal totalReturnPoint = new BigDecimal("0");
//            if (rewards.getCycleValidRevenue().compareTo(new BigDecimal("10000")) >= 0) {
//                //周期总有效流水  乘2%
//                BigDecimal returnPoint = rewards.getCycleValidRevenue().multiply(new BigDecimal("0.02"));
//                totalReturnPoint.add(returnPoint);
//            }
////            //周期总有效流水  乘5%
////            BigDecimal returnPoint = rewards.getCycleValidRevenue().multiply(new BigDecimal("0.05"));
////            //加入返点的钱
//            rewards.setCycleReturnPoint(totalReturnPoint);
//        }
//
//        List<RoomRewards> finalRewardsList = new ArrayList<>(rewardsMap.values());
//        //计算周期内达标奖励和总奖励
//        for (RoomRewards rewards : finalRewardsList) {
//            //周期达标奖励
//            rewards.setCycleRewards(generateCycleRewards(rewards.getCycleValidRevenue()));
//            //总计奖励
//            rewards.setTotalRewards((rewards.getTotalDailyRewards().add(rewards.getCycleReturnPoint()).add(rewards.getCycleRewards())).setScale(2, RoundingMode.DOWN));
//            //获取房间使用人userId加入记录
//            rewards.setUserId(dailyTimeMapper.findMaster(rewards.getRoomId()));
//        }
//        int i = 0;
//        //插入房间返点记录表中
//        i = dailyTimeMapper.insertRoomRewardsList(finalRewardsList);
//        if (i == 0) {
//            throw new RuntimeException("周奖励插入异常");
//        }
//        return i;
//    }

    @Override
    public List<RoomDailyData> findRoomDataInApp(Long guildId, String startTime, String endTime) {
        return dailyTimeMapper.findRoomDataInApp(guildId, startTime, endTime);
    }

    @Override
    public List<RoomDailyData> findToday(Long guildId, String startTime, String endTime) {
        List<RoomDailyData> timeList = dailyTimeMapper.findTotalTimeByGuildId(guildId, startTime, endTime);
        List<RoomDailyData> revenueList = dailyTimeMapper.findTotalFundsByGuildId(guildId, startTime, endTime);
        List<RoomDailyData> result = mergeRoomData(timeList, revenueList, DateTimeUtil.getYesterdaysDateFormatted());
        return result;
    }

    @Override
    public List<RoomDailyData> findRoomDataInAppByUser(Long userId, String startTime, String endTime) {
        return dailyTimeMapper.findRoomDataInAppByUser(userId, startTime, endTime);
    }

    @Override
    public List<RoomDailyData> findTodayByUser(Long userId, String startTime, String endTime) {
        List<RoomDailyData> timeList = dailyTimeMapper.findTotalTimeByUser(userId, startTime, endTime);
        List<RoomDailyData> revenueList = dailyTimeMapper.findTotalFundsByUser(userId, startTime, endTime);
        List<RoomDailyData> result = mergeRoomData(timeList, revenueList, DateTimeUtil.getTodayDateFormatted());
        return result;
    }

    @Override
    @Transactional
    public int temporarily() {
        int m = 0;
        dailyTimeMapper.deleteTemporarily();
        Map<String, String> today = DateTimeUtil.getTodayStartEnd();
        String todayStartTime = today.get("startTime");//0点
        String todayEndTime = today.get("endTime");//当前
        List<RoomDailyData> list = dailyTimeMapper.findTemporarilyRoomData(todayStartTime, todayEndTime);
        if (ObjectUtil.isNotEmpty(list)) {
            String outputDateString = null;
            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
                Date date = inputFormat.parse(todayStartTime);
                outputDateString = outputFormat.format(date);
            } catch (Exception e) {
                e.printStackTrace();
            }
            for (RoomDailyData roomDailyData : list) {
                //实时添加累计人数
                Long num = roomNumberUtils.getSize(roomDailyData.getRoomId());
                roomDailyData.setNumberPeople(num);
                //添加格式化时间
                roomDailyData.setDate(outputDateString);
            }
            m = dailyTimeMapper.addTemporarilyRoomDate(list);
        } else {
            m = 1;
        }
        if (m == 0) {
            throw new RuntimeException("临时房间数据更新异常");
        }
        return 1;
    }

    /**
     * @param guildId 工会数据
     * @return java.util.List<com.feitu.operate.domain.RoomDailyData>
     * @Date 2024/2/29 14:40
     * @Author Predator
     * @Description 根据工会id查询工会厅数据
     **/
    @Override
    public List<RoomDailyData> findRoomDataInAppByGuildId(Long guildId) {
        return dailyTimeMapper.findRoomDataInAppByGuildId(guildId);
    }


    public void updateDailyRewards(RoomRewards rewards, String date, BigDecimal dailyReward) throws JSONException {
        // 解析现有的日时长达标奖励数据
        JSONObject dailyRewardsJson;
        if (rewards.getDailyRewards() != null && !rewards.getDailyRewards().isEmpty()) {
            dailyRewardsJson = new JSONObject(rewards.getDailyRewards());
        } else {
            dailyRewardsJson = new JSONObject();
        }

        // 更新对应日期的奖励
        // 如果已经有这一天的记录，将新的奖励加上
        BigDecimal existingReward = dailyRewardsJson.has(date)
                ? new BigDecimal(dailyRewardsJson.getString(date))
                : BigDecimal.ZERO;
        BigDecimal updatedReward = existingReward.add(dailyReward);

        // 只有在奖励大于0时才更新
        if (updatedReward.compareTo(BigDecimal.ZERO) > 0) {
            dailyRewardsJson.put(date, updatedReward.toString());
        }

        // 将更新后的JSON对象转换回字符串，并设置回rewards对象
        rewards.setDailyRewards(dailyRewardsJson.toString());
    }

    /**
     * @param inputValue 周期内总有效流水
     * @return java.math.BigDecimal
     * @Date 2024/2/19 15:08
     * @Author Predator
     * @Description 计算周期内达标奖励
     **/
    public BigDecimal generateCycleRewards(BigDecimal inputValue) {
        // 定义各个阈值和相应的返回值
        BigDecimal threshold1 = new BigDecimal("200000");
        BigDecimal threshold2 = new BigDecimal("300000");
        BigDecimal threshold3 = new BigDecimal("500000");
        BigDecimal threshold4 = new BigDecimal("700000");
        BigDecimal threshold5 = new BigDecimal("1000000");
        BigDecimal threshold6 = new BigDecimal("2000000");
        BigDecimal threshold7 = new BigDecimal("5000000");
        BigDecimal threshold8 = new BigDecimal("10000000");

        if (inputValue.compareTo(threshold8) >= 0) {
            return inputValue.multiply(new BigDecimal("0.05"));
        } else if (inputValue.compareTo(threshold7) >= 0 && inputValue.compareTo(threshold8) < 0) {
            return new BigDecimal("200000");
        } else if (inputValue.compareTo(threshold6) >= 0 && inputValue.compareTo(threshold7) < 0) {
            return new BigDecimal("76000");
        } else if (inputValue.compareTo(threshold5) >= 0 && inputValue.compareTo(threshold6) < 0) {
            return new BigDecimal("35000");
        } else if (inputValue.compareTo(threshold4) >= 0 && inputValue.compareTo(threshold5) < 0) {
            return new BigDecimal("21000");
        } else if (inputValue.compareTo(threshold3) >= 0 && inputValue.compareTo(threshold4) < 0) {
            return new BigDecimal("12500");
        } else if (inputValue.compareTo(threshold2) >= 0 && inputValue.compareTo(threshold3) < 0) {
            return new BigDecimal("6000");
        } else if (inputValue.compareTo(threshold1) >= 0 && inputValue.compareTo(threshold2) < 0) {
            return new BigDecimal("4000");
        } else {
            return BigDecimal.ZERO;
        }
    }
}
