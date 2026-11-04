package com.feitu.lottery.constant;

import com.feitu.common.utils.redis.RedisUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class GameConstant {

    // 塔罗牌位置数组大小
    public static final int TOTAL_POSITIONS = 10;

    // 塔罗牌倍率
    public static final int EARNINGS_MULTIPLYING_POWER = 10;

    // 扭蛋机数组大小
    public static final int SEAPEOPLE_SIZE = 7;

    // 返回状态码——200——成功
    public static final int SUCCESS_CODE = 200;

    // 返回状态码——300——失败
    public static final int LOSE_CODE = 300;

    // 无人参与
    public static final int UNATTENDED_THE_GAME = 400;

    // 时间参数格式化
    public static final String YEAR_MONTH_DAY_HOUR_MIN_SECOND = "yyyy-MM-dd HH:mm:ss";

    // 扭蛋机根据概率将礼物进行配比
    public static final Integer MULTIPLY_ONE_THOUSAND= 1000;

    // 扭蛋机奖池
    public static final String PRIZE_POOL = "PRIZE_POOL:"; // 所有人选择的球

    // 扭蛋机原始数据
    public static final String ORIGINAL_EGG_PRIZE_POOL = "ORIGINAL_EGG_PRIZE_POOL"; // 没有中奖的

    public static final String REGISTER_PRIZE_POOL = "REGISTER_PRIZE_POOL"; //

    // 60秒倒计时
    public static final Long SIXTY_SECONDS = 60l;

    // 15秒执行
    public static final Long TEN_SECOND_COUNTDOWN = 10l;
    public static final Long EIGHT_SECOND_COUNTDOWN = 12l;

    // 奖池
    public static final BigDecimal NINETY_PERCENT = new BigDecimal(0.9);

    public static final String BALL_IDENTIFIER = "ballidentifier_";

    public static final String COMPANY_GUARANTEE = "companyGuarantee_";

    // redis key
    public static final String TOKEN = "token";
    public static final String TOKEN_ID = "TOKEN_ID";
    public static final String TEMP = "temp";
}
