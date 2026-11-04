package com.feitu.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.constant.CacheConstants;
import com.feitu.common.constant.Constants;
import com.feitu.common.constant.TokenConstants;
import com.feitu.common.core.domain.entity.SysUser;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.core.domain.model.LoginUser;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.enums.RealAuthStatus;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.utils.mylock.RedisDistributedLock;
import com.feitu.common.utils.user.ExperienceUtils;
import com.feitu.common.utils.jigou.zim.ZimWebClientUtils;
import com.feitu.common.utils.jigou.zim.dto.param.modifyuserinfo.ModifyUserInfo;
import com.feitu.system.domain.vo.InformationMQ;
import com.feitu.system.mapper.SysUserInformationMapper;
import com.feitu.system.service.SysUserInformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;

/**
 * @author 淼宇
 * @description 针对表【sys_user_information(用户个人信息表)】的数据库操作Service实现
 * @createDate 2023-10-24 14:49:23
 */
@Service
public class SysUserInformationServiceImpl extends ServiceImpl<SysUserInformationMapper, SysUserInformation>
        implements SysUserInformationService {

    @Value("${token.app.expireTime}")
    private int expireTime;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    /***
     *	\* @param ids 用户id数组
     *	\* @return com.feitu.common.core.domain.AjaxResult
     *  \* @Date 2023/12/5 17:20
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id数组查询  用户基础信息
     **/
    @Override
    public List<SysUserInformation> getListById(Long[] ids) {
        return baseMapper.getListByIds(Arrays.asList(ids));
    }

    /***
     *	\* @param userId 用户ID
     *  \* @param friendId 关注人id
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:33
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加关注 +1 对方粉丝数+1
     **/
    @Override
    @Transactional
    public boolean incrCare(Long userId, Long friendId) {
        if (this.baseMapper.incrCare(userId) && this.baseMapper.incrFans(friendId)) {
            refreshTokenSysUserInformation(userId);
            refreshTokenSysUserInformation(friendId);
            return true;
        }
        return false;
    }

    /***
     *	\* @param userId 用户ID
     *  \* @param friendId 关注人id
     *	\* @return boolean
     *  \* @Date 2023/10/28 11:33
     *  \* @Author Predator
     *  \* @Description
     *  \*  取消关注 -1 对方粉丝数-1
     **/
    @Override
    @Transactional
    public boolean decrCare(Long userId, Long friendId) {
        if (this.baseMapper.decrCare(userId) && this.baseMapper.decrFans(friendId)) {
            refreshTokenSysUserInformation(userId);
            refreshTokenSysUserInformation(friendId);
            return true;
        }
        return false;
    }


    /***
     *	\* @param userId 增加财富值的用户id
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加财富值
     *  \* 所需经验=等级*（等级+修正值）*修正值，如所需经验=等级*（等级+7）*125；
     **/
    @Override
    public boolean increaseWealthValue(Long userId, Long value) {
        //锁对象
        RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "wealth:" + userId);
        lock.lock();
        try {
            SysUserInformation sysUserInformation = baseMapper.selectById(userId);
            Integer wealthGrade = sysUserInformation.getWealthGrade();
            Long wealthValue = sysUserInformation.getWealthValue();
            sysUserInformation.setWealthValue(wealthValue.longValue() + value.longValue());
            //计算经验加的等级
            while (sysUserInformation.getWealthValue() >= ExperienceUtils.getValue(wealthGrade)) {
                wealthGrade = wealthGrade + 1;
            }
            sysUserInformation.setWealthGrade(wealthGrade);

            if (baseMapper.increaseWealthValue(sysUserInformation)) {
                refreshTokenSysUserInformation(sysUserInformation.getId());
                return true;
            }
        } finally {
            lock.unlock();
        }
        return false;
    }

    /***
     *	\* @param userId 增加魅力的userid
     *	\* @param value 增加的值
     *  \* @Date 2023/10/30 11:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  增加魅力值
     *  \* 所需经验=等级*（等级+修正值）*修正值，如所需经验=等级*（等级+7）*125；
     **/
    @Override
    public boolean increaseCharmValue(Long userId, Long value) {
        RedisDistributedLock lock = new RedisDistributedLock(stringRedisTemplate, "charm:" + userId);
        lock.lock();
        try {
            SysUserInformation sysUserInformation = baseMapper.selectById(userId);
            Integer charmGrade = sysUserInformation.getCharmGrade();
            Long charmValue = sysUserInformation.getCharmValue();
            sysUserInformation.setCharmValue(charmValue + value);

            //计算经验加的等级
            while (sysUserInformation.getCharmValue() >= ExperienceUtils.getValue(charmGrade)) {
                charmGrade = charmGrade + 1;
            }
            sysUserInformation.setCharmGrade(charmGrade);

            if (baseMapper.increaseCharmValue(sysUserInformation)) {
                refreshTokenSysUserInformation(sysUserInformation.getId());
                return true;
            }
        } finally {
            lock.unlock();
        }

        return false;
    }

    /***
     *	\* @param select id或者电话号码
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/10/31 11:24
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id或者电话号码查询个人的 （号码、昵称和id）
     **/
    @Override
    public SysUser getInformation(String select) {
        if (Pattern.matches("^1[3-9]\\d{9}$", select)) {
            return baseMapper.selectPhoneNumber(select);
        }
        return baseMapper.selectId(select);
    }

    /***
     *	\* @return boolean
     *  \* @Date 2023/11/1 17:18
     *  \* @Author Predator
     *  \* @Description
     *  \* 注册用户统计数量
     **/
    @Override
    public boolean increaseUserStatistics() {
        //判断是否存在当月信息统计，使用定时任务UserStatisticsTimerWater.insertIncreaseUserStatistics()方法
        String string = new SimpleDateFormat("yyyy-MM").format(new Date());
        return baseMapper.updateIncreaseUserStatistics(string + "member_count") &&
                baseMapper.updateIncreaseUserStatistics("member_count");
    }

    /***
     *	\* @param   userId 用户id
     *	\* @return com.feitu.common.core.domain.entity.SysUser
     *  \* @Date 2023/11/2 15:05
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据用户id查询头像，性别,昵称
     **/
    @Override
    public SysUserInformation getInformationAXNByID(Long userId) {
        return baseMapper.getInformationAXNByID(userId);
    }

    /**
     * 查询用户认证状态
     *
     * @param userId 用户id
     * @return true 标识认证   false表示未认证
     */
    @Override
    public RealAuthStatus selectRealAuthenticationStatus(Long userId, String name) {
        SysUserInformation sysUserInformation = baseMapper.selectRealAuthenticationStatus(userId);
        if (sysUserInformation.getRealAuthenticationStatus() == 1) {
            return name.equals(baseMapper.selectRealAuthName(sysUserInformation.getRealAuthenticationId())) ?
                    RealAuthStatus.NORMAL : RealAuthStatus.NOMATCH;
        } else {
            return RealAuthStatus.FAIL;
        }
    }

    /***
     *	\* @param informationMQ 审核后修改个人信息
     *  \* @Date 2023/11/18 11:17
     *  \* @Author Predator
     *  \* @Description
     *  \*  mq审核后修改个人信息 security获取不到数据
     **/
    @Override
    public boolean mqUpdateById(InformationMQ informationMQ) {
        return baseMapper.mqUpdateById(informationMQ);
    }

    /***
     *	\* @param sysUserInformation 修改信息
     *	\* @return boolean
     *  \* @Date 2023/11/18 20:32
     *  \* @Author Predator
     *  \* @Description
     *  \*  app修改可以修改的个人信息
     **/
    @Override
    public boolean updatePersonalInformation(SysUserInformation sysUserInformation) {
        if (baseMapper.updatePersonalInformation(sysUserInformation)) {
            refreshTokenSysUserInformation(sysUserInformation.getId());
            return true;
        }
        return false;
    }

    /***
     *	\* @param id 修改id
     *	\* @param dressUp 个人装扮json
     *	\* @return boolean
     *  \* @Date 2023/11/22 16:11
     *  \* @Author Predator
     *  \* @Description
     *  \* 修改个人装扮 和贵族 信息
     **/
    @Override
    public boolean updateDressUp(SysUserInformation sysUserInformation) {
        if (baseMapper.updateDressUp(sysUserInformation)) {
            refreshTokenSysUserInformation(sysUserInformation.getId());
            return true;
        }
        return false;
    }

    /***
     *	\* @param id 查询人id
     *	\* @return boolean
     *  \* @Date 2023/11/24 18:09
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据id查询 是否 实名认证 true认证， false认证
     **/
    @Override
    public boolean selectRealAuth(Long id) {
        return 1 == baseMapper.selectRealAuth(id);
    }

    /**
     * @param userId 用户id
     * @return boolean
     * @Date 2023/12/26 14:41
     * @Author Predator
     * @Description 查询用户认证信息
     **/
    @Override
    public Map<String, String> selectRealAuthInfo(Long userId) {
        Map<String, Map<String, String>> stringMapMap = baseMapper.selectRealAuthInfo(userId);
        SymmetricCrypto symmetricCrypto = new SymmetricCrypto(SymmetricAlgorithm.AES, "FeiTu&XinHuoHuYu".getBytes());
        Map<String, String> stringStringMap = stringMapMap.get(userId);
        //未实名时   身份证解码报错
        stringStringMap.put("Id_No", symmetricCrypto.decryptStr(stringStringMap.get("Id_No")));
        return stringStringMap;
    }


    /***
     *	\* @param sysUserInformation 人工审核后个人信息的数据
     *	\* @return boolean
     *  \* @Date 2023/11/25 15:37
     *  \* @Author Predator
     *  \* @Description
     *  \* 人工审核后个人信息的数据更新存储
     **/
    @Override
    public boolean updateArtificialExamine(SysUserInformation sysUserInformation) {
        if (baseMapper.updateArtificialExamine(sysUserInformation)) {
            refreshTokenSysUserInformation(sysUserInformation.getId());
            return true;
        }
        return false;
    }

    /***
     *	\* @param realAuthId 身份证数据id
     *	\* @return boolean
     *  \* @Date 2023/12/9 15:58
     *  \* @Author Predator
     *  \* @Description
     *  \*  验证身份证是已经绑定到最大上限
     **/
    @Override
    public boolean getCheckRealAuth(Long realAuthId) {
        //返回的是空集合
        List<Long> result = baseMapper.getCheckRealAuth(realAuthId);
        //检验用户绑定三个账号后上限
        return result.size() < 3;
    }

    /**
     * @param nickName 昵称
     * @return boolean
     * @Date 2024/1/6 15:41
     * @Author Predator
     * @Description 判断昵称是否存在 ture 存在  false 不存在
     **/
    @Override
    public boolean existNickName(Long userId, String nickName) {
        return ObjectUtil.isNotEmpty(baseMapper.existNickName(userId, nickName));
    }

    /***
     *	\* @param userId 用户id
     *  \* @Date 2023/12/15 10:42
     *  \* @Author Predator
     *  \* @Description
     *  \*  异步根据用户id刷新个人信息数据
     **/
    public void refreshTokenSysUserInformation(Long userId) {
        //根据userId获取用户token
        String token = redisCache.getCacheObject(Constants.APP_LOGIN_USERID_KEY + userId);
        if (StringUtils.isNotEmpty(token)) {
            //根据token获取用户信息
            LoginUser loginUser = redisCache.getCacheObject(token);
            SysUserInformation refresh = getById(userId);
            //加入刷新
            loginUser.getSysUserApp().setSysUserInformation(refresh);

            loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * TokenConstants.MILLIS_MINUTE);
            // 根据uuid将loginUser缓存
            String userKey = CacheConstants.APP_LOGIN_TOKEN_KEY + loginUser.getToken();
            redisCache.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);

            //zim修改
//            modifyZimInformation(refresh);
        }
    }

    /**
     * @param sysUserInformation 个人信息
     * @Date 2024/1/19 14:22
     * @Author Predator
     * @Description
     **/
    public boolean modifyZimInformation(SysUserInformation sysUserInformation) {
        return zim(sysUserInformation);
    }

    /**
     * @param userId 个人id
     * @Date 2024/1/19 14:19
     * @Author Predator
     * @Description 修改 zim个人信息
     **/
    public boolean modifyZimInformation(Long userId) {
        return zim(getById(userId));
    }

    private boolean zim(SysUserInformation sysUserInformation) {
        return ZimWebClientUtils.modifyInfoOne(new ModifyUserInfo(sysUserInformation.getNickName()
                , sysUserInformation.getAvatar(), sysUserInformation));
    }

}




