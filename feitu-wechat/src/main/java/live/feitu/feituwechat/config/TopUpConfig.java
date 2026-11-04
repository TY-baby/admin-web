package live.feitu.feituwechat.config;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 充值套餐
 */
public class TopUpConfig {

    public static final Map<String, Map<String, String>> ALL_TOPUPS = new LinkedHashMap<>();

    static {
        Map<String, String> topUp1 = new HashMap<>();
        topUp1.put("price", "1200");
        topUp1.put("diamond", "120");
        topUp1.put("name", "120兔币");
        topUp1.put("amount","12");
        ALL_TOPUPS.put("TopUp_1", topUp1);

        Map<String, String> topUp2 = new HashMap<>();
        topUp2.put("price", "3000");
        topUp2.put("diamond", "300");
        topUp2.put("name", "300兔币");
        topUp2.put("amount","30");
        ALL_TOPUPS.put("TopUp_2", topUp2);

        Map<String, String> topUp3 = new HashMap<>();
        topUp3.put("price", "6800");
        topUp3.put("diamond", "680");
        topUp3.put("name", "680兔币");
        topUp3.put("amount","68");
        ALL_TOPUPS.put("TopUp_3", topUp3);

        Map<String, String> topUp4 = new HashMap<>();
        topUp4.put("price", "9800");
        topUp4.put("diamond", "980");
        topUp4.put("name", "980兔币");
        topUp4.put("amount","98");
        ALL_TOPUPS.put("TopUp_4", topUp4);

        Map<String, String> topUp5 = new HashMap<>();
        topUp5.put("price", "19800");
        topUp5.put("diamond", "1980");
        topUp5.put("name", "1980兔币");
        topUp5.put("amount","198");
        ALL_TOPUPS.put("TopUp_5", topUp5);

        Map<String, String> topUp6 = new HashMap<>();
        topUp6.put("price", "29800");
        topUp6.put("diamond", "2980");
        topUp6.put("name", "2980兔币");
        topUp6.put("amount","298");
        ALL_TOPUPS.put("TopUp_6", topUp6);

        Map<String, String> topUp7 = new HashMap<>();
        topUp7.put("price", "59800");
        topUp7.put("diamond", "5980");
        topUp7.put("name", "5980兔币");
        topUp7.put("amount","598");
        ALL_TOPUPS.put("TopUp_7", topUp7);

        Map<String, String> topUp8 = new HashMap<>();
        topUp8.put("price", "99800");
        topUp8.put("diamond", "9980");
        topUp8.put("name", "9980兔币");
        topUp8.put("amount","998");
        ALL_TOPUPS.put("TopUp_8", topUp8);

        Map<String, String> topUp9 = new HashMap<>();
        topUp9.put("price", "299800");
        topUp9.put("diamond", "29980");
        topUp9.put("name", "29980兔币");
        topUp9.put("amount","2998");
        ALL_TOPUPS.put("TopUp_9", topUp9);
        //TODO 测试套餐
        Map<String, String> topUp10 = new HashMap<>();
        topUp10.put("price", "1");
        topUp10.put("diamond", "29980");
        topUp10.put("name", "29980兔币");
        topUp10.put("amount","1");
        ALL_TOPUPS.put("TopUp_10", topUp10);
    }
}