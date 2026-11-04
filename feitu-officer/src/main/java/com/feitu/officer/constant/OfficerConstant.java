package com.feitu.officer.constant;

import java.math.BigDecimal;

/**
 * \* @author: Predator
 * \* Date: 2024/1/11 20:06
 * \* Description:
 * \
 */
public class OfficerConstant {

    // 好评加分0.10
    public static final BigDecimal POSITIVE_FEEDBACK_WITH_A_BONUS_OF_POINTS = BigDecimal.valueOf(0.10);

    // 差评减分0.40
    public static final BigDecimal NEGATIVE_FEEDBACK_MINUS_POINTS = BigDecimal.valueOf(0.40);

    // 中评加分0.05
    public static final BigDecimal BONUS_POINTS_FOR_THE_MIDDLE_EVALUATION = BigDecimal.valueOf(0.05);

    //评分清零
    public static final BigDecimal ZERO_THE_SCORE = BigDecimal.valueOf(0.00);



}
