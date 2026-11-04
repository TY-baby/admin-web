package live.feitu.feituwechat.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import live.feitu.feituwechat.mapper.TopUpMapper;
import live.feitu.feituwechat.model.TopUpRecord;
import live.feitu.feituwechat.model.UserInfo;
import live.feitu.feituwechat.service.TopUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;


@Service
public class TopUpServiceImpl implements TopUpService {
    @Autowired
    private TopUpMapper topUpMapper;

    @Override
    public int addTopUpOrder(TopUpRecord topUpRecord) {
        return topUpMapper.addTopUpOrder(topUpRecord);
    }

    @Override
    public UserInfo findUserById(Long userId) {
        return topUpMapper.findUserById(userId);
    }

    @Override
    public UserInfo findUserByPhone(String phone) {
        return topUpMapper.findUserByPhone(phone);
    }

    @Override
    public int addNotify(String orderId, String notyfy) {
        try {
            topUpMapper.addNotify(orderId, notyfy);
            return 1;
        }catch (DuplicateKeyException e){
            return 0;
        }
    }
    @Override
    public LinkedHashMap<String, LinkedHashMap<String, String>> findTopUpConfig() {
        String json=topUpMapper.findTopUpConfig();
        ObjectMapper objectMapper = new ObjectMapper();
        LinkedHashMap<String, LinkedHashMap<String, String>> result;
        TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>> typeRef
                = new TypeReference<LinkedHashMap<String, LinkedHashMap<String, String>>>() {};
        try {
            result = objectMapper.readValue(json, typeRef);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
