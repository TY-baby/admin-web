package com.feitu.common.config;

import com.feitu.common.annotation.MyDocument;
import com.feitu.common.annotation.MyField;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.exception.base.BaseException;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.action.support.master.AcknowledgedResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.common.xcontent.XContentBuilder;
import org.elasticsearch.common.xcontent.json.JsonXContent;
import org.reflections.Reflections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static com.feitu.common.constant.ESconstant.PACKAGE_PATH;

/**
 * 程序运行创建es index
 *
 * @author LJ
 * @date 2023/11/25
 */
@Component
@Slf4j
@Order(1)
public class MyCommandLineRunnerConfig implements CommandLineRunner {

    @Autowired
    private RestHighLevelClient client;
    @Value("${spring.elasticsearch.custom.enable-es-creates-auto}")
    private Boolean enableESCreatesAuto;
    @Value("${spring.elasticsearch.custom.number-of-shards}")
    private int numberOfShards;
    @Value("${spring.elasticsearch.custom.number-of-replicas}")
    private int numberOfReplicas;

    @Override
    public void run(String... args) throws IOException {
        enableESCreatesAuto=false;
            if (enableESCreatesAuto) {
                Reflections reflections = new Reflections(PACKAGE_PATH);
                Set<Class<?>> classes = reflections.getTypesAnnotatedWith(MyDocument.class);
                log.info("动态创建es索引");
                for (Class<?> aClass : classes) {
                    MyDocument annotation = aClass.getAnnotation(MyDocument.class);
                    String index = annotation.indexName();
                    //new查看索引请求对象
                    GetIndexRequest request = new GetIndexRequest(index);
                    //查看索引是否存在
                    boolean exists = client.indices().exists(request, RequestOptions.DEFAULT);
                    //存在则删除
                    if (exists) {
                        //new删除索引请求对象
                        DeleteIndexRequest delRequest = new DeleteIndexRequest(index);
                        //发送请求，返回响应对象(请求体、请求方式（默认）)
                        AcknowledgedResponse delete = client.indices().delete(delRequest, RequestOptions.DEFAULT);
                        //查看删除结果
                        boolean acknowledged = delete.isAcknowledged();
                        if (!acknowledged) {
                            log.info(String.format(BaseConstans.BaseInit.INIT_MESS_0, index));
                            throw new BaseException(String.format(BaseConstans.BaseInit.INIT_MESS_0, index));
                        }
                    }
                    //创建房间
                    //创建配置文件
                    Settings settings = Settings.builder()
                            //创建分片
                            .put("number_of_shards", numberOfShards)
                            //创建备份
                            .put("number_of_replicas", numberOfReplicas)
                            .build();
                    //构建字段
                    XContentBuilder mappings = JsonXContent.contentBuilder();
                    mappings.startObject();
    //            //参数
                    mappings.startObject("properties");
                    // 获取实体类中的所有字段
                    Field[] fields = aClass.getDeclaredFields();
                    // 遍历所有字段，获取字段上的自定义注解
                    for (Field field : fields) {
                        // 判断字段上是否带有自定义注解
                        if (field.isAnnotationPresent(MyField.class)) {
                            // 获取自定义注解实例
                            MyField a = field.getAnnotation(MyField.class);
                            mappings.startObject(field.getName());
                            mappings.field("type", a.type());
                            if (!a.analyzer().isEmpty()) mappings.field("analyzer", a.analyzer());
                            mappings.field("index", a.index());
                            if (!a.copyTo().isEmpty()) mappings.field("copy_to", a.copyTo());
                            mappings.endObject();
                        }
                    }
                    mappings.endObject();
                    mappings.endObject();
                    //new创建索引请求对象
                    CreateIndexRequest insexRequest = new CreateIndexRequest(index).settings(settings).mapping(mappings);
                    //发送请求，返回响应对象(请求体、请求方式（默认）)
                    CreateIndexResponse response = client.indices().create(insexRequest, RequestOptions.DEFAULT);
                    //响应结果成功还是失败
                    if (!response.isAcknowledged()){
                        log.info(String.format(BaseConstans.BaseInit.INIT_MESS_1, index));
                        throw new BaseException(String.format(BaseConstans.BaseInit.INIT_MESS_1, index));
                    }
                }
            }

    }

}
