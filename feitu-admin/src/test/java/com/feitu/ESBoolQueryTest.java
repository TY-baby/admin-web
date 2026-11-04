package com.feitu;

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
 *bool复合查询
 *  复合过滤器，将你的多个查询条件，以一定的逻辑组合在一起
 *      must：和 （and）
 *      must_not: 非（not）
 *      should: 或（or）
 *@author LJ
 *@date 2023/11/25
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESBoolQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";

    @Test
    void query() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        BoolQueryBuilder boolBuilder = new BoolQueryBuilder();
        //设置查询条件
        //查询包含ssh或ssm的数据
        boolBuilder.should(QueryBuilders.termQuery("roomTitle","ssh"));
        boolBuilder.should(QueryBuilders.termQuery("roomTitle","ssm"));
        //查询不包含PHP或C#的数据
        boolBuilder.mustNot(QueryBuilders.termQuery("roomNotice","PHP"));
        boolBuilder.mustNot(QueryBuilders.termQuery("roomNotice","C#"));
        //查询labelName字段包含springBoot和mysql关键词的数据
        boolBuilder.must(QueryBuilders.matchQuery("labelName","springBoot"));
        boolBuilder.must(QueryBuilders.matchQuery("labelName","mysql"));

        builder.query(boolBuilder);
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