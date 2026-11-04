package com.feitu;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * web容器中进行部署
 *
 * @author feitu
 */
//@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class },scanBasePackages = "com.feitu")
//@MapperScan(basePackages = "com.feitu.*.mapper")
////@ComponentScan("com.feitu.*.controller")
//@EnableScheduling
//@EnableTransactionManagement
public class FeiTuServletInitializer extends SpringBootServletInitializer
{
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application)
    {
        return application.sources(FeiTuApplication.class);
    }
}
