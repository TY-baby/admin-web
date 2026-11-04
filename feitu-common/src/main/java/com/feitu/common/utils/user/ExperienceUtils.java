package com.feitu.common.utils.user;

/**
 * \* @author: Predator
 * \* Date: 2023/12/13 13:07
 * \* Description:
 * \ 经验公式
 */
public class ExperienceUtils {

    /***
     *	\* @param grade 等级
     *	\* @return java.lang.Long
     *  \* @Date 2023/12/13 13:08
     *  \* @Author Predator
     *  \* @Description
     *  \* 根据等级获取 到当前等级的总经验
     **/
    public static Long getValue(Integer grade) {
        grade = grade + 1;
        return 10 * ((long) grade * grade * grade + 5 * (long) grade);
    }
}
