package com.feitu;

import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.Operator;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 *es match的操作
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 *@author LJ
 *@date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESMatchQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    /**
     * 查询全部数据
     *
     * @throws IOException
     */
    @Test
    void matchAll() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        builder.query(QueryBuilders.matchAllQuery());
        request.source(builder);
        SearchResponse response=client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }
    /**
     * match查询
     *
     * @throws IOException
     */
    @Test
    void matchField() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        builder.query(QueryBuilders.matchQuery("roomTitle","springboot"));
        request.source(builder);
        SearchResponse response=client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }

    /**
     * match布尔查询（and）
     *
     * @throws IOException
     */
    @Test
    void matchAnd() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //查询内容必须包含'spring','java'两个关键词
        builder.query(QueryBuilders.matchQuery("roomTitle","spring java").operator(Operator.AND));
        request.source(builder);
        SearchResponse response=client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }

    /**
     * match布尔查询（or）
     *
     * @throws IOException
     */
    @Test
    void matchOr() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //查询内容包含'spring'或java'关键词
        builder.query(QueryBuilders.matchQuery("roomTitle","spring java").operator(Operator.OR));
        request.source(builder);
        SearchResponse response=client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }


    /**
     * 多个field(属性)查询
     *
     * @throws IOException
     */
    @Test
    void matchFields() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //一个关键词匹配多个属性
        builder.query(QueryBuilders.multiMatchQuery("spring java","roomTitle","roomNotice"));
        request.source(builder);
        SearchResponse response=client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }
}