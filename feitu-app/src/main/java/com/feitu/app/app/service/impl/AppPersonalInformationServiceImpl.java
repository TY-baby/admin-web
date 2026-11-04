package com.feitu.app.app.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.app.app.service.AppPersonalInformationService;
import com.feitu.app.app.service.FeituFriendService;
import com.feitu.app.constant.UserCacheConstants;
import com.feitu.app.constant.UserInformationConstants;
import com.feitu.app.domain.dto.ModifyMobilePhoneDto;
import com.feitu.app.domain.dto.RoomByIdsList;
import com.feitu.app.domain.dto.SysUserInformationDto;
import com.feitu.app.mq_consumption.handler.InformationConsumptionHandler;
import com.feitu.app.utils.AppRefreshTokenUtils;
import com.feitu.app.utils.ObjectFieldUtils;
import com.feitu.app.utils.PreCheckUtils;
import com.feitu.app.utils.userinformation.UserInformationCheckUtils;
import com.feitu.board.utils.RankingUtil;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.sensitive.NickNameUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.uuid.IdUtils;
import com.feitu.framework.web.service.AppTokenService;
import com.feitu.gift.domain.GiftGift;
import com.feitu.gift.service.IGiftGiftService;
import com.feitu.system.domain.vo.InformationMQ;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.SysUserInformationService;
import com.github.houbb.sensitive.word.bs.SensitiveWordBs;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/10/26 16:42
 * \* Description:
 * \ app获取个人信息
 */
@Service
@Slf4j
public class AppPersonalInformationServiceImpl implements AppPersonalInformationService {

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private RankingUtil rankingUtil;

    @Autowired
    private AppRefreshTokenUtils appRefreshTokenUtils;

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private FeituFriendService feituFriendService;

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private AppTokenService appTokenService;

    @Autowired
    private InformationConsumptionHandler informationConsumptionHandler;

    //礼物
    @Autowired
    private IGiftGiftService iGiftGiftService;

    @Autowired
    private SensitiveWordBs sensitiveWordBs;

    @Autowired
    private IBroadcastMemberService iBroadcastMemberService;


    /***
     *  \* @Date 2023/11/23 16:45
     *  \* @Author Predator
     *  \* @Description
     *  \*  需要审核属性
     **/
    @Data
    static class CheckInformation {
        /**
         * 用户昵称
         */
        private String nickName;
        /**
         * 头像地址
         */
        private String avatar;
        /**
         * 个人介绍
         */
        private String signature;
        /**
         * 相册数组
         */
        private String[] albums;

        public CheckInformation() {
        }

        public CheckInformation(SysUserInformationDto sysUserInformationDto) {
            this.nickName = sysUserInformationDto.getNickName();
            this.avatar = sysUserInformationDto.getAvatar();
            this.signature = sysUserInformationDto.getSignature();
            this.albums = sysUserInformationDto.getAlbums();
        }
    }

    /***
     *  \* @Date 2023/11/23 16:45
     *  \* @Author Predator
     *  \* @Description
     *  \*  不需要审核属性
     **/
    @Data
    static class NoCheckInformation {
        /**
         * 用户性别（0男 1女）
         */
        private Integer sex;
        /**
         * 用户地址
         */
        private String area;
        /**
         * 生日
         */
        @JsonFormat(pattern = "yyyy-MM-dd")
        private Date birthdayTime;
        /**
         * 希望认识标签(6个以“,”分割)
         */
        private String hopeTags;
        /**
         * 个人标签id字符串(6个以","分割)
         */
        private String personalTags;

        public NoCheckInformation() {
        }

        public NoCheckInformation(SysUserInformationDto sysUserInformationDto) {
            this.sex = sysUserInformationDto.getSex();
            this.area = sysUserInformationDto.getArea();
            this.birthdayTime = sysUserInformationDto.getBirthdayTime();
            this.personalTags = sysUserInformationDto.getPersonalTags();
            this.hopeTags = sysUserInformationDto.getHopeTags();
        }
    }

