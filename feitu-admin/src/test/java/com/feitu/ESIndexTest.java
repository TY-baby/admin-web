package com.feitu;

import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.action.support.master.AcknowledgedResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.common.xcontent.XContentBuilder;
import org.elasticsearch.common.xcontent.json.JsonXContent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
/**
 *es索引的操作
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 *@author LJ
 *@date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESIndexTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    /**
     * 创建索引
     *
     * @throws IOException
     */
    @Test
    void createIndex() throws IOException {
        //创建配置文件
        Settings settings = Settings.builder()
                //创建分片
                .put("number_of_shards", 5)
                //创建备份
                .put("number_of_replicas", 1)
                .build();
        //进行索引属性策略管理
//        XContentBuilder mappings = JsonXContent.contentBuilder()
//                .startObject()
//                //参数
//                .startObject("properties")
//                //实体属性名称
//                .startObject("id")
//                .field("type", "keyword")
//                .endObject()
//                //实体属性名称
//                .startObject("name")
//                .field("type", "text")
//                .field("analyzer", "ik_max_word")
//                .endObject()
//                //实体属性名称
//                .startObject("age")
//                .field("type", "integer")
//                .endObject()
//                //实体属性名称
//                .startObject("creatime")
//                .field("type", "date")
//                .field("format", "yyyy-MM-dd")
//                .endObject()
//                //参数结尾
//                .endObject()
//
//                .endObject();


        XContentBuilder mappings = JsonXContent.contentBuilder()
                .startObject()
                    //参数
                    .startObject("properties")
                    //房间标题
                    .startObject("roomId")
                    .field("type", "keyword")
                    .endObject()
                    //房间封面
                    .startObject("roomCover")
                    .field("type", "text")
                    .field("analyzer", "ik_max_word")
                    .endObject()
                    //公告
                    .startObject("roomNotice")
                    .field("type", "text")
                    .field("analyzer", "ik_max_word")
                    .endObject()
                    //标签
                    .startObject("labelName")
                    .field("type", "text")
                    .field("analyzer", "ik_max_word")
                    .endObject()
                    //备注信息
                    .startObject("roomNotes")
                    .field("type", "text")
                    .field("analyzer", "ik_max_word")
                    .endObject()
                    //公会名称
                    .startObject("guildName")
                    .field("type", "text")
                    .field("analyzer", "ik_max_word")
                    .endObject()
                //参数结尾
                .endObject()

                .endObject();


        //new创建索引请求对象
        CreateIndexRequest request = new CreateIndexRequest(index).settings(settings).mapping(mappings);
        //发送请求，返回响应对象(请求体、请求方式（默认）)
        CreateIndexResponse response = client.indices().create(request, RequestOptions.DEFAULT);
        //响应结果成功还是失败
        boolean acknowledged = response.isAcknowledged();
        System.out.println(acknowledged);

    }

    @Test
    void createIndex1() throws IOException {
        //创建配置文件
        Settings settings = Settings.builder()
                //创建分片
                .put("number_of_shards", 5)
                //创建备份
                .put("number_of_replicas", 1)
                .build();
        XContentBuilder mappings = JsonXContent.contentBuilder();
        mappings.startObject();
                //参数
        mappings .startObject("properties");
                //房间标题
        mappings.startObject("roomId");
        mappings.field("type", "keyword");
        mappings.endObject();
                //房间封面
        mappings.startObject("roomCover");
        mappings.field("type", "text");
        mappings.field("analyzer", "ik_max_word");
        mappings.endObject();
                //公告
        mappings.startObject("roomNotice");
        mappings.field("type", "text");
        mappings.field("analyzer", "ik_max_word");
        mappings.endObject();
                //标签
        mappings.startObject("labelName");
        mappings.field("type", "text");
        mappings.field("analyzer", "ik_max_word");
        mappings.endObject();
                //备注信息
        mappings.startObject("roomNotes");
        mappings.field("type", "text");
        mappings.field("analyzer", "ik_max_word");
        mappings.endObject();
                //公会名称
        mappings.startObject("guildName");
        mappings.field("type", "text");
        mappings.field("analyzer", "ik_max_word");
        mappings.endObject();
                //参数结尾
        mappings.endObject();

        mappings.endObject();


        //new创建索引请求对象
        CreateIndexRequest request = new CreateIndexRequest(index).settings(settings).mapping(mappings);
        //发送请求，返回响应对象(请求体、请求方式（默认）)
        CreateIndexResponse response = client.indices().create(request, RequestOptions.DEFAULT);
        //响应结果成功还是失败
        boolean acknowledged = response.isAcknowledged();
        System.out.println(acknowledged);

    }

    /**
     * 检测索引是否存在
     */
    @Test
    public void existIndex() throws IOException {
        //new查看索引请求对象
        GetIndexRequest request = new GetIndexRequest(index);
        //查看索引是否存在
        boolean exists = client.indices().exists(request, RequestOptions.DEFAULT);
        System.out.println(exists);
    }

    /**
     * 删除索引
     */
    @Test
    public void deleteIndex() throws IOException {
        //new删除索引请求对象
        DeleteIndexRequest request = new DeleteIndexRequest(index);
        //发送请求，返回响应对象(请求体、请求方式（默认）)
        AcknowledgedResponse delete = client.indices().delete(request, RequestOptions.DEFAULT);
        //查看删除结果
        boolean acknowledged = delete.isAcknowledged();
        System.out.println(acknowledged);

    }


}