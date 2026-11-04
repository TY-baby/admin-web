package com.feitu;

import org.assertj.core.util.Arrays;
import org.elasticsearch.action.search.*;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;

/**
 * 深分页查询（）
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 *
 * @author LJ
 * @date 2023/11/25
 */

/**
 * from+size在ES查询数据的方式：
 *  第一步先将用户指定的关键词进行分词
 *  第二步将词汇去分词库中进行检索，得到多个文档的id
 *  第三步去各个分片中去拉取指定的全部数据，耗时较长
 *  第四步将数据根据score进行排序，耗时长
 *  第五步根据from的值，将查询到的数据舍弃一部分
 *  第六步返回结果
 * scroll+size在ES查询数据的方式（不适合做实时查询）
 *  第一步先将用户指定的关键词进行分词
 *  第二步将词汇去分词库中进行检索，得到多个文档的id
 *  第三步将文档的id存放在ES的上下文中
 *  第四步根据你指定的size的个数去ES中检索指定个数的数据，拿完数据的文档id，会从上下文中移除
 *  第五步如果需要下一页数据，直接去ES的上下文中，找后去内容
 *  第六步循环第四部和第五步
 */

@SpringBootTest(classes = FeiTuApplication.class)
public class ESScrollQueryTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";

    /**
     * java实现scroll分页
     *
     * @throws IOException
     */
    @Test
    void scroll() throws IOException {
        SearchRequest request = new SearchRequest(index);
        //指定id在ES上下文中的生存时间
        request.scroll(TimeValue.timeValueMillis(1l));
        SearchSourceBuilder builder = new SearchSourceBuilder();
        builder.size(2);
        //设置查询条件
        builder.query(QueryBuilders.matchAllQuery());
        //执行操作
        request.source(builder);
        SearchResponse search = client.search(request, RequestOptions.DEFAULT);
        // 获取分页Id
        String scrollId = search.getScrollId();
        // 获取第一页数据
        SearchHit[] hits = search.getHits().getHits();
        //输出结果
        for (SearchHit hit : hits) {
            System.out.println(hit.getSourceAsString());
        }
        //循环获取下一页数据
        while (true) {
            SearchScrollRequest scrollRequest = new SearchScrollRequest(scrollId);
            //指定id在ES上下文中的生存时间
            scrollRequest.scroll(TimeValue.timeValueMillis(1l));
            SearchResponse scroll = client.scroll(scrollRequest, RequestOptions.DEFAULT);
            SearchHit[] vals = scroll.getHits().getHits();
            if (Arrays.isNullOrEmpty(vals)) {
                System.out.println("已没有数据");
                break;
            } else {
                System.out.println("=====下一页数据=====");
                for (SearchHit val : vals) {
                    System.out.println(val);
                }
            }
        }
        //清除ES上下文中的scroll
        //创建ClearScrollRequest
        ClearScrollRequest clearScrollRequest = new ClearScrollRequest();
        //指定scroll_id
        clearScrollRequest.addScrollId(scrollId);
        //清除数据
        ClearScrollResponse clearScrollResponse = client.clearScroll(clearScrollRequest, RequestOptions.DEFAULT);
        //输出结果
        System.out.println(clearScrollResponse);
    }
}