    /***
     *	\* @param userId 用户id
     *	\* @return SysUserInformationDto
     *  \* @Date 2023/10/26 16:08
     *  \* @Author Predator
     *  \* @Description
     *  \*  获取指定用户信息
     **/
    @Override
    public SysUserInformationDto getInformation(Long userId) {
        SysUserInformation sysUserInformation;
        int status = 0;
        //动态数量
        Integer trendsNumber = null;
        //判断是否是查看自己
        if (ObjectUtils.isEmpty(userId)) {
//            sysUserInformation = sysUserInformationService.getById(SecurityUtils.getUserId());
            sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
            //请求动态总数量
            Integer result = getTrendsNumber(SecurityUtils.getUserId());
            //判断是否查询错误，定义一个默认0值
            trendsNumber = ObjectUtil.isNotEmpty(result) ? result : Integer.valueOf(0);
        } else {
            sysUserInformation = sysUserInformationService.getById(userId);
            //查询他人信息返回是否是 自己的好友标志位
            status = feituFriendService.information(SecurityUtils.getUserId(), userId);
        }
        //判断数据是否存在
        if (ObjectUtils.isEmpty(sysUserInformation)) {
            throw new BaseException("您好，该用户信息已经不存在，请核实！");
        }
        //拆分相册字符串为数组返回
        SysUserInformationDto sysUserInformationDto = albumToArray(sysUserInformation);

        //计算年龄
        if (ObjectUtil.isNotEmpty(sysUserInformation.getBirthdayTime())) {
            sysUserInformationDto.setAge(DateUtil.ageOfNow(sysUserInformation.getBirthdayTime()));
        }

        //判断用户是否加入工会 1是工会成员   0不是工会成员
        if (ObjectUtil.isNotEmpty(iBroadcastMemberService.checkByUserId(ObjectUtils.isEmpty(userId) ?
                SecurityUtils.getUserId() : userId))){
            sysUserInformationDto.setMemberStatus(1);
        }else {
            sysUserInformationDto.setMemberStatus(0);
        }

        //计算直播间礼物数据
        List<GiftGift> giftGiftForms = iGiftGiftService.selectAcceptAll(ObjectUtils.isEmpty(userId) ?
                SecurityUtils.getUserId() : userId);

        sysUserInformationDto.setGiftGiftForms(giftGiftForms);

        //添加礼物总数
        Map<String, Integer> giftGiftNumber = iGiftGiftService.getGiftGiftNumber(ObjectUtils.isEmpty(userId) ?
                SecurityUtils.getUserId() : userId);
        sysUserInformationDto.setGiftNumber(giftGiftNumber);


        //添加贵族信息
        if(CharSequenceUtil.isNotEmpty(sysUserInformationDto.getNobleId())){
            sysUserInformationDto.setNodeInfo(getNodeInfo(sysUserInformationDto.getNobleId()));
        }

        sysUserInformationDto.setTrendsNumber(trendsNumber);
        sysUserInformationDto.setFriendStatus(status);
        return sysUserInformationDto;
    }

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    @Override
    public List<RoomByIdsList> getListById(Long[] ids) {
        //判断数组是否为null
        if (ArrayUtil.isEmpty(ids)) {
            return null;
        }

        //查询
        List<SysUserInformation> lists = sysUserInformationService.getListById(ids);

        //类型转换
        return lists.stream().map(s -> {
            RoomByIdsList roomByIdsList = new RoomByIdsList();
            BeanUtils.copyProperties(s, roomByIdsList, RoomByIdsList.class);
            return roomByIdsList;
        }).collect(Collectors.toList());
    }


    /***
     *	\* @param sysUserInformation 个人信息
     *	\* @return boolean
     *  \* @Date 2023/10/26 16:59
     *  \* @Author Predator
     *  \* @Description
     *  \* 修改个人信息
     **/
    @Override
    @Transactional
    public Long updatePersonalInformation(SysUserInformationDto sysUserInformationDto) {

        //构建请求修改数据  区分需审核信息 和 不需审核信息
        CheckInformation checkInformation = new CheckInformation(sysUserInformationDto);
        NoCheckInformation noCheckInformation = new NoCheckInformation(sysUserInformationDto);

        //构建修改数据
        LoginUser loginUser = SecurityUtils.getLoginUser();
        Long userId = loginUser.getUserId();
        sysUserInformationDto.setId(userId);
        //校验昵称数据
        checkPersonalInformation(sysUserInformationDto);

        //内容审核
        if(reviewContent(sysUserInformationDto)){
            throw new BaseException("内容违规！");
        }

        SysUserInformation sysUserInformation = new SysUserInformation();
        //转换用户对象
        BeanUtils.copyProperties(sysUserInformationDto, sysUserInformation, SysUserInformation.class);


        InformationMQ informationMQ = new InformationMQ(sysUserInformation,
                sysUserInformationDto.getAlbums(), loginUser.getToken());
        informationConsumptionHandler.checkInformation(informationMQ);


        //如果没有 不需要审核个人信息的修改   跳过修改操作
        if (!ObjectFieldUtils.ObjectField(NoCheckInformation.class, noCheckInformation)) {
            return userId;
        }

        // 修改不需要审核的内容   刷新token
        if (sysUserInformationService.updatePersonalInformation(sysUserInformation)) {
            log.info("修改不需要审核的 个人信息");
            //刷新token
            appRefreshTokenUtils.refreshToken(userId);
            return userId;
        }

        return null;
    }

