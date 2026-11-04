package com.feitu;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.broadcast.domain.es.BroadcastRoomEs;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.delete.DeleteResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.index.IndexResponse;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.action.update.UpdateResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.unit.TimeValue;
import org.elasticsearch.common.xcontent.XContentType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * es文档的操作
 * es的查询默认分页是10条数据
 * from和size属于浅分页 上线条数是1w条数据，意思是from值为1w size值为1也不会查询出来，只会查找前1w条数据
 * @author LJ
 * @date 2023/11/24
 */
@SpringBootTest(classes = FeiTuApplication.class)
public class ESDocTest {
    @Autowired
    private RestHighLevelClient client;
    //索引名
    private String index = "room";
    ObjectMapper mapper = new ObjectMapper();

    /**
     * 创建文档（Json）
     *
     * @throws IOException
     */
    @Test
    void createDocForJson() throws IOException {
        BroadcastRoomEs broadcastRoomEs =
                new BroadcastRoomEs(1l, "spring", 23l, "spring boot", "java", "java ee springboot", "java学习");
        //请求对象
        IndexRequest request = new IndexRequest(index);
        //设置数据id
        request.id(broadcastRoomEs.getRoomId().toString());
        //把对象转成json
        String json = mapper.writeValueAsString(broadcastRoomEs);
        //写入文档
        request.source(json, XContentType.JSON);
        //发送文档创建请求
        IndexResponse response = client.index(request, RequestOptions.DEFAULT);
        System.out.println(response);

    }

    /**
     * 创建文档（map）
     *
     * @throws IOException
     */
    @Test
    void createDocForMap() throws IOException {
        Long id = 2l;
        Map<String, Object> map = new HashMap<>();
        map.put("roomId", id);
        map.put("roomTitle", "javascript");
        map.put("roomCover", "css");
        map.put("roomNotice", "vue");
        map.put("labelName", "html");
        map.put("roomNotes", "css vuehtmljava");
        map.put("guildName", "htmlvue");
        //请求对象
        IndexRequest request = new IndexRequest(index);
        //设置数据id
        request.id(id.toString());
        //写入文档
        request.source(map);
        //发送文档创建请求
        IndexResponse response = client.index(request, RequestOptions.DEFAULT);
        System.out.println(response);

    }

    /**
     * 修改文档
     *
     * @throws IOException
     */
    @Test
    void updateDoc() throws IOException {
        //文档Id
        String docId = "1";
        //更新那个索引的那条数据
        UpdateRequest update = new UpdateRequest(index, docId);
        //更新的内容
        Map<String, Object> map = new HashMap<>();
        map.put("roomTitle", "springcloud");
        update.doc(map);
        //发送更新的内容
        UpdateResponse response = client.update(update, RequestOptions.DEFAULT);
        System.out.println(response);

    }

    /**
     * 删除文档
     *
     * @throws IOException
     */
    @Test
    void deleteDoc() throws IOException {
        DeleteRequest deleteRequest = new DeleteRequest(index, "1");
        DeleteResponse delete = client.delete(deleteRequest, RequestOptions.DEFAULT);
        System.out.println(delete);

    }

    /**
     * 批量添加
     */
    @Test
    void bulkAdd() throws IOException {
        //创建添加数据
        BroadcastRoomEs br1 =
                new BroadcastRoomEs(19l, "ae", 11l, "ps", "cad",
                        "aeprpscad", "aep");

        BroadcastRoomEs br2 =
                new BroadcastRoomEs(20l, "张三", 11l, "科技有限公司", "张三在娱乐科技有限公司上班",
                        "张三想离职", "离职手续很麻烦");

        BroadcastRoomEs br3 =
                new BroadcastRoomEs(21l, "李四", 112l, "幼儿大赛", "李四在天才幼儿园上学",
                        "李四在参加大赛", "获得幼儿大赛第一名");

        BroadcastRoomEs br4 =
                new BroadcastRoomEs(22l, "王五", 121l, "王五来到贫困户救济中心", "看望他的好哥们老刘",
                        "老刘是个贫困户", "王五也想进救济中心");
        //转json
        String s1 = mapper.writeValueAsString(br1);
        String s2 = mapper.writeValueAsString(br2);
        String s3 = mapper.writeValueAsString(br3);
        String s4 = mapper.writeValueAsString(br4);
        //创建批量添加请求
        BulkRequest r = new BulkRequest(index);
        r.add(new IndexRequest().id(br1.getRoomId().toString()).source(s1, XContentType.JSON));
        r.add(new IndexRequest().id(br2.getRoomId().toString()).source(s2, XContentType.JSON));
        r.add(new IndexRequest().id(br3.getRoomId().toString()).source(s3, XContentType.JSON));
        r.add(new IndexRequest().id(br4.getRoomId().toString()).source(s4, XContentType.JSON));
        //发送请求
        BulkResponse bulk = client.bulk(r, RequestOptions.DEFAULT);
        //执行的耗时
        TimeValue took = bulk.getTook();
        System.out.println(bulk);


    }

    /**
     * 批量删除
     */
    @Test
    void bulkDelete() throws IOException {
        BulkRequest r = new BulkRequest(index);
        r.add(new DeleteRequest().id("19"));
        r.add(new DeleteRequest().id("20"));
        r.add(new DeleteRequest().id("21"));
        r.add(new DeleteRequest().id("22"));
        BulkResponse bulk = client.bulk(r, RequestOptions.DEFAULT);
        System.out.println(bulk);
    }
}
