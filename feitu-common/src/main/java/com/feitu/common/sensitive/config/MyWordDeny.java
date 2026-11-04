package com.feitu.common.sensitive.config;

import com.github.houbb.sensitive.word.api.IWordDeny;
import com.github.houbb.sensitive.word.support.deny.WordDenySystem;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

/**
 * \* @Author: Predator
 * \* @Date: 2024/2/26 17:22
 * \* @Description:
 * \ 添加个人添加词库
 */
@Component
public class MyWordDeny implements IWordDeny {

    /**
     * @since 0.3.0
     */
    private static final IWordDeny INSTANCE = new WordDenySystem();

    public static IWordDeny getInstance() {
        return INSTANCE;
    }

    @Override
    public List<String> deny() {
        List<String> results = SensitiveWordHelperConfig.bufferedReader.lines().collect(Collectors.toList());
//        results.addAll(StreamUtil.readAllLines("/nickName.txt"));
//        results.addAll(StreamUtil.readAllLines("/nickName2.txt"));
        return results;
    }

}