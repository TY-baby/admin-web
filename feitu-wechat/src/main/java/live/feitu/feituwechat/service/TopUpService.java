package live.feitu.feituwechat.service;

import live.feitu.feituwechat.model.TopUpRecord;
import live.feitu.feituwechat.model.UserInfo;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.LinkedHashMap;

public interface TopUpService {
    int addTopUpOrder(TopUpRecord topUpRecord);
    UserInfo findUserById(Long userId);
    UserInfo findUserByPhone(String phone);
    int addNotify(@Param("orderId") String orderId,@Param("notify") String notyfy);
    LinkedHashMap<String, LinkedHashMap<String, String>> findTopUpConfig();
}