    /***
     *	\* @param imgs 删除相册地址
     *	\* @return boolean
     *  \* @Date 2023/10/26 17:03
     *  \* @Author Predator
     *  \* @Description
     *  \* 删除图片
     **/
    @Override
    public boolean deleteAlbum(String imgs) {
        SysUserInformation sysUserInformation = new SysUserInformation();
        LoginUser user = SecurityUtils.getLoginUser();

        sysUserInformation.setId(user.getUserId());
        //获取旧的相册字符串分割成数组
        String[] split = user.getSysUserApp().getSysUserInformation().getAlbum().split(",");
        //使用stream流进行筛选重组新的相册字符串
        String collect = Arrays.stream(split).filter(i -> !i.equals(imgs)).
                collect(Collectors.joining(","));

        sysUserInformation.setAlbum(collect);
        //更新数据库数据
        if (sysUserInformationService.updateById(sysUserInformation)) {
            //更新缓存
            appRefreshTokenUtils.refreshToken(user.getUserId());
        } else {
            return false;
        }
        return true;
    }

    /***
     *	\* @return com.feitu.app.domain.dto.SysUserInformationDto
     *  \* @Date 2023/11/4 10:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  刷新个人信息
     **/
    @Override
    public SysUserInformationDto refreshInformation() {
        Long userId = SecurityUtils.getUserId();
        SysUserInformation sysUserInformation = sysUserInformationService.getById(userId);
        //刷新redis数据
        appRefreshTokenUtils.refreshToken(userId);
        //返回
        SysUserInformationDto sysUserInformationDto = new SysUserInformationDto();
        BeanUtils.copyProperties(sysUserInformation, sysUserInformationDto, SysUserInformationDto.class);
        return sysUserInformationDto;
    }

    /***
     *	\* @param modifyMobilePhoneDto 手机号校验
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/17 18:36
     *  \* @Author Predator
     *  \* @Description
     *  \*  修改手机号请求
     **/
    @Override
    public boolean updatePhoneNumber(ModifyMobilePhoneDto modifyMobilePhoneDto) {
        //获取新手机号
        String newNumber = modifyMobilePhoneDto.getPhoneNumber();
        //验证验证码
        UserInformationCheckUtils.validateCaptcha(SecurityUtils.getUsername(), modifyMobilePhoneDto);

        Long userId = SecurityUtils.getUserId();
        if (feituSysUserAppService.updatePhoneNumber(userId, newNumber)) {
            //删除token
            appTokenService.delLoginUser(userId);
            return true;
        }
        return false;
    }

    /***
     *	\* @param phoneNumber 手机号
     *	\* @return java.lang.String uuid
     *  \* @Date 2023/12/18 11:25
     *  \* @Author Predator
     *  \* @Description
     *  \* 校验手机号
     **/
    @Override
    public String verifyAndModifyMobilePhone(String phoneNumber) {
        //对手机号校验
        if (PreCheckUtils.MobileNumberVerification(phoneNumber) || !SecurityUtils.getUsername().equals(phoneNumber)) {
            return null;
        }
        //uuid生成
        String uuid = IdUtils.randomUUID();
        //有效期五分钟
        redisCache.setCacheObject(UserCacheConstants.VERIFY_AND_MODIFY_MOBILE_PHONE + phoneNumber,
                uuid, 5, TimeUnit.MINUTES);

        return uuid;
    }


