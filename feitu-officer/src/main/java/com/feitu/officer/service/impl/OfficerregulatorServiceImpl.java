package com.feitu.officer.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.web.service.AppSysRegisterService;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserApp;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import com.feitu.common.utils.jigou.zim.dto.param.queryuseronlinestate.UserInfo;
import com.feitu.officer.constant.OfficerConstant;
import com.feitu.officer.domain.OfficerreguLator;
import com.feitu.officer.domain.RatingDTO;
import com.feitu.officer.exception.OfficerException;
import com.feitu.officer.exception.OfficerExceptionCode;
import com.feitu.officer.mapper.OfficerregulatorMapper;
import com.feitu.officer.service.IOfficerregulatorService;
import com.feitu.officer.util.SnowflakeIdGenerator;
import com.feitu.officer.util.TokenServerAssistant;
import com.feitu.system.domain.SysBackConnectApp;
import com.feitu.system.mapper.FeituSysUserAppMapper;
import com.feitu.system.mapper.SysBackConnectAppMapper;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.mapper.SysUserMapper;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Base64;
import java.util.Date;
import java.util.List;

/**
 * 客服管理Service业务层处理
 *
 * @author feitu
 * @date 2024-01-02
 */
@Service
@Slf4j
public class OfficerregulatorServiceImpl extends ServiceImpl<OfficerregulatorMapper, OfficerreguLator> implements IOfficerregulatorService {
    @Value("${zego-token.appId}")
    private long appId;
    @Value("${zego-token.serverSecret}")
    private String serverSecret;
    @Value("${zego-token.effectiveTimeInSeconds}")
    private int effectiveTimeInSeconds;
    @Autowired
    private OfficerregulatorMapper officerregulatorMapper;
    @Autowired
    private ZimWebClientUtils zimWebClientUtils;
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    @Autowired
    private FeituSysUserAppMapper feituSysUserAppMapper;
    @Autowired
    private AppSysRegisterService appSysRegisterService;
    @Autowired
    private SysBackConnectAppMapper sysBackConnectAppMapper;
    private SnowflakeIdGenerator snowflakeIdGenerator = new SnowflakeIdGenerator(1, 2);

    /**
     * 查询客服管理
     *
     * @param id 客服管理主键
     * @return 客服管理
     */
    @Override
    public OfficerreguLator selectOfficerregulatorById(Long id) {
        return officerregulatorMapper.selectOfficerregulatorById(id);
    }

    /**
     * 查询客服管理列表
     *
     * @param officerregulator 客服管理
     * @return 客服管理
     */
    @Override
    public List<OfficerreguLator> selectOfficerregulatorList(OfficerreguLator officerregulator) {
        return officerregulatorMapper.selectOfficerregulatorList(officerregulator);
    }

    /**
     * 新增客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    @Override
    public int insertOfficerregulator(OfficerreguLator officerregulator) {
        String snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
        SysUser sysUser = sysUserMapper.selectUserById(officerregulator.getUserId());
        officerregulator.setConditionState(1);
        officerregulator.setFoundTime(new Date());
        officerregulator.setJobNumber(snowBatchNum);
        officerregulator.setOfficerNickname(sysUser.getNickName());
        officerregulator.setStarLevle(BigDecimal.valueOf(0.00));
        officerregulator.setRecoveryEfficiency(BigDecimal.valueOf(0.00));
        officerregulator.setAvatar(officerregulator.getAvatar());
        return officerregulatorMapper.insertOfficerregulator(officerregulator);
    }

    /**
     * 修改客服管理
     *
     * @param officerregulator 客服管理
     * @return 结果
     */
    @Override
    public int updateOfficerregulator(OfficerreguLator officerregulator) {
        // 同时修改用户信息表中的头像
        SysUserInformation sysUserInformation = sysUserInformationMapper.selectOne(new LambdaQueryWrapper<SysUserInformation>().eq(SysUserInformation::getId, officerregulator.getUserId()));
        sysUserInformation.setAvatar(officerregulator.getAvatar());
        sysUserInformationMapper.updateById(sysUserInformation);
        return officerregulatorMapper.updateOfficerregulator(officerregulator);
    }

    /**
     * 批量删除客服管理
     *
     * @param ids 需要删除的客服管理主键
     * @return 结果
     */
    @Override
    public int deleteOfficerregulatorByIds(Long[] ids) {
        return officerregulatorMapper.deleteOfficerregulatorByIds(ids);
    }

    /**
     * 删除客服管理信息
     *
     * @param id 客服管理主键
     * @return 结果
     */
    @Override
    public int deleteOfficerregulatorById(Long id) {
        return officerregulatorMapper.deleteOfficerregulatorById(id);
    }

