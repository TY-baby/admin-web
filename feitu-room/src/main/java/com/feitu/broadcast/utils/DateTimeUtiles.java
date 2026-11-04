package com.feitu.broadcast.utils;


import java.time.LocalDateTime;
import java.time.Duration;

public class DateTimeUtiles {
    public static String DateTimeToTime(LocalDateTime start,LocalDateTime end){
        Duration duration = Duration.between(start, end);
        String str="%s:%s:%s";
        long hours =duration.toHours();
        int minutes = ((int) (duration.toMinutes() % 60)); // 使用 toMinutesPart() 获取分钟部分
        int seconds = (int) (duration.getSeconds() % 60); // 使用取模操作获取秒的余数
        return  String.format(str,hours,minutes<10?"0"+minutes:minutes,seconds<10?"0"+seconds:seconds);
    }


}
