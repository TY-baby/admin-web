package com.feitu.common.sensitive.config;

import com.github.houbb.heaven.util.lang.StringUtil;
import com.github.houbb.sensitive.word.api.context.InnerSensitiveWordContext;
import com.github.houbb.sensitive.word.support.ignore.AbstractSensitiveWordCharIgnore;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/26 17:03
 * \* @Description:
 * \ 词库忽略字符对象
 */
@Component
public class MySpecialCharSensitiveWordCharIgnore extends AbstractSensitiveWordCharIgnore {

    private static final String SPECIAL = "`-=~!@#$%^&*()_+[]{}\\|;:'\",./<>? ";

    private static final Set<Character> SET;

    static {
        SET = StringUtil.toCharSet(SPECIAL);
    }

    @Override
    protected boolean doIgnore(int ix, char[] chars, InnerSensitiveWordContext innerContext) {
        char c = chars[ix];
        return SET.contains(c);
    }

}