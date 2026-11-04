package com.feitu;

import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 *boosting查询
 *  boosting查询可以帮助我们去影响查询后的score（分数，用于排序，分数越高排序越靠前）
 *  positive: 只有匹配上positive查询的内容，才会被放到返回的结果集中
 *  negative: 如果positive查找到的结果中包含negative，就会被降低文档的score
 *  negative_boost：指定系数，必须小于1.0（百分比），用于negative降低文档分数的百分之多少
 *
 *@author LJ
 *@date 2023/11/25
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESBoostingQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";

    @Test
    void query() throws IOException {
        //创建searchRequest
        SearchRequest request = new SearchRequest();
        SearchSourceBuilder builder = new SearchSourceBuilder();
        builder.query(QueryBuilders.boostingQuery(
                //查询的数据roomTitle包含java的放入返回结果集，roomTitle包含java且包含ssh的降低20% score（分数，用于排序，分数越高排序越靠前）
                QueryBuilders.matchQuery("roomTitle","java"),
                QueryBuilders.matchQuery("roomTitle","ssh")
        ).negativeBoost(0.2f));
        request.source(builder);
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            System.out.println(hit.getSourceAsString());
        }
    }

}