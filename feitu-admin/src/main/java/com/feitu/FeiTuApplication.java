package com.feitu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 启动程序
 *
 * @author feitu
 * D:\miaoyuProject\feitu\feitu-gift\src\main\java\com\feitu\gift\controller\GiftAnchorOrderController.java
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class },scanBasePackages = "com.feitu")
@MapperScan(basePackages = "com.feitu.*.mapper")
//@ComponentScan("com.feitu.*.controller")
@EnableScheduling
@EnableTransactionManagement
@EnableCaching
@EnableAsync
//@ComponentScan("com.feitu.common.utils.uuid")
public class FeiTuApplication
{
    public static void main(String[] args)
    {
        System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(FeiTuApplication.class, args);
    }
}
