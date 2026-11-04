package com.feitu.app.utils;

import com.feitu.common.exception.base.BaseException;

import java.time.*;
import java.time.temporal.TemporalAdjusters;
import java.util.Calendar;
import java.util.Date;

/**
 * \* @author: Predator
 * \* Date: 2023/11/27 14:02
 * \* Description:
 * \ 成年认证
 */
public class ADateUtils {

    /***
     *	\* @param birthDate 出生日期
     *  \* @Date 2023/11/27 14:03
     *  \* @Author Predator
     *  \* @Description
     *  \*  成年人认证 ==> 原理：出生日期+18年  再跟当前时间 比较
     **/
    public static void authAdult(Date birthDate){
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(birthDate);
        calendar.add(Calendar.YEAR,18);

        if(new Date().before(calendar.getTime())){
            throw new BaseException("用户未成年！");
        }
    }

    /**
     * @return java.lang.Integer
     * @Date 2024/1/6 15:13
     * @Author Predator
     * @Description  到下 周一的 时间限制
     **/
    public static Long getTomorrowsTime(){
        //获取时间加1周 (1周时间限制)
        LocalDate now = LocalDate.now();
        LocalDate sunday = now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        // 创建 Calendar 对象并设置为当前时间
        LocalDateTime weekEnd = LocalDateTime.of(sunday, LocalTime.MAX);
        LocalDateTime now2 = LocalDateTime.now();
        Duration duration = Duration.between(now2,weekEnd);

        return duration.toMillis() / 1000;  //秒钟

        //获取时间加1天 (1天时间限制)  获取当前时间到明天00:00:00的秒数
//        Calendar cal=Calendar.getInstance();
//        cal.add(Calendar.DATE,1);//这里改为1
//
//        //去掉小时数
//        String format = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(cal.getTime());
//        DateTime parse = DateUtil.parse( format,"yyyy-MM-dd HH:mm:ss");
//
//        //获取秒数计算
//        return parse.getTime()/1000 - DateUtil.currentSeconds();
    }
}
