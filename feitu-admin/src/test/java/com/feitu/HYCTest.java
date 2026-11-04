package com.feitu;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.app.app.domain.FeituRealAuthentication;
import com.feitu.app.app.service.FeituRealAuthenticationService;
import com.feitu.app.constant.CodeCacheConstants;
import com.feitu.app.utils.userinformation.InitializationInformationUtils;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.utils.RoomNumberUtils;
import com.feitu.app.utils.ali.ALRealAuthenticationUtils;
import com.feitu.app.utils.userinformation.EncryptionOfIDCardUtils;
import com.feitu.app.web.service.AppSysRegisterService;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.AppRegisterBody;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.user.ExperienceUtils;
import com.feitu.common.utils.uuid.SnowflakeIdWorker;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo.ModifyUserInfo;
import com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate.UserInfo;
import com.feitu.common.utils.jigou.zim.dto.result.queryuseronlinestate.ResultStatus;
import com.feitu.operate.domain.room.dto.EffectiveCenterByDateDto;
import com.feitu.operate.domain.room.dto.EffectiveCenterDto;
import com.feitu.operate.service.impl.DataCenterService;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.service.SysUserInformationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * \* @author: Predator
 * \* Date: 2023/11/27 13:56
 * \* Description:
 * \
 */
@SpringBootTest
public class HYCTest {

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    @Autowired
    RedisTemplate redisTemplate;

    @Autowired
    public StringRedisTemplate stringRedisTemplate;



    @Autowired
    SysUserInformationMapper sysUserInformationMapper;

    @Autowired
    private DataCenterService dataCenterService;

    @Autowired
    FeituRealAuthenticationService feituRealAuthenticationService;

    @Autowired
    private AppSysRegisterService appSysRegisterService;

    @Autowired
    SysUserInformationService sysUserInformationService;

    /**
     * 成年测试
     *
     * @throws ParseException
     */
    @Test
    void main() throws ParseException {
        SimpleDateFormat data = new SimpleDateFormat("yyyy年MM月dd日");
        Date birthDate = data.parse("2005年11月28日");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(birthDate);
        calendar.add(Calendar.YEAR, 18);

        if (new Date().before(calendar.getTime())) {
            System.out.println("未成年！");
            throw new BaseException("用户未成年！");
        }

        System.out.println("成年！");
    }

    @Test
    public void MD5Test() {
        String s = DigestUtil.md5Hex("123456".getBytes());
        String s1 = SecureUtil.md5("123465");
        System.out.println(s);
        System.out.println(s1);
        System.out.println(s.equals(s1));
    }

    /***
     *  \* @Date 2023/12/6 21:16
     *  \* @Author Predator
     *  \* @Description
     *  \* 密码加密
     **/
    @Test
    public void bCryptTest() {
        System.out.println(bCryptPasswordEncoder.encode("0192023a7bbd73250516f069df18b500"));
    }

