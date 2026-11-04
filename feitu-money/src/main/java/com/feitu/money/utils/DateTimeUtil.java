package com.feitu.money.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

public class DateTimeUtil {
    /**
     * 获取上一周期
     * @return
     */
    public static Map<String, String> getLastPeriod() {
        LocalDate today = LocalDate.now();

        int year = today.getYear();
        int month = today.getMonthValue();

        LocalDate lastDayOfMonth = YearMonth.of(year, month).atEndOfMonth();

        LocalDate period1Start = LocalDate.of(year, month, 1);
        LocalDate period1End = LocalDate.of(year, month, 10);
        LocalDate period2Start = LocalDate.of(year, month, 11);
        LocalDate period2End = LocalDate.of(year, month, 20);
        LocalDate period3Start = LocalDate.of(year, month, 21);
        LocalDate period3End = lastDayOfMonth;

        LocalDate lastPeriodStart, lastPeriodEnd;
        if (today.isAfter(period3Start) || today.isEqual(period3Start)) {
            lastPeriodStart = period2Start;
            lastPeriodEnd = period2End;
        } else if (today.isAfter(period2Start) || today.isEqual(period2Start)) {
            lastPeriodStart = period1Start;
            lastPeriodEnd = period1End;
        } else {
            YearMonth lastMonth = YearMonth.of(year, month).minusMonths(1);
            lastPeriodStart = LocalDate.of(lastMonth.getYear(), lastMonth.getMonthValue(), 21);
            lastPeriodEnd = lastMonth.atEndOfMonth();
        }

        LocalDateTime startTime = LocalDateTime.of(lastPeriodStart, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(lastPeriodEnd, LocalTime.MAX);

        Map<String, String> result = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        result.put("startTime", startTime.format(formatter));
        result.put("endTime", endTime.format(formatter));

        return result;
    }
    /**
     * 是否现在月
     * @param date
     * @return
     */
    public static boolean isCurrentMonth(String date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        YearMonth inputDate = YearMonth.parse(date, formatter);
        YearMonth currentMonth = YearMonth.now();
        return inputDate.equals(currentMonth);
    }
    /**
     * 获取当前周期
     * @return
     */
    public static Map<String, String> getCurrentPeriod() {
        LocalDate today = LocalDate.now();

        int year = today.getYear();
        int month = today.getMonthValue();

        LocalDate lastDayOfMonth = YearMonth.of(year, month).atEndOfMonth();

        LocalDate period1Start = LocalDate.of(year, month, 1);
        LocalDate period1End = LocalDate.of(year, month, 10);
        LocalDate period2Start = LocalDate.of(year, month, 11);
        LocalDate period2End = LocalDate.of(year, month, 20);
        LocalDate period3Start = LocalDate.of(year, month, 21);
        LocalDate period3End = lastDayOfMonth;

        LocalDate currentPeriodStart, currentPeriodEnd;
        if (today.isAfter(period3Start) || today.isEqual(period3Start)) {
            currentPeriodStart = period3Start;
            currentPeriodEnd = period3End;
        } else if (today.isAfter(period2Start) || today.isEqual(period2Start)) {
            currentPeriodStart = period2Start;
            currentPeriodEnd = period2End;
        } else {
            currentPeriodStart = period1Start;
            currentPeriodEnd = period1End;
        }

        LocalDateTime startTime = LocalDateTime.of(currentPeriodStart, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(currentPeriodEnd, LocalTime.MAX);

        Map<String, String> result = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        result.put("startTime", startTime.format(formatter));
        result.put("endTime", endTime.format(formatter));

        return result;
    }
    /**
     * 获取开始日开始秒和结束日最后秒
     *
     * @param yearMonth yyyy-MM
     * @return
     */
    public static Map<String, String> getStartAndEndTimes(String yearMonth) {
        Map<String, String> times = new HashMap<>();

        YearMonth ym = YearMonth.parse(yearMonth);

        LocalDate firstDay = ym.atDay(1);
        LocalDate lastDay = ym.atEndOfMonth();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String startTime = firstDay.atTime(LocalTime.MIN).format(formatter);

        String endTime = lastDay.atTime(LocalTime.MAX).format(formatter);

        times.put("startTime", startTime);
        times.put("endTime", endTime);

        return times;
    }
    /**
     * 获取上一月
     * @return
     */
    public static Map<String, String> getLastMonth() {
        Map<String, String> dates = new HashMap<>();
        Calendar calendar = Calendar.getInstance();

        calendar.add(Calendar.MONTH, -1);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        dates.put("startTime", sdf.format(calendar.getTime()));

        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);

        dates.put("endTime", sdf.format(calendar.getTime()));

        return dates;
    }
    public static Map<String, String> processDate(String date) {
        try {
            if (isCurrentMonth(date)) {
                return getCurrentPeriod();
            } else {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
                YearMonth inputDate = YearMonth.parse(date, formatter);
                YearMonth currentMonth = YearMonth.now();

                if (inputDate.isBefore(currentMonth)) {
                    return getStartAndEndTimes(date);
                }
            }
        } catch (DateTimeParseException e) {
            return null;
        }
        return null;
    }

    /**
     * 获取上一个小时开始和结束
     * @return
     */
    public static Map<String,String> getLastHourTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Map<String,String> result=new HashMap<>();
        result.put("startTime",now.minusHours(1).withMinute(0).withSecond(0).withNano(0).format(formatter));
        result.put("endTime",now.minusHours(1).withMinute(59).withSecond(59).withNano(999999999).format(formatter));
        return result;
    }

