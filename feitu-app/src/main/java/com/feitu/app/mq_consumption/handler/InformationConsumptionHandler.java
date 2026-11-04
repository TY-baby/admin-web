package com.feitu.app.mq_consumption.handler;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.app.constant.UserInformationConstants;
import com.feitu.app.domain.SysUserInformationLog;
import com.feitu.app.service.SysUserInformationLogService;
import com.feitu.app.utils.ADateUtils;
import com.feitu.board.utils.RankingUtil;
import com.feitu.common.constant.CacheConstants;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.sensitive.NickNameUtils;
import com.feitu.common.utils.BaiduAuditUtil;
import com.feitu.common.utils.StringUtils;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.system.domain.vo.InformationMQ;
import com.feitu.system.service.SysUserInformationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/17 18:07
 * \* Description:
 * \ 百度检测个人信息审核，消费者
 */
@Component
@Slf4j
public class InformationConsumptionHandler {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private RankingUtil rankingUtil;

    @Autowired
    private RedisCache redisCache;

    @Resource
    private RedisTemplate<String, Long> redisTemplate;

    @Autowired
    private AppTokenService appTokenService;

    @Autowired
    private SysUserInformationLogService sysUserInformationLogService;


    /***
     *	\* @param informationMQ 审核个人信息对象
     *  \* @Date 2023/11/24 10:57
     *  \* @Author Predator
     *  \* @Description
     *  \* 审核的个人信息 并修改
     **/
//    @RabbitListener(bindings = @QueueBinding(
//            value = @Queue(name = RabbitMqConfig.INFORMATION_DETECTION_QUEUE, durable = "true", arguments = {
//                    @Argument(name = "x-dead-letter-exchange", value = RabbitTemplateConfig.DEAD_LETTER_EXCHANGE), //指定一下死信交换机
//                    @Argument(name = "x-dead-letter-routing-key", value = "deadletter.queuea.a.information"),  //指定死信交换机的路由key
//            }),
//            exchange = @Exchange(name = RabbitMqConfig.INFORMATION_EXCHANGE, type = ExchangeTypes.TOPIC,
//                    ignoreDeclarationExceptions = "true"),
//            key = {RabbitMqConfig.INFORMATION_ROUTING_KEY}))
//    @Transactional
    public void checkInformation(InformationMQ informationMQ) {
        //获取redis缓存对象
        LoginUser loginUser = redisCache.getCacheObject(CacheConstants.APP_LOGIN_TOKEN_KEY + informationMQ.getToken());

        //日志修改对象
        SysUserInformationLog sysUserInformationLog = new SysUserInformationLog(informationMQ);

        //昵称次数限制记录标记位
        boolean nickFlag = false;

        Map<String, Object> stringObjectMap = null;

        //审核昵称
        String nickName = informationMQ.getNickName();
        if (CharSequenceUtil.isNotEmpty(nickName)) {
            //取出汉字审核
            String nick = NickNameUtils.reduceSymbol(nickName);
            if (CharSequenceUtil.isNotEmpty(nick)) {
                try {
                    stringObjectMap = BaiduAuditUtil.textCensor(nick);

                    //判断审核结果
                    notNull(stringObjectMap);

                    if (Boolean.FALSE.equals(stringObjectMap.get("success"))) {
                        //审核失败修改用户昵称
                        informationMQ.setNickName(null);
                        sysUserInformationLog.setReason("昵称内容违规！");
                    } else { //审核成功增加修改标志位
                        nickFlag = true;
                    }
                } catch (Exception e) {
                    //保存退出
                    saveLog(sysUserInformationLog, e);
                    throw new BusinessException(500, e.getMessage());
                }
            } else {
                //修改标志位
                nickFlag = true;
            }

        }


        //审核头像
        String avatar = informationMQ.getAvatar();
        if (CharSequenceUtil.isNotEmpty(avatar)) {
            try {
                stringObjectMap = BaiduAuditUtil.imgCensor(avatar);
                //判断审核结果
                notNull(stringObjectMap);

                if (stringObjectMap != null & Boolean.FALSE.equals(stringObjectMap.get("success"))) { //审核失败进入加入默认头像
                    informationMQ.setAvatar(null); //不修改
                    sysUserInformationLog.setReason("头像内容违规！");
                }
            } catch (Exception e) {
                saveLog(sysUserInformationLog, e);
                throw new BusinessException(500, e.getMessage());
            }
        }

        //相册
        String[] albums = informationMQ.getAlbums();
        if (ObjectUtil.isNotEmpty(albums)) {
            try {
//                //获取ablum相册对象
                String album = loginUser.getSysUserApp().getSysUserInformation().getAlbum();

                if (CharSequenceUtil.isNotEmpty(album)) { //有相册上传审核
                    //筛选相册中增加的图片
                    stringObjectMap = BaiduAuditUtil.censor(null, Arrays.stream(albums).
                            filter(a -> !album.contains(a)).collect(Collectors.toList()));
                } else { //没相册上产审核
                    stringObjectMap = BaiduAuditUtil.censor(null, Arrays.stream(albums).collect(Collectors.toList()));
                }

                notNull(stringObjectMap);

                //判断审核结果
                if (stringObjectMap != null & Boolean.FALSE.equals(stringObjectMap.get("success"))) { //审核失败相册
                    //不修改
                    informationMQ.setAlbum(null);
                    sysUserInformationLog.setReason("相册内容违规！");
                } else {
                    informationMQ.setAlbum(StringUtils.join(albums, ","));
                }
            } catch (Exception e) {
                //保存退出
                saveLog(sysUserInformationLog, e);
                throw new BusinessException(500, e.getMessage());
            }
        }

        //个人介绍
        String signature = NickNameUtils.reduceSymbol(informationMQ.getSignature());
        if (CharSequenceUtil.isNotEmpty(signature)) {
            try {
                stringObjectMap = BaiduAuditUtil.textCensor(signature);
                //判断审核结果
                notNull(stringObjectMap);

                if (stringObjectMap != null & Boolean.FALSE.equals(stringObjectMap.get("success"))) {
                    informationMQ.setSignature(null);
                    sysUserInformationLog.setReason("个人介绍内容违规！");
                }
            } catch (Exception e) {
                //保存退出
                saveLog(sysUserInformationLog, e);
                throw new BusinessException(500, e.getMessage());
            }

        }

        //判定数据为null
        if (sysUserInformationService.mqUpdateById(informationMQ)) {
            //对修改姓名次数统计
            if (nickFlag) {
                String key = UserInformationConstants.NICKNAME_LIMITATION + loginUser.getUserId();
                //TODO:非原子操作
                redisTemplate.opsForValue().increment(key, 1);
                //过期
                redisTemplate.expire(key, ADateUtils.getTomorrowsTime(), TimeUnit.SECONDS);
            }

            //查询新的数据
            SysUserInformation userInformation = sysUserInformationService.getById(informationMQ.getId());
            //刷新token
            loginUser.getSysUserApp().setSysUserInformation(userInformation);
            appTokenService.refreshToken(loginUser);
            log.info("修改个人信息审核成功，刷新token成功");

        }

        //日志
        saveLog(sysUserInformationLog, null);
    }

    /**
     * @param sysUserInformationLog 日志对象
     * @Date 2024/1/8 14:18
     * @Author Predator
     * @Description 保存修改日志
     **/
    public void saveLog(SysUserInformationLog sysUserInformationLog, Exception e) {
        if (ObjectUtil.isNotEmpty(e)) {
            //添加错误原因
            sysUserInformationLog.setReason("审核违规：" + e.getMessage());
            sysUserInformationLog.setDelFlag("1");
        }
        //修改+审核日志
        if (!sysUserInformationLogService.saveLog(sysUserInformationLog)) {
            log.info("修改个人信息审核日志记录丢失" + sysUserInformationLog);
        }
    }

    /**
     * @param stringObjectMap 审核结果对象
     * @Date 2024/1/8 14:42
     * @Author Predator
     * @Description 判断审核结果
     **/
    public void notNull(Map<String, Object> stringObjectMap) {
        if (ObjectUtil.isEmpty(stringObjectMap)) {
            throw new BaseException("审核结果为 null");
        }
        if (!(boolean) stringObjectMap.get("success")) {
            throw new BusinessException(500, (String) stringObjectMap.get("message"));
        }
    }

}
