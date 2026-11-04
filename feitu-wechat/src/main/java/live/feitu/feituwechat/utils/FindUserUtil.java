package live.feitu.feituwechat.utils;

import live.feitu.feituwechat.mapper.TopUpMapper;
import live.feitu.feituwechat.model.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Component
public class FindUserUtil {
    @Autowired
    private TopUpMapper topUpMapper;
    public Map<String,Object> find(String s){
        Map<String,Object> result=new HashMap<>();
        if(null==s ||!Pattern.matches("^\\d+$", s)){
            result.put("code", "400");
            result.put("msg", "failed");
            return result;
        }
        if(Pattern.matches("^1[3-9]\\d{9}$", s)){
            UserInfo userInfo=topUpMapper.findUserByPhone(s);
            if(null==userInfo){
                result.put("code", "400");
                result.put("msg","failed");
                return result;
            }
            result.put("code", "200");
            result.put("msg","success");

            String phone=userInfo.getPhoneNumber();
            String front = phone.substring(0, 3);
            String end = phone.substring(7);
            userInfo.setPhoneNumber(front + "****" + end);
            userInfo.set12First(topUpMapper.findFirst12Status(userInfo.getUserId())==1);

            result.put("user",userInfo);
            return result;
        }else {
            UserInfo userInfo=topUpMapper.findUserById(Long.valueOf(s));
            if(null==userInfo){
                result.put("code", "400");
                result.put("msg","failed");

                return result;
            }
            result.put("code", "200");
            result.put("msg","success");

            String phone=userInfo.getPhoneNumber();
            String front = phone.substring(0, 3);
            String end = phone.substring(7);
            userInfo.setPhoneNumber(front + "****" + end);
            userInfo.set12First(topUpMapper.findFirst12Status(userInfo.getUserId())==1);

            result.put("user",userInfo);
            return result;
        }
    }
}