    /***
     *	\* @param sysUserInformation 个人信息
     *  \* @Date 2023/10/26 17:21
     *  \* @Author Predator
     *  \* @Description
     *  \*  相册由字符串转化成数组
     **/
    public SysUserInformationDto albumToArray(SysUserInformation sysUserInformation) {
        SysUserInformationDto sysUserInformationDto = new SysUserInformationDto();
        BeanUtils.copyProperties(sysUserInformation, sysUserInformationDto, SysUserInformationDto.class);

        if (!StringUtils.isEmpty(sysUserInformation.getAlbum())) {
            //添加图片地址
            String[] array = sysUserInformation.getAlbum().split(",");
            sysUserInformationDto.setAlbums(array);
        }

        return sysUserInformationDto;
    }


    /***
     *	\* @param sysUserInformation 修改数据
     *  \* @Date 2023/12/15 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  昵称 检验数据格式(次数拦截)
     **/
    public void checkPersonalInformation(SysUserInformationDto sysUserInformationDto) {
        //定义局部变量
        String nickName = sysUserInformationDto.getNickName();
        Long userId = sysUserInformationDto.getId();
        String key = UserInformationConstants.NICKNAME_LIMITATION + userId;

        if (StringUtils.isNotEmpty(nickName)) {
            //判断昵称相同
            if (sysUserInformationService.existNickName(userId, nickName)) {
                throw new BaseException("该昵称已存在！");
            }

            //判断修改是否已达上限 5次
            if (Boolean.TRUE.equals(redisCache.hasKey(key)) && (Integer) redisCache.getCacheObject(key) >= 5) {
                throw new BaseException("修改昵称已达上限！");
            }

            //校验昵称不能太长  (1 - 8)
            int nickNameLength = nickName.trim().length();
            if (nickNameLength < 1) {
                throw new BaseException("昵称过短！");
            } else if (nickNameLength > 8) {
                throw new BaseException("昵称过长！");
            }
        }

        //判断个人介绍
        String signature = sysUserInformationDto.getSignature();

        if (CharSequenceUtil.isNotEmpty(signature)) {
            if (signature.length() > 16) {
                throw new BaseException("个人介绍过长！");
            }
        }
    }

    /**
     * @param sysUserInformationDto 修改参数
     * @Date 2024/2/27 10:20
     * @Author Predator
     * @Description 审核修改内容
     **/
    private boolean reviewContent(SysUserInformationDto sysUserInformationDto){
        if(ObjectUtil.isNotEmpty(sysUserInformationDto)){
            String text;
            //昵称审核
            if(CharSequenceUtil.isNotEmpty(text = sysUserInformationDto.getNickName())
                    //匹配昵称格式 兔子+数字 放过审核
                    && !text.matches("[\\u5154]{1}[\\u5b50]{1}[0-9]+")){
                return sensitiveWordBs.contains(NickNameUtils.reduceSymbol(text));
            }

            //个人签名审核
            if(CharSequenceUtil.isNotEmpty(text = sysUserInformationDto.getSignature())){
                return sensitiveWordBs.contains(NickNameUtils.reduceSymbol(text));
            }
        }

        return false;
    }

    /**
     * @param userId 用户id
     * @return java.lang.Integer
     * @Date 2024/2/3 17:14
     * @Author Predator
     * @Description 获取自己动态数量
     **/
    private Integer getTrendsNumber(Long userId) {
        AjaxResult result = null;

        try {
            result = WebClient.builder()
                    .baseUrl("http://127.0.0.1:8080/trends/trends/trendsNumber")
                    .build()
                    .get()
                    .uri(uriBuilder -> uriBuilder.queryParam("userId", userId).build())
                    .retrieve()
                    .bodyToMono(AjaxResult.class).block();
        } catch (Exception e) {
            log.info("个人信息，请求动态总数错误！");
        }

        if (result != null && result.isSuccess()) {
            return (Integer) result.get("data");
        }

        return null;
    }

    /**
     * @param nodeId 贵族id
     * @return java.lang.Object
     * @Date 2024/2/21 15:12
     * @Author Predator
     * @Description 根据贵族id查询具体信息
     **/
    private Object getNodeInfo(String nodeId) {
        AjaxResult result = null;
        try {
            result = WebClient.builder()
                    .baseUrl("http://127.0.0.1:8080/noble/noble/getNoble/"+nodeId.trim())
                    .build()
                    .get()
                    .retrieve()
                    .bodyToMono(AjaxResult.class).block();
        } catch (Exception e) {
            log.info("个人信息，请求贵族信息错误！");
        }

        if (result != null && result.isSuccess()) {
            return  result.get("data");
        }

        return null;
    }
}
