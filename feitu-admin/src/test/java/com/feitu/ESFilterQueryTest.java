package com.feitu;

import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 * es filter查询
 *
 * @author LJ
 * @date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESFilterQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    /**
     *过滤掉条件的数据
     *@author LJ
     *@date 2023/11/25
     */
    @Test
    void query() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        BoolQueryBuilder boolQueryBuilder = new BoolQueryBuilder();
        boolQueryBuilder.filter(QueryBuilders.termQuery("roomTitle","ssh"));
        builder.query(boolQueryBuilder);
        //执行操作
        SearchRequest source = request.source(builder);
        SearchResponse search = client.search(source, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }

    }
}