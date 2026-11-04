package live.feitu.feituwechat.mapper;

import live.feitu.feituwechat.model.TopUpRecord;
import live.feitu.feituwechat.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface TopUpMapper {
    int addTopUpOrder(TopUpRecord topUpRecord);
    UserInfo findUserById(Long userId);
    UserInfo findUserByPhone(String phone);
    int addNotify(@Param("orderId") String orderId,@Param("notify") String notyfy);
    String findTopUpConfig();
    int findFirst12Status(@Param("userId")Long userId);

}