    /**
     * 客服注册到ZEGO
     *
     * @param id 客服id
     * @return
     */
    @Override
    public int registOfficer(Long id) {
        SysUser sysUser = sysUserMapper.selectUserById(id);
        SysUserApp sysUserApp1 = feituSysUserAppMapper.selectUserById(sysUser.getUserId());
//        if(!ObjectUtil.isEmpty(feituSysUserAppMapper
//                .selectOne(new LambdaQueryWrapper<SysUserApp>().eq(SysUserApp::getUserName, sysUser.getPhonenumber())))){
//            throw new OfficerException(OfficerExceptionCode.ABNORMAL_PHONE_NUMBER);
//        }
        if (!ObjectUtil.isEmpty(sysUserApp1)) {
            throw new OfficerException(OfficerExceptionCode.ABNORMAL_PHONE_NUMBER);
        }

        OfficerreguLator lator = officerregulatorMapper.selectByUserId(id);
        if (lator.getAvatar() == null) {
            throw new OfficerException(OfficerExceptionCode.Please_upload_your_profile_picture_first);
        }
//        boolean isRegist = zimWebClientUtils.registerOne(userInfo);
//        if (isRegist) {
//            OfficerreguLator lator = officerregulatorMapper.selectOfficerregulatorById(id);
        lator.setConditionState(0);
        SysUserInformation sysUserInformation = new SysUserInformation();
        sysUserInformation.setId(lator.getUserId());
        sysUserInformation.setNickName(lator.getOfficerNickname());
        sysUserInformation.setAvatar(lator.getAvatar());
        SysUser user = sysUserMapper.selectUserById(lator.getUserId());
        // 将客服手机注册到userinfo中，
        if (feituSysUserAppMapper.selectUserById(user.getUserId()) == null) {
            SysUserApp sysUserApp = appSysRegisterService.tryRegister(user.getPhonenumber(), null);
            sysUserInformation.setId(sysUserApp.getUserId());
            sysUserInformationMapper.updateById(sysUserInformation);
            lator.setUserId(sysUserApp.getUserId());
            officerregulatorMapper.updateOfficerregulator(lator);
        }
        UserInfo userInfo = new UserInfo();
        userInfo.setUserId(lator.getUserId().toString());
        userInfo.setNickName(sysUser.getNickName());
        userInfo.setUserAvatar(sysUser.getAvatar());
        sysUser.setUserId(lator.getUserId());
        zimWebClientUtils.registerOne(userInfo);
//        } else {
//            throw new OfficerException(OfficerExceptionCode.ACTIVATION_FAILED_PLEASE_TRY_AGAIN_LATER);
//        }
        return 1;
    }


