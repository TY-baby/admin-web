package com.feitu.operate.controller;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.unit.DataUnit;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.utils.DateTimeUtil;
import com.feitu.operate.domain.AnchorStatistics;
import com.feitu.operate.domain.BroadcastDuration;
import com.feitu.operate.domain.RoomDailyData;
import com.feitu.operate.domain.RoomNum;
import com.feitu.operate.mapper.DailyTimeMapper;
import com.feitu.operate.service.DailyTimeService;
import com.feitu.operate.service.IBroadcastDurationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@RestController
@RequestMapping("/Room")
@Api(tags = "查询房间")
public class DailyTimeController {
    @Autowired
    private DailyTimeService dailyTimeService;
    @Autowired
    private DailyTimeMapper dailyTimeMapper;

    @Autowired
    private IBroadcastDurationService broadcastDurationService;

    @Autowired
    private IBroadcastMemberService iBroadcastMemberService;

    @Autowired
    private IBroadcastGuildService iBroadcastGuildService;

    @Autowired
    private IBroadcastRoomService iBroadcastRoomService;


    /**
     * @return com.feitu.common.core.domain.AjaxResult
     * @Date 2024/2/28 11:11
     * @Author Predator
     * @Description 判定是否是工会长或者公会成员
     **/
    @GetMapping("/hallDataType")
    public AjaxResult hallDataType() {
        Long userId = SecurityUtils.getUserId();
        //判断用户是否加入公会
        if (ObjectUtil.isEmpty(iBroadcastMemberService.checkByUserId(userId))) {
            return AjaxResult.error("用户没有加入公会！");
        }
        //公会成员返回0
        Object object = 0;
        //查询是否是公会长数据
        if (ObjectUtil.isNotEmpty(iBroadcastGuildService.checkbyUserId(userId))) {
            //公会长返回1
            object = 1;
        }

        return AjaxResult.success(object);
    }

    /**
     * 根据开始时间和结束时间查询房间数据
     *
     * @return Ajax结果
     */
    @ApiOperation(value = "查询房间数据", notes = "根据开始时间和结束时间查询房间数据")
    @PostMapping("/guild/findRoomDataInApp")
    public AjaxResult findRoomDataInApp() {
        Long userId;
        userId = SecurityUtils.getUserId();

        //构建工会长查询条件
        BroadcastMember broadcastMember = iBroadcastMemberService.checkByUserId(userId);
        Long guildId = null;
        if (ObjectUtil.isNotEmpty(broadcastMember)) {
            guildId = broadcastMember.getGuildId();
        }

        // 如果结束日期在当前日期之前
        List<RoomDailyData> list = dailyTimeService.findRoomDataInAppByGuildId(guildId);
        BigDecimal total = BigDecimal.ZERO; //总流水
        BigDecimal totalValid = BigDecimal.ZERO; //总有效流水
        BigDecimal totalInValid = BigDecimal.ZERO; //总无效流水

        BigDecimal totalToday = BigDecimal.ZERO; //当天
        BigDecimal totalYesterday = BigDecimal.ZERO; //昨天
        BigDecimal totalWeek = BigDecimal.ZERO; //本周


        //获取当天时间
        LocalDate now = LocalDate.now();
        LocalDate yesterday = now.plusDays(-1);
        //获取本周的周一
        LocalDate monday = now.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        //获取本周的周日
        LocalDate sunday = now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));

        for (RoomDailyData roomDailyData : list) {
            String date = roomDailyData.getDate();
            LocalDate parse = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            //计算当天
            if (now.isEqual(parse)) {
                totalToday = totalToday.add(roomDailyData.getTotalRevenue());
            }
            //计算昨天
            if (yesterday.isEqual(parse)) {
                totalYesterday = totalYesterday.add(roomDailyData.getTotalRevenue());
            }
            //计算当月
            if (parse.isAfter(monday) && parse.isBefore(sunday)) {
                totalWeek = totalWeek.add(roomDailyData.getTotalRevenue());
            }

            total = total.add(roomDailyData.getTotalRevenue());
            totalValid = totalValid.add(roomDailyData.getValidRevenue());
            totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
        }

        Map<String, Object> map = new HashMap<>();
        map.put("total", total); //总流水
        map.put("totalValid", totalValid); //有效流水
        map.put("totalInValid", totalInValid); //无效流水

        map.put("totalToday", totalToday); //当天
        map.put("totalYesterday", totalYesterday); //昨日
        map.put("totalWeek", totalWeek); //本周

        map.put("roomList", iBroadcastRoomService.list(
                new LambdaQueryWrapper<BroadcastRoom>()
                        .eq(BroadcastRoom::getGuildId, guildId)
                        .eq(BroadcastRoom::getRoomType, 1) //厅播
                        .eq(BroadcastRoom::getRoomInspect, 1))); //审核通过的厅

        return AjaxResult.success(map);
    }