    public static Map<String, String> getLastWeek() {
        LocalDateTime now = LocalDateTime.now();
        // 获取上周星期一的日期时间
        LocalDateTime lastMonday = now.with(ChronoField.DAY_OF_WEEK, 1).minusWeeks(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        // 获取上周星期天的日期时间
        LocalDateTime lastSunday = now.with(ChronoField.DAY_OF_WEEK, 7).minusWeeks(1).withHour(23).withMinute(59).withSecond(59).withNano(999999999);

        // Put the formatted strings in a map
        Map<String, String> weekBounds = new HashMap<>();
        weekBounds.put("startTime", lastMonday.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        weekBounds.put("endTime", lastSunday.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        return weekBounds;
    }
    public static Map<String, String> getLastWeekDD() {
        LocalDateTime now = LocalDateTime.now();
        // 获取上周星期一的日期时间
        LocalDateTime lastMonday = now.with(ChronoField.DAY_OF_WEEK, 1).minusWeeks(1).withHour(0).withMinute(0).withSecond(0).withNano(0);
        // 获取上周星期天的日期时间
        LocalDateTime lastSunday = now.with(ChronoField.DAY_OF_WEEK, 7).minusWeeks(1).withHour(23).withMinute(59).withSecond(59).withNano(999999999);

        // 创建仅包含日期的格式化器
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Put the formatted strings in a map
        Map<String, String> weekBounds = new HashMap<>();
        weekBounds.put("startTime", lastMonday.format(dateFormatter));
        weekBounds.put("endTime", lastSunday.format(dateFormatter));

        return weekBounds;
    }

    public static Map<String, String> getYesterday() {
        Map<String, String> times = new HashMap<>();

        LocalDate yesterday = LocalDate.now().minusDays(1);

        LocalDateTime startOfYesterday = yesterday.atStartOfDay();
        LocalDateTime endOfYesterday = yesterday.atTime(23, 59, 59);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        times.put("startTime", startOfYesterday.format(formatter));
        times.put("endTime", endOfYesterday.format(formatter));
        return times;
    }
    public static String getYesterdaysDateFormatted() {
        LocalDate yesterday = LocalDate.now().minusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return yesterday.format(formatter);
    }
    public static String getTodayDateFormatted() {
        LocalDate yesterday = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return yesterday.format(formatter);
    }
    public static boolean isValidDateRange(String startTime, String endTime) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            if (startTime == null && endTime == null) {
                return true; // Both are null
            } else if (startTime != null && endTime != null) {
                Date startDate = sdf.parse(startTime);
                Date endDate = sdf.parse(endTime);
                Date currentDate = new Date();

                return !startDate.after(endDate) && !endDate.after(currentDate);
            } else {
                return false; // One is null and the other is not
            }
        } catch (ParseException e) {
            return false; // Invalid date format
        }
    }
    public static Map<String, String> getTodayStartEnd() {
        // Formatter to format the LocalDateTime into a string with the format yyyy-MM-dd HH:mm:ss
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Getting the current date and time
        LocalDateTime now = LocalDateTime.now();

        // Getting today's date at 0 hours (midnight)
        LocalDateTime midnight = LocalDateTime.of(now.toLocalDate(), LocalDateTime.MIN.toLocalTime());

        // Formatting the dates into strings
        String formattedNow = now.format(formatter);
        String formattedMidnight = midnight.format(formatter);

        // Creating a Map to store the formatted date strings
        Map<String, String> times = new HashMap<>();
        times.put("endTime", formattedNow);
        times.put("startTime", formattedMidnight);
        return times;
    }

    public static Map<String, String> getWeekEveryDayStartEndTimes() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDate today = LocalDate.now();

        // Find the date of Monday of the current week
        LocalDate monday = today.minusDays(today.getDayOfWeek().getValue() - 1);

        Map<String, String> weekTimes = new LinkedHashMap<>();

        for (int i = 0; i < 7; i++) {
            LocalDate day = monday.plusDays(i);

            // Start time of the day (midnight)
            LocalDateTime startTime = LocalDateTime.of(day, LocalDateTime.MIN.toLocalTime());
            String formattedStartTime = startTime.format(formatter);

            // End time of the day (just before midnight of the next day)
            LocalDateTime endTime = LocalDateTime.of(day.plusDays(1), LocalDateTime.MIN.toLocalTime()).minusSeconds(1);
            String formattedEndTime = endTime.format(formatter);

            // Day of week
            String dayOfWeek = day.getDayOfWeek().toString().toLowerCase();

            weekTimes.put(dayOfWeek + "StartTime", formattedStartTime);
            weekTimes.put(dayOfWeek + "EndTime", formattedEndTime);
        }

        return weekTimes;
    }

    public static List<Map<String, String>> getMonthEverydayStartEndTimes() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDate today = LocalDate.now();

        // Getting the first and last day of the current month
        LocalDate firstDayOfMonth = today.withDayOfMonth(1);
        LocalDate lastDayOfMonth = today.withDayOfMonth(today.lengthOfMonth());

        List<Map<String, String>> monthTimes = new ArrayList<>();

        // Iterating over each day of the month
        for (LocalDate day = firstDayOfMonth; !day.isAfter(lastDayOfMonth); day = day.plusDays(1)) {
            Map<String, String> dailyTimes = new HashMap<>();

            // Start time of the day (midnight)
            LocalDateTime startTime = LocalDateTime.of(day, LocalDateTime.MIN.toLocalTime());
            String formattedStartTime = startTime.format(formatter);

            // End time of the day (just before midnight of the next day)
            LocalDateTime endTime = LocalDateTime.of(day.plusDays(1), LocalDateTime.MIN.toLocalTime()).minusSeconds(1);
            String formattedEndTime = endTime.format(formatter);

            dailyTimes.put("startTime", formattedStartTime);
            dailyTimes.put("endTime", formattedEndTime);

            monthTimes.add(dailyTimes);
        }

        return monthTimes;
    }
}
