package com.feitu.operate.service.impl;

import com.feitu.operate.domain.room.EffectiveCenter;
import com.feitu.operate.domain.room.EffectiveDays;
import com.feitu.operate.domain.room.NumCenter;
import com.feitu.operate.domain.room.dto.EffectiveCenterByDateDto;
import com.feitu.operate.domain.room.dto.EffectiveCenterDto;
import com.feitu.operate.mapper.DataCenterMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/29 14:39
 * \* Description:
 * \ 数据中心接口
 */
@Service
public class DataCenterService {

    @Autowired
    private DataCenterMapper dataCenterMapper;

    /***
     *	\* @param guildId 公会id
     *	\* @param startTime 开始时间
     *	\* @param endTime 结束时间
     *	\* @return java.util.Map<java.lang.Long,java.lang.Long>
     *  \* @Date 2023/11/30 10:27
     *  \* @Author Predator
     *  \* @Description
     *  \*  查询公会有效时间
     **/
    public Map<Long, Long> EffectiveDays(Long guildId, String startTime, String endTime) {
        Calendar instance = Calendar.getInstance();
        List<EffectiveDays> effectiveDays = dataCenterMapper.EffectiveDays(guildId, startTime, endTime);
        //根据用户id分组
        Map<Long, List<EffectiveDays>> collect = effectiveDays.stream().collect(Collectors.groupingBy(EffectiveDays::getUserId));

        //key 房间id ， 主播活跃天数
        return collect.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> {
            //处理主播活跃天数
            List<EffectiveDays> value = e.getValue();
            IntSummaryStatistics sum = value.stream().map(f -> {
                //只计算天数
                instance.setTime(f.getStartTime());
                int start = instance.get(Calendar.DATE);

                instance.setTime(f.getEndTime());
                int end = instance.get(Calendar.DATE);
                return end - start;
            }).collect(Collectors.summarizingInt(s -> s)); //summarizingInt将天数求和
            return sum.getSum() + 1; //获取和的天数+1
        }));
    }


    /***
     *	\* @param guildId 工会id
     *	\* @param startTime 开始时间
     *	\* @param endTime 结束时间
     *	\* @param userId 主播id
     *	\* @return java.util.List<com.feitu.app.domain.room.EffectiveCenterDto>
     *  \* @Date 2023/11/30 15:13
     *  \* @Author Predator
     *  \* @Description
     *  \*  查询用户EffectiveCenterDto信息
     **/
    public List<EffectiveCenterDto> EffectiveCenter(Long guildId, String startTime, String endTime, Long userId) {
        //时间处理类
        Calendar instance = Calendar.getInstance();
        //对象
        List<EffectiveCenter> effectiveCenters = null;

        //查询数据
        if (ObjectUtils.isEmpty(userId)) {
            //查全部
            effectiveCenters = dataCenterMapper.
                    ListEffectiveCenter(guildId, startTime, endTime);
        } else {
            //查指定
            effectiveCenters = dataCenterMapper.
                    EffectiveCenterByUserId(guildId, startTime, endTime, userId);
        }

        //根据用户区分  直播数据 <key(用户id),value(EffectiveCenter集合)>
        Map<Long, List<EffectiveCenter>> collect = effectiveCenters.stream().collect(Collectors.groupingBy(EffectiveCenter::getUserId));

        //map操作直播数据转成Map.Entry<K,V>的set集合使用stream流
        Map<Long, EffectiveCenterDto> result = collect.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> {
            //取出每一个用户的直播数 据集合
            List<EffectiveCenter> value = e.getValue();
            //构建对象
            EffectiveCenterDto effectiveCenterDto = new EffectiveCenterDto();
            /*加入userId********************************************/
            effectiveCenterDto.setUserId(e.getKey());

            /*获取活跃天数********************************************/
            IntSummaryStatistics activeDays = value.stream().map(f -> {
                //只计算天数
                instance.setTime(f.getStartTime());
                int start = instance.get(Calendar.DATE);

                instance.setTime(f.getEndTime());
                int end = instance.get(Calendar.DATE);
                return end - start;
            }).collect(Collectors.summarizingInt(s -> s));
            effectiveCenterDto.setActiveDays(activeDays.getSum() + 1);

            /*有效天数(直播时间>30分钟)********************************************/
            LongSummaryStatistics EffectiveDays = value.stream().map(f -> {
                //获取开始时间和结束时间的相应时间段    天数、分钟
                instance.setTime(f.getStartTime());
                long startDay = instance.get(Calendar.DATE);
                long startMinute = instance.get(Calendar.MINUTE);

                instance.setTime(f.getEndTime());
                long endDay = instance.get(Calendar.DATE);
                long endMinute = instance.get(Calendar.MINUTE);

                if (startDay == endDay) { //日期相等
                    //判断时间是有效
                    return (f.getEndTime().getTime() - f.getStartTime().getTime()) / 1000 / 60 >= 30 ? 1L : 0L;
                } else {
                    //不同一天
                    long start = startMinute <= 30 ? 1 : 0;
                    long end = endMinute >= 30 ? 1 : 0;
                    //添加隔天数量和半天的有效时间
                    return (endDay - startDay) + start + end;
                }
            }).collect(Collectors.summarizingLong(s -> s));
            effectiveCenterDto.setEffectiveDays(EffectiveDays.getSum());

            /*直播次数********************************************/
            effectiveCenterDto.setLiveStreamingSessions((long) value.size());


            /*有效直播次数（直播时间>30分钟）********************************************/
            LongSummaryStatistics effectiveLiveStreamingSessions = value.stream().map(f ->
                            (f.getEndTime().getTime() - f.getStartTime().getTime()) / 1000 / 60 >= 30 ? 1 : 0)
                    .collect(Collectors.summarizingLong(s -> s));

            effectiveCenterDto.setEffectiveLiveStreamingSessions(effectiveLiveStreamingSessions.getSum());

            /*获取总粉丝********************************************/
            effectiveCenterDto.setFanBase(dataCenterMapper.FanBaseByAnchorId(e.getKey()));

            /*总时长 单位s********************************************/
            LongSummaryStatistics total = value.stream().map(f -> {
                //只计算天数
                long millisecond = f.getEndTime().getTime() - f.getStartTime().getTime();
                return millisecond / 1000L;
            }).collect(Collectors.summarizingLong(s -> s));
            effectiveCenterDto.setTotalDurationOfLiveBroadcast(total.getSum());

            /*收听总人数********************************************/
            LongSummaryStatistics sumDebutActivePop = value.stream().collect(Collectors.summarizingLong(EffectiveCenter::getDebutActivePop));
            effectiveCenterDto.setDebutActivePop(sumDebutActivePop.getSum());

            return effectiveCenterDto;
        }));

        return new ArrayList<>(result.values());
    }


    /***
     *	\* @param guildId 工会id
     *	\* @param startTime 开始时间
     *	\* @param endTime 结束时间
     *	\* @return java.util.List<com.feitu.app.domain.room.dto.EffectiveCenterByDateDto>
     *  \* @Date 2023/11/30 20:26
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据时间查询EffectiveCenterByDateDto数据中心
     **/
    public List<EffectiveCenterByDateDto> EffectiveCenterByDate(Long guildId, String startTime, String endTime) {
        //查询新增主播
        List<NumCenter> newUserNums = dataCenterMapper.newUserNumByDate(guildId, startTime, endTime);
        //活跃主播数
        List<NumCenter> activeUserNums = dataCenterMapper.activeUserNumByDate(guildId, startTime, endTime);
        //获取直播场次,总时间，总人数
        List<NumCenter> numCenters = dataCenterMapper.liveStreamingSessionsByDate(guildId, startTime, endTime);

        //stream流组合数据对象
        Map<String, EffectiveCenterByDateDto> collect = numCenters.stream().map(e -> {
            EffectiveCenterByDateDto effectiveCenterByDateDto = new EffectiveCenterByDateDto();
            //时间id
            effectiveCenterByDateDto.setDateId(e.getTimeId());
            //添加直播场次
            effectiveCenterByDateDto.setLiveStreamingSessions(e.getNum());
            //添加总时间
            effectiveCenterByDateDto.setTotalTime(e.getTime());
            //添加总人数
            effectiveCenterByDateDto.setNumberOfPeople(e.getNumberOfPeople());
            return effectiveCenterByDateDto;
        }).collect(Collectors.toMap(EffectiveCenterByDateDto::getDateId, e -> e));

        //遍历activeUserNums添加活跃主播数
        for (NumCenter numCenter : activeUserNums) {
            if (collect.containsKey(numCenter.getTimeId())) { //判断时间戳是否存在
                collect.get(numCenter.getTimeId()).setActiveUserNum(numCenter.getNum());
            } else { //没有重新创建对象
                EffectiveCenterByDateDto effectiveCenterByDateDto = new EffectiveCenterByDateDto();
                //加入时间key
                effectiveCenterByDateDto.setDateId(numCenter.getTimeId());
                //加入活跃主播数
                effectiveCenterByDateDto.setActiveUserNum(numCenter.getNum());
                collect.put(numCenter.getTimeId(), effectiveCenterByDateDto);
            }
        }

        //遍历newUserNums添加新主播
        for (NumCenter numCenter : newUserNums) {
            if (collect.containsKey(numCenter.getTimeId())) { //判断时间戳是否存在
                collect.get(numCenter.getTimeId()).setNewUserNum(numCenter.getNum());
            } else { //没有重新创建对象
                EffectiveCenterByDateDto effectiveCenterByDateDto = new EffectiveCenterByDateDto();
                effectiveCenterByDateDto.setDateId(numCenter.getTimeId());
                effectiveCenterByDateDto.setNewUserNum(numCenter.getNum());
                collect.put(numCenter.getTimeId(), effectiveCenterByDateDto);
            }
        }
        //取出value组成新集合返回
        return new ArrayList<EffectiveCenterByDateDto>(collect.values());

    }
}
