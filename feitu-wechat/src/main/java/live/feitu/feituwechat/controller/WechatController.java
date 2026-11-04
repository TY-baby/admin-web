package live.feitu.feituwechat.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import live.feitu.feituwechat.config.TopUpConfig;
import live.feitu.feituwechat.config.WechatConfig;
import live.feitu.feituwechat.model.UserInfo;
import live.feitu.feituwechat.utils.FindUserUtil;
import live.feitu.feituwechat.utils.SnowflakeIdWorker;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


@Controller
@Slf4j
@RequestMapping("/api/wechat")
public class WechatController {
    @GetMapping("/home")
    public ResponseEntity<String> home() {
        return ResponseEntity.status(302).header("Location", WechatConfig.LOGIN_URL).build();
    }
    @GetMapping("/app")
    public String app(@RequestParam String code, HttpSession session, HttpServletResponse response) {
        RestTemplate restTemplate = new RestTemplate();
        String url = String.format(WechatConfig.GET_USER_INFO_ACCESS_TOKEN_URL, code);

        ResponseEntity<String> request = restTemplate.getForEntity(url, String.class);

        if (request.getStatusCode().is2xxSuccessful()) {
            String responseBody = request.getBody();

            try {
                ObjectMapper objectMapper = new ObjectMapper();
                Map<String, Object> result = objectMapper.readValue(responseBody, Map.class);

                if (result != null && result.containsKey("openid")) {
                    String openid = (String) result.get("openid");

                    session.setAttribute("openid", openid);
                    try {
                        response.sendRedirect("http://pay.mfeitu.live/api/wechat/index");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException("发生异常");
            }
        }
        return null;
    }
    @RequestMapping("/index")
    public String index(HttpSession session, HttpServletResponse response){
//        String openid=null;
//        try {
//           openid = session.getAttribute("openid").toString();
//        }catch (NullPointerException e){
//            try {
//                response.sendRedirect("http://pay.mfeitu.live/api/wechat/home");
//                return null;
//            } catch (IOException ex) {
//                throw new RuntimeException(ex);
//            }
//        }

//        log.info("登录用户"+openid);
        return "payment.html";
    }

//    @RequestMapping("/indexBrowser")
//    public String h5(){
////        String openid=null;
////        try {
////            openid = session.getAttribute("openid").toString();
////        }catch (NullPointerException e){
////            try {
////                response.sendRedirect("http://pay.mfeitu.live/api/wechat/home");
////                return null;
////            } catch (IOException ex) {
////                throw new RuntimeException(ex);
////            }
////        }
//
//        log.info("H5访问请求");
//        return "payment.html";
//    }
}
