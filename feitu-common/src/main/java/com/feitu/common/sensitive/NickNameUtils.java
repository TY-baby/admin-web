package com.feitu.common.sensitive;

import cn.hutool.core.text.CharSequenceUtil;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 15:44
 * \* @Description:
 * \ 截取 汉字、数字、字母
 */
public class NickNameUtils {

    private NickNameUtils(){}

    /***
     *	\* @param String 昵称
     *  \* @Date 2023/11/24 10:57
     *  \* @Author Predator
     *  \* @Description
     *  \* 过滤表情
     **/
    public static String reduceSymbol(String nickName) {
        if (CharSequenceUtil.isEmpty(nickName)) {
            return null;
        }
        Pattern pattern = Pattern.compile("[\\u4e00-\\u9fa5_a-zA-Z0-9_]+");
        Matcher matcher = pattern.matcher(nickName);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            stringBuffer.append(matcher.group());
        }
        return stringBuffer.toString();
    }
}
