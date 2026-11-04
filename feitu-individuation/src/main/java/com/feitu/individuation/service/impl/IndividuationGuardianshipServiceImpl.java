package com.feitu.individuation.service.impl;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.MD5Util;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.redis.RedisUtils;
import com.feitu.individuation.domain.IndividuationGuardianshipPrompt;
import com.feitu.individuation.service.IIndividuationGuardianshipPromptService;
import com.feitu.individuation.utils.DurationUtils;
import org.elasticsearch.common.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationGuardianshipMapper;
import com.feitu.individuation.domain.IndividuationGuardianship;
import com.feitu.individuation.service.IIndividuationGuardianshipService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.baomidou.mybatisplus.core.toolkit.StringPool.ONE;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.individuation.constant.BaseConstans.GUARDIANSHIP_MESS_0;

/**
 * 青少年监护模式Service业务层处理
 *
 * @author LJ
 * @date 2024-01-04
 */
@Service
public class IndividuationGuardianshipServiceImpl extends ServiceImpl<IndividuationGuardianshipMapper, IndividuationGuardianship> implements IIndividuationGuardianshipService {
    @Autowired
    private IndividuationGuardianshipMapper individuationGuardianshipMapper;
    @Autowired
    private IIndividuationGuardianshipPromptService individuationGuardianshipPromptService;
    @Autowired
    private RedisUtils redisUtils;

    /**
     * 查询青少年监护模式
     *
     * @param guardianshipId 青少年监护模式主键
     * @return 青少年监护模式
     */
    @Override
    public IndividuationGuardianship selectIndividuationGuardianshipByGuardianshipId(Long guardianshipId) {
        return individuationGuardianshipMapper.selectIndividuationGuardianshipByGuardianshipId(guardianshipId);
    }

    /**
     * 查询青少年监护模式列表
     *
     * @param individuationGuardianship 青少年监护模式
     * @return 青少年监护模式
     */
    @Override
    public List<IndividuationGuardianship> selectIndividuationGuardianshipList(IndividuationGuardianship individuationGuardianship) {
        return individuationGuardianshipMapper.selectIndividuationGuardianshipList(individuationGuardianship);
    }

    /**
     * 新增青少年监护模式
     *
     * @param individuationGuardianship 青少年监护模式
     * @return 结果
     */
    @Override
    public int insertIndividuationGuardianship(IndividuationGuardianship individuationGuardianship) {

        IndividuationGuardianship ig = individuationGuardianshipMapper.selectOne(
                new LambdaQueryWrapper<IndividuationGuardianship>()
                        .eq(IndividuationGuardianship::getUserId, individuationGuardianship.getUserId())
        );
        individuationGuardianship.setLoginTime(LocalDateTime.now());
        individuationGuardianship.setGuardianshipStatus(ONE);
        individuationGuardianship.setPassword(MD5Util.getMD5Hash(individuationGuardianship.getPassword()));
        if (ig == null) {
            individuationGuardianship.setCreateTime(LocalDateTime.now());
            individuationGuardianshipMapper.insertIndividuationGuardianship(individuationGuardianship);
        } else {
            individuationGuardianship.setGuardianshipId(ig.getGuardianshipId());
            individuationGuardianshipMapper.updateById(individuationGuardianship);
        }
        // 插入时间限制
        DurationUtils.setRedisDuration(individuationGuardianship.getUserId(), individuationGuardianshipPromptService);
        return 1;
    }

    /**
     * 修改青少年监护模式
     *
     * @param individuationGuardianship 青少年监护模式
     * @return 结果
     */
    @Override
    public int updateIndividuationGuardianship(IndividuationGuardianship individuationGuardianship) {
        return individuationGuardianshipMapper.updateIndividuationGuardianship(individuationGuardianship);
    }

