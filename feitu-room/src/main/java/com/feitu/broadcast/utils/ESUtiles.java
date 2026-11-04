package com.feitu.broadcast.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.common.annotation.MyDocument;
import com.feitu.common.annotation.MyId;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.bean.MyBeanUtils;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.bulk.BulkItemResponse;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.delete.DeleteResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.common.xcontent.XContentType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

import static com.feitu.broadcast.constant.BaseConstans.ES_MESS_0;
import static com.feitu.common.constant.ESconstant.BROADCAST_ROOM;

/**
 * @author LJ
 * @date 2023/12/5
 */
@Slf4j
@Component
public class ESUtiles<T, E> {

    @Autowired
    private RestHighLevelClient client;

    /**
     * 添加数据
     */
    public int addEsInfo(List<T> list, E e) throws IOException {
        int i = 0;
        log.info("初始化es信息");
        try {
            String value = "";
            //写入数据到es
            ObjectMapper mapper = new ObjectMapper();
            BulkRequest r = new BulkRequest(BROADCAST_ROOM);
            for (T t : list) {
                e = (E) MyBeanUtils.entityListToVO(t, e.getClass());
                String s = mapper.writeValueAsString(e);
                // todo 这里有问题，需要获取的事方法上的注解不是类上的
                Field[] fields = e.getClass().getDeclaredFields();
                int j = 0;
                Long indexId=0l;
                for (Field field : fields) {
                    MyId annotation = field.getAnnotation(MyId.class);
                    // 判断注解是否存在
                    if (annotation != null) {
                        j = j++;
                        value = annotation.value(); // 获取注解的值
                        String idName = field.getName();
                        field.setAccessible(true);
                        indexId  = (Long) field.get(e);
                        if (j > 1) throw new BaseException(String.format(ES_MESS_0, idName));
                    }
                }
               if (indexId!=0l)r.add(new IndexRequest().id(String.valueOf(indexId)).source(s, XContentType.JSON));
            }
            //发送请求
            BulkResponse bulk = client.bulk(r, RequestOptions.DEFAULT);
            TimeValue took = bulk.getTook();
            log.info("初始化es{}耗时：{}", value, took);
            // 遍历每个操作结果并检查插入是否成功
            for (BulkItemResponse itemResponse : bulk) {
                if (itemResponse.isFailed()) {
                    BulkItemResponse.Failure failure = itemResponse.getFailure();
                    log.info("Failed to insert document:{} ", failure.toString());
                    i = i++;
                } else {
                    log.info("Inserted document successfully");
                    System.out.println("Inserted document successfully");
                }
            }

        } catch (IOException | IllegalAccessException ioException) {
            ioException.printStackTrace();
        }
        return i;


    }

    /**
     * 根据id删除文档
     */

    public boolean deleteDoc(String index,Long id) throws IOException {
        DeleteRequest deleteRequest = new DeleteRequest(index, String.valueOf(id));
        DeleteResponse delete = client.delete(deleteRequest, RequestOptions.DEFAULT);
        return delete.isFragment();
    }
}
