package com.feitu;

import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.reindex.BulkByScrollResponse;
import org.elasticsearch.index.reindex.DeleteByQueryRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 *ES根据条件删除
 *@author LJ
 *@date 2023/11/25
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESDeleteTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    /**
     *根据条件查询删除
     */
    @Test
    void deleteByQuery() throws IOException {
        DeleteByQueryRequest request = new DeleteByQueryRequest(index);
        //设置删除条件
        request.setQuery(QueryBuilders.rangeQuery("roomId").lt(5));
        BulkByScrollResponse response = client.deleteByQuery(request, RequestOptions.DEFAULT);
        //查看删除了几条
        System.out.println(response.getDeleted());


    }
}