    private void decryptToken(String token, String secretKey) {
        String noVersionToken = token.substring(2);
        byte[] tokenBytes = Base64.getDecoder().decode(noVersionToken.getBytes());
        ByteBuffer buffer = ByteBuffer.wrap(tokenBytes);
        buffer.order(ByteOrder.BIG_ENDIAN);
        long expiredTime = buffer.getLong();
        System.out.println("expiredTime: " + expiredTime);
        int IVLength = buffer.getShort();
        byte[] ivBytes = new byte[IVLength];
        buffer.get(ivBytes);
        int contentLength = buffer.getShort();
        byte[] contentBytes = new byte[contentLength];
        buffer.get(contentBytes);

        try {
            SecretKeySpec key = new SecretKeySpec(secretKey.getBytes(), "AES");
            IvParameterSpec iv = new IvParameterSpec(ivBytes);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, iv);

            byte[] rawBytes = cipher.doFinal(contentBytes);
            JSONParser parser = new JSONParser();
            JSONObject json = (JSONObject) parser.parse(new String(rawBytes));
            System.out.println(json);
        } catch (Exception e) {
            System.out.println("decrypt failed: " + e);
        }
    }

    /**
     * 获取token(没有鉴权)
     *
     * @return
     */
    @Override
    public String getBasetToken() {
        String userId = String.valueOf(SecurityUtils.getUserId());    // 请替换为用户的 userID，同一 appId 下全网唯一
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppMapper
                .selectOne(new LambdaQueryWrapper<SysBackConnectApp>().eq(SysBackConnectApp::getUserId, userId));
//        String userId = "613911";
        String payload = "{\"payload\":\"\"}";  // 填入自定义的payload值，如示例payload字段。 非必输，不传则赋值null。
        TokenServerAssistant.VERBOSE = false;    // 调试时，置为 true, 可在控制台输出更多信息；正式运行时，最好置为 false
        TokenServerAssistant.TokenInfo token = TokenServerAssistant.generateToken04(appId,
                sysBackConnectApp.getUserAppId().toString(), serverSecret, effectiveTimeInSeconds, payload);
        log.info("token令牌为{}", token);
        if (token.data.equals("")) throw new BaseException(token.error.message);
        String tokena = token.data;
        return tokena;
    }

    /**
     * 获取用户信息(token登录)
     */
    @Override
    public UserInfo getUserInfo() {
        Long id = SecurityUtils.getUserId();
        String userId = String.valueOf(id);
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppMapper
                .selectOne(new LambdaQueryWrapper<SysBackConnectApp>().eq(SysBackConnectApp::getUserId, userId));
//        Long id = 613911l;
//        String userId = "613911";
        SysUser sysUser = sysUserMapper.selectUserById(id);
        UserInfo userInfo = new UserInfo();
        userInfo.setUserAvatar(sysUser.getAvatar());
        userInfo.setNickName(sysUser.getNickName());
        userInfo.setUserId(sysBackConnectApp.getUserAppId().toString());
        return userInfo;
    }

    /**
     * 获取当前登录用户userId
     *
     * @return
     */
    @Override
    public Long getNowUserId() {
        Long userId = SecurityUtils.getUserId();
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppMapper
                .selectOne(new LambdaQueryWrapper<SysBackConnectApp>().eq(SysBackConnectApp::getUserId, userId));
//        Long userId = 613911l;
        return sysBackConnectApp.getUserAppId();
    }

    /**
     * 获取所有被激活客服
     *
     * @return
     */
    @Override
    public List<OfficerreguLator> getAllOfficerOne() {
        List<OfficerreguLator> allOfficer = officerregulatorMapper.getAllOfficer();
//        SecureRandom random = new SecureRandom();
//        int index = random.nextInt(allOfficer.size());
        return allOfficer;
    }

    /**
     * 获取所有刚注册的客服
     *
     * @return
     */
    @Override
    public List<SysUser> getOfficersOfNotOnline() {
        return officerregulatorMapper.getOfficersOfNotOnline();
    }

    /**
     * 根据客服回复速率更改评级
     *
     * @return
     */
    @Override
    public int startCounting() {
//        OfficerreguLator officerreguLator = officerregulatorMapper.selectOfficerregulatorById(dto.getLoginId());
        Long userId = SecurityUtils.getUserId();
        SysBackConnectApp sysBackConnectApp = sysBackConnectAppMapper
                .selectOne(new LambdaQueryWrapper<SysBackConnectApp>().eq(SysBackConnectApp::getUserId, userId));
        OfficerreguLator officerreguLator = officerregulatorMapper.selectByUserId(sysBackConnectApp.getUserAppId());
//        OfficerreguLator officerreguLator = officerregulatorMapper.selectByUserId(654973l);
        if (officerreguLator.getStarLevle().compareTo(BigDecimal.valueOf(5.00)) == 0) {
            return 0;
        } else {
            BigDecimal oldValue = officerreguLator.getRecoveryEfficiency();
            BigDecimal increment = BigDecimal.valueOf(0.01);
            BigDecimal newValue = oldValue.add(increment);
            officerreguLator.setRecoveryEfficiency(newValue);
            officerreguLator.setStarLevle(newValue);
            officerregulatorMapper.updateOfficerregulator(officerreguLator);
            return 0;
        }
    }

    /**
     * 客服打分
     *
     * @param dto
     * @return
     */
    @Override
    public int startRating(RatingDTO dto) {
        OfficerreguLator officerreguLator = officerregulatorMapper.selectByUserId(dto.getOfficerId());
        if (dto.getIsFavorable() == 0 || dto.getIsFavorable().equals(0)) {
            officerreguLator.setStarLevle(officerreguLator.getStarLevle().add(OfficerConstant.POSITIVE_FEEDBACK_WITH_A_BONUS_OF_POINTS));
            officerregulatorMapper.updateOfficerregulator(officerreguLator);
        } else if (dto.getOfficerId() == 2 || dto.getIsFavorable().equals(2)) {
            if (officerreguLator.getStarLevle().compareTo(OfficerConstant.NEGATIVE_FEEDBACK_MINUS_POINTS) < 0.00) {
                sysUserMapper.deleteUserById(dto.getOfficerId());
                officerreguLator.setConditionState(2);
                officerreguLator.setStarLevle(OfficerConstant.ZERO_THE_SCORE);
                officerregulatorMapper.updateOfficerregulator(officerreguLator);
            } else {
                officerreguLator.setStarLevle(officerreguLator.getStarLevle().subtract(OfficerConstant.NEGATIVE_FEEDBACK_MINUS_POINTS));
                officerregulatorMapper.updateOfficerregulator(officerreguLator);
            }
        } else {
            officerreguLator.setStarLevle(officerreguLator.getStarLevle().add(OfficerConstant.BONUS_POINTS_FOR_THE_MIDDLE_EVALUATION));
            officerregulatorMapper.updateOfficerregulator(officerreguLator);
        }
        return 0;
    }

}