    /***
     *  \* @Date 2023/12/6 21:16
     *  \* @Author Predator
     *  \* @Description
     *  \* Calendar工具查看输出
     **/
    @Test
    public void CalendarTest() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        System.out.println("年：" + calendar.get(Calendar.YEAR));
        System.out.println("月：" + calendar.get(Calendar.MONTH));
        System.out.println("日：" + calendar.get(Calendar.DATE));
        System.out.println("时：" + calendar.get(Calendar.HOUR_OF_DAY));
        System.out.println("分：" + calendar.get(Calendar.MINUTE));
        System.out.println("秒：" + calendar.get(Calendar.SECOND));
    }

    /***
     *  \* @Date 2023/12/6 21:15
     *  \* @Author Predator
     *  \* @Description
     *  \* 日期操作学习
     **/
    @Test
    public void DateTest() {
        LocalDate localDate = LocalDate.of(2020, 2, 29);
        System.out.println(localDate);
        System.out.println("加一年" + localDate.plusYears(1));
        System.out.println("加一天" + localDate.plusDays(1));

//        LocalDate localDate2 = LocalDate.of(2019,2,29);
//        System.out.println(localDate2);

        LocalDate localDate3 = LocalDate.of(2019, 2, 28);
        System.out.println("加一年" + localDate3.plusYears(1));
        System.out.println("加一天" + localDate3.plusYears(1).plusDays(1));

    }

    static SnowflakeIdWorker snowflakeIdWorker = new SnowflakeIdWorker(0, 0);

    /***
     *  \* @Date 2023/12/6 21:15
     *  \* @Author Predator
     *  \* @Description
     *  \*  uuid重复测试
     **/
    @Test
    public void testUUid() {
        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("a=" + snowflakeIdWorker.nextId());
            }
        }).start();

        new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("b=" + snowflakeIdWorker.nextId());
            }
        }).start();

    }

    /***
     *	\* @param  description
     *  \* @Date 2023/12/6 15:59
     *  \* @Author Predator
     *  \* @Description
     *  \* 数据冲突删除
     **/
    @Test
    public void RedisLogin() {

        //查询redis总的id键
        Set<String> keys = redisTemplate.keys("app_login_userid:*");
        List<String> list = redisTemplate.opsForValue().multiGet(keys);
        System.out.println(list);

        //查询用户token键
        Set<String> keys2 = redisTemplate.keys("app:*");

        System.out.println(keys2);

        //移除id键存在的，
//        keys2.removeAll(list);
//        System.out.println(keys2);
        //删除
//        redisTemplate.delete(keys2);


    }

    /***
     *  \* @Date 2023/12/6 20:58
     *  \* @Author Predator
     *  \* @Description
     *  \* 测试经验第一种方案   如所需经验=等级*（等级+5）*3；
     **/
    @Test
    void experience1() {
        int count = 0;
        for (int i = 0; i < 100; i++) {
            int i1 = (i + 1) * (i + 1) * 2000;
            System.out.println("当前等级：" + i + "==>总经验: " + i1 + "==>前一等级经验：" + (i1 - count));
            count = i1;
        }
    }

    /**
     * @Date 2024/1/18 17:03
     * @Author Predator
     * @Description 测试经验第二种方案 (原数据: 30*(n*n*n+50*n)-80)
     **/
    @Test
    void experience2() {
        for (int i = 0; i < 100; i++) {
            int grade = i + 1;
            int i1 = 10 * (grade * grade * grade + 5 * grade);
            int i2 = 10 * ((grade - 1) * (grade - 1) * (grade - 1) + 5 * (grade - 1));
            System.out.println((grade - 1) + "到" + grade + "等级经验：" + (i1 - i2) + " ====== "
                    + "到" + grade + "等级的总经验：" + i1);
        }
    }

    //修改经验算法批量修改用户经验
    @Test
    void experienceReplace() {
        List<SysUserInformation> list = sysUserInformationService
                .list(new LambdaQueryWrapper<SysUserInformation>()
                        .ne(SysUserInformation::getWealthValue, 0) //不等条件
                        .or() //或
                        .ne(SysUserInformation::getCharmValue, 0));

        List<SysUserInformation> collect = list.stream().map(f -> {
            SysUserInformation sysUserInformation = new SysUserInformation();
            sysUserInformation.setId(f.getId());
            Integer charmGrade = 0;
            Long charmValue = f.getCharmValue();

            while (charmValue >= ExperienceUtils.getValue(charmGrade)) {
                charmGrade = charmGrade + 1;
            }
            sysUserInformation.setCharmGrade(charmGrade);

            Integer wealthGrade = 0;
            Long wealthValue = f.getWealthValue();
            while (wealthValue >= ExperienceUtils.getValue(wealthGrade)) {
                wealthGrade = wealthGrade + 1;
            }
            sysUserInformation.setWealthGrade(wealthGrade);
            sysUserInformation.setCharmValue(charmValue);
            sysUserInformation.setWealthValue(wealthValue);
            return sysUserInformation;
        }).collect(Collectors.toList());

        System.out.println("=============================查看问题===============================");
        for(SysUserInformation s : collect){
            System.out.println(s);
        }

        //保存
        sysUserInformationService.saveOrUpdateBatch(collect);


    }


    /***
     *	\* @param  description
     *  \* @Date 2023/12/7 14:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加经验财富测试
     **/
    @Test
    void experience_1() {
//        for (int i = 0; i < 10; i++) {
            sysUserInformationService.increaseCharmValue(215217308L, 17880L);
//        }
    }



    /***
     *	\* @param  description
     *  \* @Date 2023/12/7 14:18
     *  \* @Author Predator
     *  \* @Description
     *  \* 数据中心接口测试
     **/
    @Test
    void center() {
        Map<Long, Long> longLongMap = dataCenterService.EffectiveDays(478845L, "2023-10-01 00:00:00", "2023-11-30 23:59:59");
        System.out.println(longLongMap);

        System.out.println("=============================================");
        List<EffectiveCenterDto> effectiveCenterDtos = dataCenterService.EffectiveCenter(478845L, "2023-10-01 00:00:00", "2023-11-30 23:59:59", null);
        effectiveCenterDtos.forEach(System.out::println);

        System.out.println("=============================================");
        List<EffectiveCenterByDateDto> effectiveCenterByDateDtos = dataCenterService.EffectiveCenterByDate(478845L, "2023-10-01 00:00:00", "2023-11-30 23:59:59");
        effectiveCenterByDateDtos.forEach(System.out::println);
    }




    /***
     *  \* @Date 2023/12/11 10:50
     *  \* @Author Predator
     *  \* @Description
     *  \* redis分布式锁
     **/
    @Test
    void RedisLock() {
        String LockLuaString = "if redis.call('exists',KEYS[1]) == 0 " +
                "or " +
                "redis.call('hexists',KEYS[1],ARGV[1]) == 1 " +
                "then " +
                "redis.call('hincrby',KEYS[1],ARGV[1],1) " +
                "redis.call('expire',KEYS[1],ARGV[2]) " +
                "return 1 " +
                "else " +
                "return 0 end";

        String s = UUID.randomUUID() + ":" + Thread.currentThread().getId();

        System.out.println(redisTemplate.execute(new DefaultRedisScript<Boolean>(LockLuaString, Boolean.class),
                Arrays.asList("login_lock"), s, "50"));

        while (Boolean.FALSE.equals(redisTemplate.execute(new DefaultRedisScript<Boolean>(LockLuaString, Boolean.class),
                Arrays.asList("login_lock"), s, "50"))) {
            try {
                TimeUnit.MILLISECONDS.sleep(600);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    /***
     *  \* @Date 2023/12/11 10:49
     *  \* @Author Predator
     *  \* @Description
     *  \* 雪花算法
     **/
    @Test
    void SnowFlakeTest() {
        System.out.println(String.valueOf(SnowFlakeUtil.getSnowFlakeId()).length());

        for (int i = 0; i < 100; i++) {
            System.out.println(Long.parseLong(new StringBuffer(String.valueOf(SnowFlakeUtil.getSnowFlakeId())).reverse().substring(0, 9)));
        }
    }

    @Test
    void Aes() {
//        String content = "51082200103217933";
//        //秘钥长度 16 24 32位
//        SymmetricCrypto aes = new SymmetricCrypto(SymmetricAlgorithm.AES, "FeiTu&XinHuoHuYu".getBytes());
//        //加密
//        String s = aes.encryptBase64(content);
//        //解密
//        String s1 = aes.decryptStr(s);
//        System.out.println(s1);
        FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();
        feituRealAuthentication.setId(23L);
        feituRealAuthentication.setName("王飞");
        feituRealAuthentication.setIdNo("522530199208180048");
        feituRealAuthentication.setFaceUrl("http://47.109.140.231:9999/group1/M00/00/17/rBl3S2V0Ly-Ad1j7AANB7Q-jKig197.jpg");
        feituRealAuthentication.setBackUrl("http://47.109.140.231:9999/group1/M00/00/17/rBl3S2V0L0iAbOPKAADweHrxsH0424.jpg");
        feituRealAuthentication.setFaceDataSource("{\"algo_version\":\"\",\"data\":{\"face\":{\"algo_version\":\"\",\"angle\":0,\"data\":{\"name\":\"王飞\",\"sex\":\"女\",\"ethnicity\":\"汉\",\"birthDate\":\"1992年8月18日\",\"address\":\"辽宁省大连市甘井子区\",\"idNumber\":\"522530199208180048\"},\"ftype\":0,\"height\":1676,\"orgHeight\":1676,\"orgWidth\":2638,\"prism_keyValueInfo\":[{\"key\":\"name\",\"keyProb\":100,\"value\":\"王飞\",\"valuePos\":[{\"x\":643,\"y\":441},{\"x\":945,\"y\":441},{\"x\":945,\"y\":554},{\"x\":643,\"y\":554}],\"valueProb\":100},{\"key\":\"sex\",\"keyProb\":100,\"value\":\"女\",\"valuePos\":[{\"x\":643,\"y\":668},{\"x\":734,\"y\":668},{\"x\":734,\"y\":760},{\"x\":643,\"y\":760}],\"valueProb\":100},{\"key\":\"ethnicity\",\"keyProb\":100,\"value\":\"汉\",\"valuePos\":[{\"x\":1154,\"y\":667},{\"x\":1248,\"y\":667},{\"x\":1248,\"y\":759},{\"x\":1154,\"y\":759}],\"valueProb\":100},{\"key\":\"birthDate\",\"keyProb\":100,\"value\":\"1992年8月18日\",\"valuePos\":[{\"x\":647,\"y\":865},{\"x\":1382,\"y\":865},{\"x\":1382,\"y\":947},{\"x\":647,\"y\":947}],\"valueProb\":100},{\"key\":\"address\",\"keyProb\":100,\"value\":\"辽宁省大连市甘井子区\",\"valuePos\":[{\"x\":638,\"y\":1071},{\"x\":1572,\"y\":1068},{\"x\":1572,\"y\":1163},{\"x\":639,\"y\":1167}],\"valueProb\":100},{\"key\":\"idNumber\",\"keyProb\":100,\"value\":\"522530199208180048\",\"valuePos\":[{\"x\":1039,\"y\":1586},{\"x\":2429,\"y\":1585},{\"x\":2429,\"y\":1678},{\"x\":1040,\"y\":1679}],\"valueProb\":100}],\"sliceRect\":{\"x0\":149,\"y0\":208,\"x1\":2769,\"y1\":203,\"x2\":2769,\"y2\":1878,\"x3\":133,\"y3\":1873},\"warning\":{\"isCopy\":0,\"isReshoot\":0,\"completenessScore\":100,\"qualityScore\":92.134628,\"tamperScore\":97.002541},\"width\":2638}},\"height\":2096,\"orgHeight\":2096,\"orgWidth\":2934,\"width\":2934}");
        feituRealAuthentication.setBackDataSource("{\"algo_version\":\"\",\"data\":{\"back\":{\"algo_version\":\"\",\"angle\":0,\"data\":{\"issueAuthority\":\"宿州市公安局武陵分局\",\"validPeriod\":\"2009.03.17-2029.03.17\"},\"ftype\":0,\"height\":457,\"orgHeight\":457,\"orgWidth\":711,\"prism_keyValueInfo\":[{\"key\":\"issueAuthority\",\"keyProb\":100,\"value\":\"宿州市公安局武陵分局\",\"valuePos\":[{\"x\":316,\"y\":391},{\"x\":574,\"y\":389},{\"x\":574,\"y\":415},{\"x\":317,\"y\":418}],\"valueProb\":100},{\"key\":\"validPeriod\",\"keyProb\":100,\"value\":\"2009.03.17-2029.03.17\",\"valuePos\":[{\"x\":315,\"y\":445},{\"x\":591,\"y\":450},{\"x\":590,\"y\":474},{\"x\":315,\"y\":470}],\"valueProb\":100}],\"sliceRect\":{\"x0\":36,\"y0\":68,\"x1\":738,\"y1\":72,\"x2\":736,\"y2\":524,\"x3\":27,\"y3\":512},\"warning\":{\"isCopy\":0,\"isReshoot\":0,\"completenessScore\":100,\"qualityScore\":78.954620,\"tamperScore\":10.734066},\"width\":711}},\"height\":600,\"orgHeight\":600,\"orgWidth\":800,\"width\":800}");
        //测试
        FeituRealAuthentication encryption = EncryptionOfIDCardUtils.encryption(feituRealAuthentication);
        System.out.println("=======================加密========================");
        System.out.println("FaceUrl:" + encryption.getFaceUrl().length());
        System.out.println("BackUrl:" + encryption.getBackUrl().length());
        System.out.println("FaceDataSource:" + encryption.getFaceDataSource().length());
        System.out.println("BackDataSource:" + encryption.getBackDataSource().length());
        System.out.println("对象：" + encryption);

        FeituRealAuthentication decrypt = EncryptionOfIDCardUtils.decrypt(encryption);
        System.out.println("=======================解密========================");
        System.out.println("FaceUrl:" + decrypt.getFaceUrl().length());
        System.out.println("BackUrl:" + decrypt.getBackUrl().length());
        System.out.println("FaceDataSource:" + decrypt.getFaceDataSource().length());
        System.out.println("BackDataSource:" + decrypt.getBackDataSource().length());
        System.out.println("对象：" + decrypt);
    }




    /***
     *  \* @Date 2023/12/11 11:44
     *  \* @Author Predator
     *  \* @Description
     *  \* 批量修改数据加密
     **/
    @Test
    void ServiceAES() {
//        List<FeituRealAuthentication> list = feituRealAuthenticationService.list();
//        List<FeituRealAuthentication> collect = list.stream().map(EncryptionOfIDCardUtils::encryption).collect(Collectors.toList());
        FeituRealAuthentication feituRealAuthentication = new FeituRealAuthentication();
        SymmetricCrypto AES = new SymmetricCrypto(SymmetricAlgorithm.AES, "FeiTu&XinHuoHuYu".getBytes());
        feituRealAuthentication.setName("夏鹏程");
        feituRealAuthentication.setIdNo(AES.encryptBase64("510603199804117953"));
        feituRealAuthenticationService.save(feituRealAuthentication);
    }



    /***
     *  \* @Date 2023/12/13 13:43
     *  \* @Author Predator
     *  \* @Description
     *  \*  跑经验财富值（没刷新redis）
     **/
    @Test
    void MacTest() {
        sysUserInformationService.increaseWealthValue(328701L, 2000L);

        sysUserInformationService.increaseCharmValue(328701L, 2000L);
    }

    /***
     *  \* @Date 2023/12/15 14:25
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册用户数据zim
     **/
    @Test
    void ZimPost2() {
        UserInfo userInfo = new UserInfo("123", "wobuxihauni1", "hsaiocdgoasdvasuodgas");
//        ArrayList<UserInfo> list = new ArrayList<>();
//        list.add(userInfo);
//        String jsonString = JSONObject.toJSONString(list);
//        System.out.println("jsonString:"+ jsonString);
        ZimWebClientUtils.registerOne(userInfo);
    }

    /***
     *  \* @Date 2023/12/15 14:25
     *  \* @Author Predator
     *  \* @Description
     *  \* 批量获取zim数据是否在线
     **/
    @Test
    void ZimGet() {
        List<Long> list = Arrays.asList(5170L, 6837L, 613911L, 259183L, 675651L, 829238L, 614083L);
        List<ResultStatus> onlineByIds = ZimWebClientUtils.getOnlineByIds(list);

        System.out.println(onlineByIds);
        //结果：
        //{"Code":0,"Message":"","RequestId":"1305969606501626378",
        // "Result":[{"UserId":"675651","Status":"online"}],
        // "ErrorList":[{"UserId":"259183","SubCode":660200001},{"UserId":"829238","SubCode":660200001}]}
    }

    /***
     *  \* @Date 2023/12/19 1:52
     *  \* @Author Predator
     *  \* @Description
     *  \* 异步测试
     **/
    @Test
    void AsycTest() {
        boolean rest = false;

        if (rest) {
            new Thread(() -> {
                System.out.println(Thread.currentThread().getName());
            }).start();
        }

        rest = true;
        System.out.println(rest);
    }

    /***
     *  \* @Date 2023/12/19 1:52
     *  \* @Author Predator
     *  \* @Description
     *  \* 批量添加用户到 即构
     **/
    @Test
    void setZimWebClientUtils() {
//        List<SysUserInformation> list = sysUserInformationService.list();
//        List<UserInfo> collect = list.stream().map(UserInfo::new).collect(Collectors.toList());
//        System.out.println(ZimWebClientUtils.registerList(collect));
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId("328701");
        userInfo.setNickName("zim");
        userInfo.setUserAvatar("https://mfeitu.oss-cn-chengdu.aliyuncs.com/Images/1775fec7-4e54-49e6-9219-392a69df4d99.jpg");
        System.out.println(ZimWebClientUtils.registerOne(userInfo));
    }

    /***
     *  \* @Date 2023/12/19 1:52
     *  \* @Author Predator
     *  \* @Description
     *  \*  测试昵称
     **/
    @Test
    void nickNameTest() {
        String nickName = "hyc";

        if (StringUtils.isNotEmpty(nickName)) {
            int nickNameLength = nickName.toCharArray().length;
            System.out.println(nickNameLength);
            if (nickNameLength < 4 || nickNameLength > 8) {
                throw new BaseException("昵称格式错误！");
            }
        }
    }

    /**
     * @Date 2023/12/23 10:35
     * @Author Predator
     * @Description 关注测试刷新
     **/
    @Test
    void testSysUserEvent() {
        sysUserInformationService.incrCare(328701L, 5710L);
    }


    /**
     * @Date 2023/12/23 10:36
     * @Author Predator
     * @Description 测试封禁效果
     **/
    @Test
    void saTest() {
        Map<String, String> stringStringMap = sysUserInformationService.selectRealAuthInfo(829238L);
        System.out.println(stringStringMap);
    }



    /**
     * @Date 2024/1/4 16:57
     * @Author Predator
     * @Description 新建用户
     **/
    @Test
    void userTest() {
        List<Long> list = new ArrayList<>(5);
        Long phoneNumber = 13183562000L;
        for (int i = 0; i < 50; i++) {
            list.add(phoneNumber);
            phoneNumber++;
        }
        AppRegisterBody appRegisterBody = new AppRegisterBody();
        appRegisterBody.setPassword("123456");
        appRegisterBody.setCode("123456");
        //注册流程
        for (int i = 0; i < list.size(); i++) {
            String phone = String.valueOf(list.get(i));
            redisTemplate.opsForValue().set(CodeCacheConstants.APP_REGISTER_CODE_KEY + phone,
                    "123456", 60, TimeUnit.MINUTES);
            appRegisterBody.setUsername(phone);
            appSysRegisterService.register(appRegisterBody);
        }
    }

    /**
     * @Date 2024/1/3 10:38
     * @Author Predator
     * @Description 密码解密
     **/
    @Test
    void passwordTest() {
        //认证匹配
        String a = "610321199905080471";
        System.out.println(ALRealAuthenticationUtils.matchRealAuth(a));
//        SymmetricCrypto AES = new SymmetricCrypto(SymmetricAlgorithm.AES, "FeiTu&XinHuoHuYu".getBytes());
////        System.out.println(AES.decryptStr("hE/TB7lh9PmWmtX+pr5uyg=="));
//        System.out.println(AES.decryptStr("hE/TB7lh9PmWmtX+pr5uyg=="));
//        System.out.println(AES.decryptStr("E38azzjRxoq1XzUKUyQNTA=="));
    }

    /**
     * @Date 2024/1/6 14:38
     * @Author Predator
     * @Description 获取到明天的时间
     **/
    @Test
    void TimeTest() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 1);//这里改为1
        Date time = cal.getTime();
        String format = new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(time);
        System.out.println(format);
        DateTime parse = DateUtil.parse(format, "yyyy-MM-dd HH:mm:ss");
        System.out.println(parse);
        long x = parse.getTime() / 1000 - DateUtil.currentSeconds();
        System.out.println(x);
    }



    /**
     * @Date 2024/1/18 13:26
     * @Author Predator
     * @Description 实名认证
     **/
    @Test
    void test() {
        List<Long> checkRealAuth = sysUserInformationMapper.getCheckRealAuth(88L);

        System.out.println(checkRealAuth == null);
        System.out.println(StringUtils.isNotEmpty(checkRealAuth));
    }

    /**
     * @Date 2024/1/18 13:23
     * @Author Predator
     * @Description zim修改个人信息
     **/
    @Test
    void testZim() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId("865120389");
        userInfo.setNickName("大大大");
        userInfo.setUserAvatar("https://mfeitu.oss-cn-chengdu.aliyuncs.com/Images/fab614eb-d0fa-4deb-86a0-e44983b95b78.png");
        ZimWebClientUtils.registerOne(userInfo);

        SysUserInformation byId = sysUserInformationService.getById(865120389);

        ModifyUserInfo modifyUserInfo = new ModifyUserInfo(byId.getNickName(), byId.getAvatar(), byId);

        ZimWebClientUtils.modifyInfoOne(modifyUserInfo);
    }

    @Autowired
    RoomNumberUtils roomNumberUtils;

    /**
     * @Date 2024/2/18 10:06
     * @Author Predator
     * @Description 测试RoomNumberUtils人数统计
     **/
    @Test
    void testRoomNumberUtils(){
        //年龄
        int i = DateUtil.ageOfNow(DateUtil.parse("2001-12-01"));
        System.out.println(i);

//        for (int i = 0; i < 100; i++) {
//            roomNumberUtils.add(12L, RandomUtil.randomLong());
//        }
//
//        System.out.println("房间人数："+roomNumberUtils.getSize(12L));

//        System.out.println("清空房间并返回人数：" +roomNumberUtils.cleanUp(12L));
//        System.out.println("房间人数："+roomNumberUtils.getSize(120L));
    }

    /**
     * @Date 2024/2/21 11:38
     * @Author Predator
     * @Description 构建用户昵称重复问题测试
     **/
    @Test
    void testInitializationInformationUtils(){
        List<SysUserApp> list = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            SysUserApp sysUserApp = InitializationInformationUtils.getSysUserApp("13183562425");
            list.add(sysUserApp);
        }

        List<String> collect = list.stream().map(f -> f.getSysUserInformation().getNickName()).collect(Collectors.toList());


        System.out.println(collect);
    }

}
