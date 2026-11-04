package com.feitu.common.utils.uuid;

import org.apache.commons.lang3.RandomUtils;


/**
 * \* @author: Predator
 * \* Date: 2023/10/13 14:37
 * \* Description:
 * \ 后去邀请码随机id
 */
public class InvitationIdUtils {

    public static Long getRandom() {
        long min = 1000000;
        long max = 10000000;
        Long rangeLong = RandomUtils.nextLong(min, max);
        return rangeLong;
    }
}
