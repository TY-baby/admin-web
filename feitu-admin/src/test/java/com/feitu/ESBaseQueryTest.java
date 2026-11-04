package com.feitu;

import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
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
 * es 其他查询
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 *
 * @author LJ
 * @date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESBaseQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";

    /**
     * 根据id查询
     *
     * @throws IOException
     */
    @Test
    void findById() throws IOException {
        //创建GetRequest
        GetRequest request = new GetRequest(index, "1");
        //执行操作
        GetResponse response = client.get(request, RequestOptions.DEFAULT);
        //输出结果
        String val = response.getSourceAsString();
        System.out.println(val);

    }

    /**
     * 根据ids查询
     *
     * @throws IOException
     */
    @Test
    void ids() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        builder.query(QueryBuilders.idsQuery().addIds("1", "2", "3"));
        //执行操作
        SearchRequest source = request.source(builder);
        SearchResponse search = client.search(source, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }

    }
//（以下查询效率相对比较低，业务有效率要求时，避免去使用）
    /**
     * prefix查询(前缀查询)
     *
     * @throws IOException
     */
    @Test
    void prefix() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件
        builder.query(QueryBuilders.prefixQuery("roomTitle", "spr"));
        //执行操作
        SearchRequest source = request.source(builder);
        SearchResponse search = client.search(source, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }

    }

    /**
     * fuzzy查询(模糊查询)我们输入字符的大概（比如出现错别字），es就可以去根据输入的内容大概去匹配一下结果
     *
     * @throws IOException
     */
    @Test
    void fuzzy() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件prefixLength指定前面几个字符不允许出现错误
        builder.query(QueryBuilders.fuzzyQuery("roomTitle", "spr ing boot").prefixLength(2));
        //执行操作
        request.source(builder);
        SearchResponse search = client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }

    }

    /**
     * wildcard(通配符)查询 #可以使用*（匹配任意多个字符）和？（匹配一个字符）指定通配符和占位符
     *
     * @throws IOException
     */
    @Test
    void wildcard() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //设置查询条件prefixLength指定前面几个字符不允许出现错误
        builder.query(QueryBuilders.wildcardQuery("roomTitle", "spring*"));
        //执行操作
        request.source(builder);
        SearchResponse search = client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }

    }

    /**
     * range范围查询（指针对数值型）
     *
     * @throws IOException
     */
    @Test
    void range() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        //#数值型属性 gt（大于），gte（大于等于），lt（小于），lte（小于等于）
        builder.query(QueryBuilders.rangeQuery("roomId").gt(7).lte(10));
        //执行操作
        request.source(builder);
        SearchResponse search = client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }

    /**
     * regexp正则表达式匹配
     *
     * @throws IOException
     */
    @Test
    void regexp() throws IOException {
        SearchRequest request = new SearchRequest(index);
        SearchSourceBuilder builder = new SearchSourceBuilder();
        builder.query(QueryBuilders.regexpQuery("mobile","136[0-9]{8}"));
        //执行操作
        request.source(builder);
        SearchResponse search = client.search(request, RequestOptions.DEFAULT);
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit);
        }
    }


}