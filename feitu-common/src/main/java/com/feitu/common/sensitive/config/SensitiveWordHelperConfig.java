package com.feitu.common.sensitive.config;

import com.github.houbb.sensitive.word.api.IWordDeny;
import com.github.houbb.sensitive.word.bs.SensitiveWordBs;
import com.github.houbb.sensitive.word.support.deny.WordDenys;
import com.github.houbb.sensitive.word.support.tag.WordTags;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/27 14:04
 * \* @Description:
 * \ 初始化SensitiveWordBs检测对象
 */
@Component
public class SensitiveWordHelperConfig {

    @Autowired
    private MyWordDeny myWordDeny;

    public static final BufferedReader bufferedReader;

    static {
        try {
            InputStream inputStream = new PathMatchingResourcePatternResolver()
                    .getResource("/sensitive/Sensitive.txt").getInputStream();
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Bean
    public SensitiveWordBs sensitiveWordBs() {
        //合并词库
        IWordDeny wordDeny = WordDenys.chains(WordDenys.defaults(), myWordDeny);

        return SensitiveWordBs.newInstance()
                .ignoreCase(true) //忽略大小写
                .ignoreWidth(true) //忽略半角圆角
                .ignoreNumStyle(true) //忽略数字的写法
                .ignoreChineseStyle(true) //忽略中文的书写格式
                .ignoreEnglishStyle(true) //忽略英文的书写格式
                .ignoreRepeat(false) //	忽略重复词
                .enableNumCheck(true) //是否启用数字检测。
                .enableEmailCheck(true) //是有启用邮箱检测
                .enableUrlCheck(true) //是否启用链接检测
                .enableWordCheck(true) //是否启用敏感单词检测
                .numCheckLen(8) //数字检测，自定义指定长度。
                .wordTag(WordTags.none()) //词对应的标签
                .wordDeny(wordDeny) //添加词库
//                .charIgnore(SensitiveWordCharIgnores.specialChars())
                .charIgnore(new MySpecialCharSensitiveWordCharIgnore()) //忽略的字符
                .init(); //初始化
    }
}
