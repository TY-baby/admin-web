//package com.feitu;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.feitu.board.config.DailyRoomDataConfig;
//import com.feitu.board.utils.RoomRankingUtil;
//import com.feitu.money.config.AliRabbitConfig;
//import com.feitu.money.config.TopUpConfig;
//import com.feitu.money.model.MoneyRechargeRecord;
//import com.feitu.money.service.TopUpService;
//import com.feitu.money.service.UserMoneyService;
//import com.feitu.money.utils.DateTimeUtil;
//import com.feitu.operate.service.DailyTimeService;
//
//import com.feitu.transfer.utils.GongmallApiUtil;
//import com.feitu.transfer.utils.PostUtil;
//import javafx.util.Pair;
//import lombok.SneakyThrows;
//import lombok.extern.slf4j.Slf4j;
//import org.junit.jupiter.api.Test;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.math.BigDecimal;
//import java.util.*;
//
//@SpringBootTest(classes = FeiTuApplication.class)
//@Slf4j
//public class MoneyTest {
////    @Autowired
////    private OrderService orderService;
////    @Test
////    void afdcsf(){
////        System.out.println(orderService.userToMany(
////                237134L,
////                BigDecimal.valueOf(100),
////                390971L,
////                241648L,
////                BigDecimal.valueOf(50),
////                835372L,
////                241648L,
////                BigDecimal.valueOf(20),
////                754709L,
////                241648L,
////                BigDecimal.valueOf(5),
////                464093L,
////                111L
////                ));
////    }
//    @Autowired
//    private DailyTimeService dailyTimeService;
//    @Autowired
//    private RoomRankingUtil roomRankingUtil;
//    @Autowired
//    private RabbitTemplate rabbitTemplate;
//
//    @Test
//    void asdad(){
//        Map<String,Object> map=new HashMap<>();
//        System.out.println(GongmallApiUtil.merchantContractGetList(map));
////        System.out.println(dailyTimeService.createWeeklyRoomRewards());
//    }
//    @Test
//    void sdasdas(){
//        roomRankingUtil.addOrUpdateUserWealth(237134L,464093L,new BigDecimal(500));
//        roomRankingUtil.addOrUpdateUserWealth(237134L,464093L,new BigDecimal(1314));
//        roomRankingUtil.addOrUpdateAnchorCharm(558459L,464093L,new BigDecimal(500));
//        roomRankingUtil.addOrUpdateAnchorCharm(558459L,464093L,new BigDecimal(1314));
//        roomRankingUtil.addOrUpdateUserWealth(237134L,464093L,new BigDecimal(888));
//        roomRankingUtil.addOrUpdateUserWealth(237134L,464093L,new BigDecimal(100));
//        roomRankingUtil.addOrUpdateAnchorCharm(999999L,464093L,new BigDecimal(888));
//        roomRankingUtil.addOrUpdateAnchorCharm(999999L,464093L,new BigDecimal(100));
//        roomRankingUtil.addOrUpdateUserWealth(428185L,464093L,new BigDecimal(1000));
//        roomRankingUtil.addOrUpdateUserWealth(428185L,464093L,new BigDecimal(50));
//        roomRankingUtil.addOrUpdateAnchorCharm(999999L,464093L,new BigDecimal(1000));
//        roomRankingUtil.addOrUpdateAnchorCharm(999999L,464093L,new BigDecimal(50));
//    }
//    @Test
//    void adfgadsg(){
//        rabbitTemplate.convertAndSend(DailyRoomDataConfig.EXCHANGE_NAME, DailyRoomDataConfig.ROUTING_KEY, "CreateDailyRoomData");
////        rabbitTemplate.convertAndSend(WeeklyRoomRewardsConfig.EXCHANGE_NAME, WeeklyRoomRewardsConfig.ROUTING_KEY, "CreateWeeklyRoomRewards");
//    }
//    @Test
//    void asdfdf(){
//        Pair<Long,Long> a=new Pair<>(1L,1L);
//        System.out.println(dailyTimeService.temporarily());
//    }
//    @SneakyThrows
//    @Test
//    void adgvsv(){
//        ObjectMapper objectMapper1 = new ObjectMapper();
//        String json=objectMapper1.writeValueAsString(TopUpConfig.ALL_TOPUPS);
//        System.out.println(json);
//        ObjectMapper objectMapper2 = new ObjectMapper();
//        TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>> typeRef
//                = new TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>>() {};
//        LinkedHashMap<String, LinkedHashMap<String, String>> deserializedMap = objectMapper2.readValue(json, typeRef);
//
//        System.out.println(deserializedMap);
//        System.out.println(TopUpConfig.ALL_TOPUPS.equals(deserializedMap));
//
//    }
//    @Autowired
//    private TopUpService topUpService;
//    @Test
//    void asddsf(){
//        System.out.println(topUpService.findTopUpConfig());
//        System.out.println(topUpService.findTopUpConfig().get("TopUp_1"));
//        System.out.println(topUpService.findTopUpConfig().get("TopUp_9"));
//    }
//    @Autowired
//    private UserMoneyService userMoneyService;
//    @Test
//    void afwser(){
//        List<MoneyRechargeRecord> list = userMoneyService.userTopUpQuery(637630810L, 1L, 0, 20);
//        System.out.println(list == null || list.isEmpty());
//        System.out.println(list);
//    }
//    @Test
//    void afdsa(){
//        rabbitTemplate.convertAndSend(AliRabbitConfig.EXCHANGE_NAME, AliRabbitConfig.ROUTING_KEY, "{\"app_id\": \"2021004127624509\", \"charset\": \"utf-8\", \"subject\": \"120兔币\", \"version\": \"1.0\", \"buyer_id\": \"2088722571180151\", \"trade_no\": \"2023123022001480151444901105\", \"notify_id\": \"2023123001222230715080151495204649\", \"seller_id\": \"2088741398137869\", \"gmt_create\": \"2023-12-30 23:07:14\", \"auth_app_id\": \"2021004127624508\", \"gmt_payment\": \"2023-12-30 23:07:15\", \"notify_time\": \"2023-12-30 23:07:15\", \"notify_type\": \"trade_status_sync\", \"out_trade_no\": \"A1740977545056092160TP\", \"point_amount\": \"0.00\", \"seller_email\": \"19950813230@163.com\", \"total_amount\": \"12.00\", \"trade_status\": \"TRADE_SUCCESS\", \"buyer_logon_id\": \"187****7420\", \"fund_bill_list\": \"[{\\\"amount\\\":\\\"12.00\\\",\\\"fundChannel\\\":\\\"ALIPAYACCOUNT\\\"}]\", \"invoice_amount\": \"12.00\", \"receipt_amount\": \"12.00\", \"buyer_pay_amount\": \"12.00\"}");
//    }
//    @Test
//    void afgersag(){
//        Map<String,Object>map=new HashMap<>();
//        System.out.println(PostUtil.doPost("http://127.0.0.1:8080/titivate/shop/paymentAttire/140364981/erjnjkl1789u22354pj5tmnl2k3hj45",map));
//    }
//    @Test
//    void example(int i){
//        System.out.println(i);
//    }
//    @Test
//    void gars(){
//        System.out.println(DateTimeUtil.getMonthEverydayStartEndTimes());
//    }
//}
