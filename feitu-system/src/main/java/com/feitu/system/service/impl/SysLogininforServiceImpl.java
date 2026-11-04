package com.feitu.system.service.impl;

import java.util.List;
import java.util.Objects;

import com.feitu.common.constant.BaseConstans;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.lock.KeyLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.system.domain.SysLogininfor;
import com.feitu.system.mapper.SysLogininforMapper;
import com.feitu.system.service.ISysLogininforService;

import static com.feitu.common.constant.BaseConstans.DAILY_STATUS;

/**
 * 系统访问日志情况信息 服务层处理
 *
 * @author feitu
 */
@Service
public class SysLogininforServiceImpl implements ISysLogininforService
{


    @Autowired
    private SysLogininforMapper logininforMapper;
    private final KeyLock<String> keyLock = new KeyLock<String>();

    /**
     * 新增系统登录日志
     *
     * @param logininfor 访问日志对象
     */
    @Override
    public void insertLogininfor(SysLogininfor logininfor)
    {
        logininforMapper.insertLogininfor(logininfor);
    }

    /**
     * 查询系统登录日志集合
     *
     * @param logininfor 访问日志对象
     * @return 登录记录集合
     */
    @Override
    public List<SysLogininfor> selectLogininforList(SysLogininfor logininfor)
    {
        return logininforMapper.selectLogininforList(logininfor);
    }

    /**
     * 批量删除系统登录日志
     *
     * @param infoIds 需要删除的登录日志ID
     * @return 结果
     */
    @Override
    public int deleteLogininforByIds(Long[] infoIds)
    {
        return logininforMapper.deleteLogininforByIds(infoIds);
    }

    /**
     * 清空系统登录日志
     */
    @Override
    public void cleanLogininfor()
    {
        logininforMapper.cleanLogininfor();
    }

    @Override
    public void dailyActivity(SysLogininfor logininfor) {
        keyLock.lock(logininfor.getUserName());
        try {
            List<SysLogininfor> sysLogininfors = logininforMapper.selectDailyActivity(DAILY_STATUS, logininfor.getUserName());
            if (sysLogininfors.size() == 0) {
                logininforMapper.dailyActivity(logininfor);
            } else {
                if (sysLogininfors.size() > 1) {
                    SysLogininfor sysLogininfor = sysLogininfors.get(sysLogininfors.size() - DAILY_STATUS);
                    long min = (DateUtils.getNowDate().getTime() - sysLogininfor.getLoginTime().getTime()) / 1000 / 60;
                    sysLogininfor.setOutTime(DateUtils.getNowDate());
                    sysLogininfor.setTimeDuration(min);
                    sysLogininfor.setDailyStatus(2);
                    logininforMapper.updateDailyActivityName(sysLogininfor);
                }
                SysLogininfor sysLogininfor = sysLogininfors.get(sysLogininfors.size() - DAILY_STATUS);
                long min = (DateUtils.getNowDate().getTime() - sysLogininfor.getLoginTime().getTime()) / 1000 / 60;
                sysLogininfor.setOutTime(DateUtils.getNowDate());
                sysLogininfor.setTimeDuration(min);
                sysLogininfor.setDailyStatus(2);
                logininforMapper.updateDailyActivity(sysLogininfor);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            keyLock.unlock(logininfor.getUserName());
        }
    }


}
