package com.feitu;

import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 * es Hlighlight高亮
 *
 * @author LJ
 * @date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESHighlightFieldsQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";

    /**
     * 过滤掉条件的数据
     *
     * @author LJ
     * @date 2023/11/25
     */
    @Test
    void query() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        builder.query(QueryBuilders.matchQuery("roomTitle","springboot"));
        //设置高亮条件
        HighlightBuilder highlightBuilder = new HighlightBuilder();
        //设置需要高亮的字段，和查询结果字体大小
        highlightBuilder.field("roomTitle",10);
        highlightBuilder.preTags("<font color='red'>");
        highlightBuilder.postTags("</font>");
        builder.highlighter(highlightBuilder);
        request.source(builder);
        SearchResponse response = client.search(request, RequestOptions.DEFAULT);
        //获取命中结果（hits）
        SearchHit[] hits = response.getHits().getHits();
        for (SearchHit hit : hits) {
            //获取结果集
            HighlightField roomTitle = hit.getHighlightFields().get("roomTitle");
            System.out.println(roomTitle);
        }
    }
}