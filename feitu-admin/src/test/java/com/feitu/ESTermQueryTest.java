package com.feitu;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.broadcast.domain.es.BroadcastRoomEs;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *term查询（"查询条件不做分词"）
 *
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 *@author LJ
 *@date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESTermQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    ObjectMapper mapper = new ObjectMapper();
    @Test
    public void term() throws IOException {
        //创建查询请求的对象
        SearchRequest search = new SearchRequest(index);
        //查询条件构造器
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        builder.query(QueryBuilders.termQuery("roomTitle","spring"));
        //分页起始条数
        builder.from(0);
        //取几条数据(默认查10条数据)
        builder.size(5);
        search.source(builder);
        //执行查询
        SearchResponse response = client.search(search, RequestOptions.DEFAULT);
        //获取查询结果
        SearchHit[] hits = response.getHits().getHits();
        //将查询结果转换成map
        List< Map<String, Object>> maps=new ArrayList<>();
        for (SearchHit hit : hits) {
            maps.add(hit.getSourceAsMap());
        }
        System.out.println(maps.toString());
        //将查询结果转换成Jsong再处理成对象
        List<BroadcastRoomEs> list=new ArrayList<>();
        for (SearchHit hit : hits) {
            String json = hit.getSourceAsString();
            list.add(mapper.readValue(json, BroadcastRoomEs.class)) ;
        }
        System.out.println(list.toString());
    }


    @Test
    public void terms() throws IOException {
        //创建查询请求的对象
        SearchRequest search = new SearchRequest(index);
        //查询条件构造器
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        builder.query(QueryBuilders.termsQuery("roomTitle","spring","java","springboot"));
        //分页起始条数
        builder.from(0);
        //取几条数据
        builder.size(5);
        search.source(builder);
        //执行查询
        SearchResponse response = client.search(search, RequestOptions.DEFAULT);
        //获取查询结果
        SearchHit[] hits = response.getHits().getHits();
        //将查询结果转换成map
        List< Map<String, Object>> maps=new ArrayList<>();
        for (SearchHit hit : hits) {
            maps.add(hit.getSourceAsMap());
        }
        System.out.println(maps.toString());
        //将查询结果转换成Jsong再处理成对象
        List<BroadcastRoomEs> list=new ArrayList<>();
        for (SearchHit hit : hits) {
            String json = hit.getSourceAsString();
            list.add(mapper.readValue(json, BroadcastRoomEs.class)) ;
        }
        System.out.println(list.toString());
    }

}