//    /**
//     * 根据开始时间和结束时间查询房间数据
//     *
//     * @return Ajax结果
//     */
//    @ApiOperation(value = "查询房间数据", notes = "根据开始时间和结束时间查询房间数据")
//    @PostMapping("/guild/findRoomDataInApp/{userId}")
//    public AjaxResult findRoomDataInApp(@PathVariable("userId") Long userId) {
//        //判断是否自己
//        if (ObjectUtil.isEmpty(userId)) {
//            userId = SecurityUtils.getUserId();
//        }
//
//        // 如果结束日期在当前日期之前
//        BigDecimal total = BigDecimal.ZERO; //总流水
//        BigDecimal totalValid = BigDecimal.ZERO; //总有效流水
//        BigDecimal totalInValid = BigDecimal.ZERO; //总无效流水
//
//        List<RoomDailyData> list = dailyTimeService.findRoomDataInAppByUser(userId, null, null);
//
//        for (RoomDailyData roomDailyData : list) {
//            total = total.add(roomDailyData.getTotalRevenue());
//            totalValid = totalValid.add(roomDailyData.getValidRevenue());
//            totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
//        }
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("total", total);
//        map.put("totalValid", totalValid);
//        map.put("totalInValid", totalInValid);
//        List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), null, null);
//        map.put("anchorStatistics", anchorStatistics);
//
//        return AjaxResult.success(map);
//    }

    /**
     * 根据开始时间和结束时间查询房间数据
     *
     * @return Ajax结果
     */
    @ApiOperation(value = "查询房间数据", notes = "根据开始时间和结束时间查询房间数据")
    @GetMapping("/guild/findRoomDataInApp/room")
    public AjaxResult findRoomDataInApp(Long userId,
                                        @ApiParam(value = "开始时间 yyyy-MM-dd", required = false, example = "2023-12-01")
                                        @RequestParam(required = false) String startTime,

                                        @ApiParam(value = "结束时间 yyyy-MM-dd", required = false, example = "2023-12-31")
                                        @RequestParam(required = false) String endTime) {
        //判断是否自己
        if (ObjectUtil.isEmpty(userId)) {
            userId = SecurityUtils.getUserId();
        }

        //判断时间
        if (!DateTimeUtil.isValidDateRange(startTime, endTime)) {
            throw new BaseException("请选择时间！");
        }

        // 如果结束日期在当前日期之前
        BigDecimal total = BigDecimal.ZERO; //总流水
        BigDecimal totalValid = BigDecimal.ZERO; //总有效流水
        BigDecimal totalInValid = BigDecimal.ZERO; //总无效流水

        List<RoomDailyData> list = dailyTimeService.findRoomDataInAppByUser(userId, startTime, endTime);

        for (RoomDailyData roomDailyData : list) {
            total = total.add(roomDailyData.getTotalRevenue());
            totalValid = totalValid.add(roomDailyData.getValidRevenue());
            totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
        }

        Map<String, Object> map = new HashMap<>();
        map.put("total", total);
        map.put("totalValid", totalValid);
        map.put("totalInValid", totalInValid);
        List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
        map.put("anchorStatistics", anchorStatistics);

        return AjaxResult.success(map);
    }


    /**
     * 根据开始时间和结束时间查询房间数据
     *
     * @param startTime yyyy-MM-dd格式的开始时间
     * @param endTime   yyyy-MM-dd格式的结束时间
     * @return Ajax结果
     */
    @ApiOperation(value = "查询房间数据", notes = "根据开始时间和结束时间查询房间数据")
    @PostMapping("/findRoomDataInApp")
    public AjaxResult findRoomDataInApp(
            @ApiParam(value = "开始时间 yyyy-MM-dd", required = false, example = "2023-12-01")
            @RequestParam(required = false) String startTime,

            @ApiParam(value = "结束时间 yyyy-MM-dd", required = false, example = "2023-12-31")
            @RequestParam(required = false) String endTime) {
        Long userId;
        userId = SecurityUtils.getUserId();

        if (DateTimeUtil.isValidDateRange(startTime, endTime) && userId != null) {

            //获取今天时间
            String currentDate = DateTimeUtil.getTodayDateFormatted();
            //是范围内的当前日期
            boolean isCurrentDateInRange = false;
            //是当前之前的结束日期
            boolean isEndDateBeforeCurrent = false;
            try {
                //日期比较
                isCurrentDateInRange = currentDate.compareTo(startTime) >= 0 && currentDate.compareTo(endTime) <= 0;
                isEndDateBeforeCurrent = currentDate.compareTo(endTime) > 0;
            } catch (NullPointerException e) {
                startTime = currentDate;
                endTime = currentDate;
            }

            //构建工会长查询条件
            BroadcastMember broadcastMember = iBroadcastMemberService.checkByUserId(userId);
            BroadcastDuration broadcastDuration = new BroadcastDuration();
            if (ObjectUtil.isNotEmpty(broadcastMember)) {
                broadcastDuration.setGuildId(broadcastMember.getGuildId());
            }


            //获取当天的开始结束时间
            Map<String, String> today = DateTimeUtil.getTodayStartEnd();
            String todayStartTime = today.get("startTime");//0点
            String todayEndTime = today.get("endTime");//当前

            if (currentDate.equals(startTime) && currentDate.equals(endTime)) {
                // 如果开始和结束日期都是当前日期
                List<RoomDailyData> list = dailyTimeService.findTodayByUser(userId, todayStartTime, todayEndTime);
                //初始化金钱数据
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }
                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);

                List<RoomNum> roomNums = findNum(list);

                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                result.add(anchorStatistics);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", anchorStatistics);

                broadcastDuration.setStartTime(todayStartTime);
                broadcastDuration.setEndTime(todayEndTime);
                map.put("HallData", broadcastDurationService.selectAppBroadcastDurationList(broadcastDuration));

                return AjaxResult.success(map);
            } else if (isEndDateBeforeCurrent) {
                // 如果结束日期在当前日期之前
                List<RoomDailyData> list = dailyTimeService.findRoomDataInAppByUser(userId, startTime, endTime);
                List<RoomNum> roomNums = findNum(list);
                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                result.add(anchorStatistics);
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }
                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", anchorStatistics);

                broadcastDuration.setStartTime(startTime);
                broadcastDuration.setEndTime(endTime);
                map.put("HallData", broadcastDurationService.selectAppBroadcastDurationList(broadcastDuration));
                return AjaxResult.success(map);
            } else if (isCurrentDateInRange) {
                // 如果当前日期在开始和结束日期范围内
                List<RoomDailyData> todayList = dailyTimeService.findTodayByUser(userId, todayStartTime, todayEndTime);
                List<RoomDailyData> oldList = dailyTimeService.findRoomDataInAppByUser(userId, startTime, LocalDate.parse(endTime).minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                List<RoomDailyData> list = new ArrayList<>(todayList);
                list.addAll(oldList);
                List<RoomNum> roomNums = findNum(list);
                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                result.add(anchorStatistics);
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }

                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", anchorStatistics);

                broadcastDuration.setStartTime(todayStartTime);
                broadcastDuration.setEndTime(todayEndTime);
                map.put("HallData", broadcastDurationService.selectAppBroadcastDurationList(broadcastDuration));
                return AjaxResult.success(map);
            }

            return AjaxResult.error();
        } else {
            return AjaxResult.error("参数错误");
        }
    }

    @ApiOperation(value = "查询房间数据带人", notes = "根据开始时间和结束时间以及人查询房间数据")
    @PostMapping("/findRoomDataInAppUserId")
    public AjaxResult findRoomDataInAppUserId(
            @ApiParam(value = "开始时间 yyyy-MM-dd", required = true, example = "2023-12-01")
            @RequestParam(required = true) String startTime,

            @ApiParam(value = "结束时间 yyyy-MM-dd", required = true, example = "2023-12-31")
            @RequestParam(required = true) String endTime,

            @ApiParam(value = "查询的用户id", required = true, example = "5170")
            @RequestParam(required = true) Long findUserId
    ) {
        Long userId;
        userId = SecurityUtils.getUserId();

        if (DateTimeUtil.isValidDateRange(startTime, endTime) && userId != null) {
            String currentDate = DateTimeUtil.getTodayDateFormatted();
            boolean isCurrentDateInRange = false;
            boolean isEndDateBeforeCurrent = false;
            try {
                isCurrentDateInRange = currentDate.compareTo(startTime) >= 0 && currentDate.compareTo(endTime) <= 0;
                isEndDateBeforeCurrent = currentDate.compareTo(endTime) > 0;
            } catch (NullPointerException e) {
                startTime = currentDate;
                endTime = currentDate;
            }

            Map<String, String> today = DateTimeUtil.getTodayStartEnd();
            String todayStartTime = today.get("startTime");//0点
            String todayEndTime = today.get("endTime");//当前

            if (currentDate.equals(startTime) && currentDate.equals(endTime)) {
                // 如果开始和结束日期都是当前日期
                List<RoomDailyData> list = dailyTimeService.findTodayByUser(userId, todayStartTime, todayEndTime);
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }
                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);

                List<RoomNum> roomNums = findNum(list);

                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                List<AnchorStatistics> userList = new ArrayList<>();
                for (AnchorStatistics anchorStatistics1 : anchorStatistics) {
                    if (findUserId.equals(anchorStatistics1.getAnchorId())) {
                        userList.add(anchorStatistics1);
                    }
                }
                result.add(anchorStatistics);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", userList);
                return AjaxResult.success(map);
            } else if (isEndDateBeforeCurrent) {
                // 如果结束日期在当前日期之前
                List<RoomDailyData> list = dailyTimeService.findRoomDataInAppByUser(userId, startTime, endTime);
                List<RoomNum> roomNums = findNum(list);
                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                List<AnchorStatistics> userList = new ArrayList<>();
                for (AnchorStatistics anchorStatistics1 : anchorStatistics) {
                    if (findUserId.equals(anchorStatistics1.getAnchorId())) {
                        userList.add(anchorStatistics1);
                    }
                }
                result.add(anchorStatistics);
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }
                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", userList);
                return AjaxResult.success(map);
            } else if (isCurrentDateInRange) {
                // 如果当前日期在开始和结束日期范围内
                List<RoomDailyData> todayList = dailyTimeService.findTodayByUser(userId, todayStartTime, todayEndTime);
                List<RoomDailyData> oldList = dailyTimeService.findRoomDataInAppByUser(userId, startTime, LocalDate.parse(endTime).minusDays(1).format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                List<RoomDailyData> list = new ArrayList<>(todayList);
                list.addAll(oldList);
                List<RoomNum> roomNums = findNum(list);
                List<Object> result = new ArrayList<>(list);
                result.add(roomNums);
                List<AnchorStatistics> anchorStatistics = dailyTimeMapper.findUser(dailyTimeMapper.findRoom(userId), startTime, endTime);
                List<AnchorStatistics> userList = new ArrayList<>();
                for (AnchorStatistics anchorStatistics1 : anchorStatistics) {
                    if (findUserId.equals(anchorStatistics1.getAnchorId())) {
                        userList.add(anchorStatistics1);
                    }
                }
                result.add(anchorStatistics);
                BigDecimal total = BigDecimal.ZERO;
                BigDecimal totalValid = BigDecimal.ZERO;
                BigDecimal totalInValid = BigDecimal.ZERO;

                for (RoomDailyData roomDailyData : list) {
                    total = total.add(roomDailyData.getTotalRevenue());
                    totalValid = totalValid.add(roomDailyData.getValidRevenue());
                    totalInValid = totalInValid.add(roomDailyData.getInvalidRevenue());
                }

                Map<String, Object> map = new HashMap<>();
                map.put("total", total);
                map.put("totalValid", totalValid);
                map.put("totalInValid", totalInValid);
                map.put("list", list);
                map.put("roomNums", roomNums);
                map.put("anchorStatistics", userList);
                return AjaxResult.success(map);
            }
            return AjaxResult.error();
        } else {
            return AjaxResult.error("参数错误");
        }
    }

    private List<RoomNum> findNum(List<RoomDailyData> list) {
        List<RoomNum> roomNums = new ArrayList<>();
        for (RoomDailyData roomDailyData : list) {
            RoomNum roomNum = new RoomNum();
            roomNum.setRoomId(roomDailyData.getRoomId());
            roomNum.setTime(roomDailyData.getDate());
            roomNum.setNum(dailyTimeMapper.findNum(roomDailyData.getRoomId(), roomDailyData.getDate()));
            roomNums.add(roomNum);
        }
        return roomNums;
    }
}