    /**
     * 批量删除青少年监护模式
     *
     * @param guardianshipIds 需要删除的青少年监护模式主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationGuardianshipByGuardianshipIds(Long[] guardianshipIds) {
        return individuationGuardianshipMapper.deleteIndividuationGuardianshipByGuardianshipIds(guardianshipIds);
    }

    /**
     * 删除青少年监护模式信息
     *
     * @param guardianshipId 青少年监护模式主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationGuardianshipByGuardianshipId(Long guardianshipId) {
        return individuationGuardianshipMapper.deleteIndividuationGuardianshipByGuardianshipId(guardianshipId);
    }

    /**
     * 关闭青少年监护模式
     *
     * @param password
     * @return 结果
     */
    public int close(String password) {
        Long userId = SecurityUtils.getUserId();
        String ps = MD5Util.getMD5Hash(password);
        IndividuationGuardianship individuationGuardianship = individuationGuardianshipMapper.selectOne(
                new LambdaQueryWrapper<IndividuationGuardianship>()
                        .eq(IndividuationGuardianship::getUserId, userId)
                        .eq(IndividuationGuardianship::getPassword, ps)
        );
        if (individuationGuardianship == null) throw new BaseException("监护密码错误");
        return individuationGuardianshipMapper.close(userId);
    }

    /**
     * 根据用户id查看青少年模式状态
     */
    public String findByUserId(Long userId) {
//        查看当前时间是否在限制阶段
        IndividuationGuardianshipPrompt one = individuationGuardianshipPromptService.getOne();
        LocalDateTime now = LocalDateTime.now();
        //设置限制开始时间
        LocalDateTime startOfNextDay = now.withHour(one.getStartTime().getHour()).truncatedTo(ChronoUnit.HOURS);
        //设置限制结束时间
        LocalDateTime endOfDay = now.withHour(one.getEndTime().getHour()).truncatedTo(ChronoUnit.HOURS);
        //判断当前时间是否在开始时间之后和结束时间之前
        if (now.isAfter(startOfNextDay) || now.isBefore(endOfDay)) {
            //当前禁止登录
            return THREE_STRING;
        } else {
            // 获取是否被限制使用
            if (DurationUtils.isTimeout(userId)) return TWO_STRING;
            IndividuationGuardianship individuationGuardianship = individuationGuardianshipMapper.selectOne(
                    new LambdaQueryWrapper<IndividuationGuardianship>()
                            .eq(IndividuationGuardianship::getUserId, userId)
            );
            return individuationGuardianship.getGuardianshipStatus();
        }
    }

    /**
     * 用户登录时调用接口
     */
    public String loginByUserId(Long userId) {
        IndividuationGuardianship individuationGuardianship = individuationGuardianshipMapper.selectOne(
                new LambdaQueryWrapper<IndividuationGuardianship>()
                        .eq(IndividuationGuardianship::getUserId, userId)
        );
        String status = individuationGuardianship.getGuardianshipStatus();
        if (ONE_STRING.equals(status) || TWO_STRING.equals(status)) {
            individuationGuardianship.setLoginTime(LocalDateTime.now());
            individuationGuardianship.setGuardianshipStatus(ONE_STRING);
            individuationGuardianshipMapper.updateById(individuationGuardianship);
            // 插入时间限制
            DurationUtils.setRedisDuration(individuationGuardianship.getUserId(), individuationGuardianshipPromptService);
            return ONE_STRING;
        }
        //当前禁止登录
        return THREE_STRING;
    }

    /**
     * 上线40分钟需重新输入监护密码
     */
    public int again(IndividuationGuardianship individuationGuardianship) {
        individuationGuardianship.setPassword(MD5Util.getMD5Hash(individuationGuardianship.getPassword()));
        IndividuationGuardianship ig = individuationGuardianshipMapper.selectOne(
                new LambdaQueryWrapper<IndividuationGuardianship>()
                        .eq(IndividuationGuardianship::getUserId, individuationGuardianship.getUserId())
                        .eq(IndividuationGuardianship::getPassword, individuationGuardianship.getPassword())
        );
        if (ig == null) throw new BaseException(GUARDIANSHIP_MESS_0);
        // 插入时间限制
        DurationUtils.setRedisDuration(individuationGuardianship.getUserId(), individuationGuardianshipPromptService);
        return individuationGuardianshipMapper.again(individuationGuardianship);
    }

    /**
     * 修改状态
     */
    public int saveStatus(IndividuationGuardianship individuationGuardianship) {
        return individuationGuardianshipMapper.saveStatus(individuationGuardianship);
    }

    /**
     * 获取当前用户是否开启青少年模式
     */
    public String getStatus() {
        Long userId = SecurityUtils.getUserId();
        String status = individuationGuardianshipMapper.getStatus(userId);
        return Strings.isEmpty(status) ? ZERO_STRING : status;
    }
}
