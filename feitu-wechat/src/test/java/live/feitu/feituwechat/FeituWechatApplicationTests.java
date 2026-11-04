package live.feitu.feituwechat;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.wechat.pay.contrib.apache.httpclient.exception.HttpCodeException;
import com.wechat.pay.contrib.apache.httpclient.exception.NotFoundException;
import live.feitu.feituwechat.config.WechatRabbitConfig;
import live.feitu.feituwechat.service.TopUpService;
import live.feitu.feituwechat.utils.AntiDupeUtil;
import live.feitu.feituwechat.utils.SnowflakeIdWorker;
import live.feitu.feituwechat.utils.WechatPayJsApiHttpUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import live.feitu.feituwechat.config.TopUpConfig;

@SpringBootTest
@Slf4j
class FeituWechatApplicationTests {

    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private TopUpService topUpService;
    @Autowired
    private WechatPayJsApiHttpUtil wechatPayJsApiHttpUtil;

    @Autowired
    private AntiDupeUtil antiDupeUtil;
@SneakyThrows
@Test
    void asfwsfvsfv(){
    ObjectMapper objectMapper1 = new ObjectMapper();
    String json=objectMapper1.writeValueAsString(TopUpConfig.ALL_TOPUPS);
    System.out.println(json);
}
//    @Test
//    void asda(){
//        BigDecimal a = new BigDecimal("0.1");
//        BigDecimal b = new BigDecimal(0.1);
//        BigDecimal c = new BigDecimal(0.1F);
//        BigDecimal d = new BigDecimal(0.1D);
//        BigDecimal e = BigDecimal.valueOf(0.1);
//        BigDecimal f = BigDecimal.valueOf(0.1F);
//        BigDecimal g = BigDecimal.valueOf(0.1D);
//
//        System.out.println("ab"+a.compareTo(b));
//        System.out.println("ac"+a.compareTo(c));
//        System.out.println("ad"+a.compareTo(d));
//        System.out.println("ae"+a.compareTo(e));
//        System.out.println("af"+a.compareTo(f));
//        System.out.println("ag"+a.compareTo(g));
//        System.out.println("a"+a);
//        System.out.println("b"+b);
//        System.out.println("c"+c);
//        System.out.println("d"+d);
//        System.out.println("e"+e);
//        System.out.println("f"+f);
//        System.out.println("g"+g);
//    }

//    @Test
//    void asdfg() {
//        ExecutorService executorService = Executors.newFixedThreadPool(200);
//        for (int i = 0; i < 100; i++) {
//            executorService.submit(() -> {
//                log.info(""+antiDupeUtil.antiDupe("asdfg", "1", 5));
//            });
//        }
//        executorService.shutdown();
//        try {
//            executorService.awaitTermination(3, TimeUnit.SECONDS);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
//    @Test
//    void aaaa(){
//        for (int i = 0; i < 100; i++) {
//            log.info(""+antiDupeUtil.antiDupe("asdfg", "1", 5));
//        }
//    }
//    @Test
//    void asdfgdaesfs(){
//        BigDecimal a=BigDecimal.valueOf(100);
//        BigDecimal b=BigDecimal.valueOf(200);
//        System.out.println(a.add(b));
//        System.out.println(a.max(b));
//        System.out.println(a.max(a));
//        System.out.println(a.min(BigDecimal.valueOf(50)));
//        System.out.println(a.divide(b));
//        System.out.println(a.multiply(b));
//        System.out.println(a.compareTo(b));
//        System.out.println(a.compareTo(BigDecimal.valueOf(100)));
//        System.out.println(a.min(b));
//    }
    @Test
    void qqqqq() {
        try {
            System.out.println(wechatPayJsApiHttpUtil.queryJsApiOrderInfoV3("W1739519576216961024TP"));
        } catch (HttpCodeException e) {
            throw new RuntimeException(e);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        } catch (NotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
//    @Test
//    @SneakyThrows
//    void ttt() {
//        int i = 1;
//        while (true) {
//            try {
//                System.out.println("第" + i + "次尝试");
//                throw new RuntimeException("更新异常");
//            } catch (RuntimeException e) {
//                Thread.sleep(1000);
//                if(i<10){
//                    i++;
//                }else {
//                    break;
//                }
//                continue;
//            }
//        }
//    }
//    @Test
//    void qqq(){
//        System.out.println(topUpService.addNotify("3","{}"));
//        System.out.println(topUpService.addNotify("3","{}"));
//        //        rabbitTemplate.convertAndSend(WechatRabbitConfig.EXCHANGE_NAME, WechatRabbitConfig.ROUTING_KEY, "{\"mchid\":\"1658014886\",\"appid\":\"wxc474eb2487535aa5\",\"out_trade_no\":\"1727967801030737920TP\",\"transaction_id\":\"4200001994202311245800275940\",\"trade_type\":\"JSAPI\",\"trade_state\":\"SUCCESS\",\"trade_state_desc\":\"支付成功\",\"bank_type\":\"CITIC_CREDIT\",\"attach\":\"\",\"success_time\":\"2023-11-24T16:30:09+08:00\",\"payer\":{\"openid\":\"oEdvs6dNNhT5gipO3npnEsAXLgY8\"},\"amount\":{\"total\":1,\"payer_total\":1,\"currency\":\"CNY\",\"payer_currency\":\"CNY\"}}");
//    }


    //    static SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
//    @Autowired
//    private AmqpTemplate rabbitTemplate;
//    @Autowired
//    private TopUpService topUpService;
//    @Test
//    void AAAA(){
//
//        long startTime = System.currentTimeMillis();
//        ExecutorService executorService = Executors.newFixedThreadPool(100);
//        for (int i = 0; i < 1000; i++) {
//            final int times = i;
//            executorService.submit(() -> {
//                Map<String, String> topUp = TopUpConfig.ALL_TOPUPS.get("TopUp_10");
//                String order = idWorker.nextId() + "TP";
//                TopUpRecord topUpRecord = new TopUpRecord();
//                Long userid=72095L;
//                topUpRecord.setUserId(userid);
//                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                Date currentTime = new Date();
//                String formattedTime = sdf.format(currentTime);
//
//                topUpRecord.setRechargeDiamond(Long.valueOf(topUp.get("diamond")));
//                topUpRecord.setRechargeTime(formattedTime);
//                topUpRecord.setOutTradeNo(order);
//                topUpRecord.setTopUpAmount(Long.parseLong(topUp.get("amount")));
//                topUpRecord.setType("4");   //支付类型 1支付宝H5 2支付宝APP 3微信公众号 4测试
//                topUpRecord.setDelFlag(0L);
//                topUpRecord.setState(0L);
//                //存储订单信息
//                topUpService.addTopUpOrder(topUpRecord);
//                //模拟收到支付回调
//                String result="{\"appid\": \"wxc474eb2487535aa5\", \"mchid\": \"1658014886\", \"payer\": {\"openid\": \"oEdvs6dNNhT5gipO3npnEsAXLgY8\"}, \"amount\": {\"total\": 1, \"currency\": \"CNY\", \"payer_total\": 1, \"payer_currency\": \"CNY\"}, \"attach\": \"\", \"bank_type\": \"CITIC_CREDIT\", \"trade_type\": \"JSAPI\", \"trade_state\": \"SUCCESS\", \"out_trade_no\": \""+order+"\", \"success_time\": \"2023-11-22T19:34:14+08:00\", \"transaction_id\": \"4200001995202311220229086038\", \"trade_state_desc\": \"支付成功\"}";
//                //回调发送到队列
//                rabbitTemplate.convertAndSend(WechatRabbitConfig.EXCHANGE_NAME, WechatRabbitConfig.ROUTING_KEY, result);
//                System.out.println(times+" "+order+"成功");
//            });
//            executorService.submit(()->{
//                int m=topUpService.userToAnchor(72095L, BigDecimal.valueOf(10000),72095L,478845L,533725L,BigDecimal.valueOf(8000),"2023-11-22 16:12:56",123456L,0L);
//                System.out.println( times + " completed with status: " + m);
//
//            });
//        }
//
//        executorService.shutdown();
//        try {
//            // Ensure all tasks are executed
//            executorService.awaitTermination(1, TimeUnit.HOURS);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        // Record end time
//        long endTime = System.currentTimeMillis();
//
//        // Calculate and print elapsed time
//        long elapsedTime = endTime - startTime;
//        System.out.println("Test completed in: " + elapsedTime + " milliseconds");
//
//
//
//    }
//    @Test
//    void fasf() {
//        Gson gson = new Gson();
//        String jsonString = gson.toJson(TopUpConfig.ALL_TOPUPS);
//        System.out.println(jsonString);
//        Type type = new TypeToken<Map<String, Map<String, String>>>() {
//        }.getType();
//        Map<String, Map<String, String>> map = gson.fromJson(jsonString, type);
//        System.out.println(map);
//        System.out.println(TopUpConfig.ALL_TOPUPS.equals(map));
//    }
//
//    static SnowflakeIdWorker idWorker = new SnowflakeIdWorker(0, 0);
//    private ExecutorService executorService = Executors.newFixedThreadPool(200);
//
//    @Test
//    void aaa() {
//        for (int i = 0; i < 100; i++) {
//            executorService.submit(() -> {
//                System.out.println(idWorker.nextId());
//            });
//            executorService.submit(() -> {
//                System.out.println(idWorker.nextId());
//            });
//        }
//    }
}
