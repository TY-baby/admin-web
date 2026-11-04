package com.feitu.money.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.feitu.money.domain.MoneyAnchorBeanRecord;
import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.mapper.MoneyTransMapper;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyAnchorBeanMapper;
import com.feitu.money.domain.MoneyAnchorBean;
import com.feitu.money.service.IMoneyAnchorBeanService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 主播收益Service业务层处理
 *
 * @author feitu
 * @date 2023-12-01
 */
@Service
public class MoneyAnchorBeanServiceImpl extends ServiceImpl<MoneyAnchorBeanMapper, MoneyAnchorBean> implements IMoneyAnchorBeanService {
    @Autowired
    private MoneyAnchorBeanMapper moneyAnchorBeanMapper;
    @Autowired
    private MoneyTransMapper moneyTransMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;

    /**
     * 查询主播收益
     *
     * @param id 主播收益主键
     * @return 主播收益
     */
    @Override
    public MoneyAnchorBean selectMoneyAnchorBeanById(Long id) {
        return moneyAnchorBeanMapper.selectMoneyAnchorBeanById(id);
    }

    /**
     * 查询主播收益列表
     *
     * @param moneyAnchorBean 主播收益
     * @return 主播收益
     */
    @Override
    public List<MoneyAnchorBean> selectMoneyAnchorBeanList(MoneyAnchorBean moneyAnchorBean) {
        List<MoneyAnchorBean> moneyAnchorBeans = moneyAnchorBeanMapper.selectMoneyAnchorBeanList(moneyAnchorBean);
        //记录当天开始时间和结束时间
        DateTime startTime = DateUtil.beginOfDay(new Date());
        DateTime endTime = DateUtil.endOfDay(new Date());

        for (MoneyAnchorBean anchorBean : moneyAnchorBeans) {
            anchorBean.setNickName(sysUserInformationMapper.findNickName(anchorBean.getAnchorId()));
            //获取当天体现记录总和
            BigDecimal sum =moneyTransMapper.selectSumDayAmount(anchorBean.getAnchorId(),startTime,endTime)
                    .stream().map(MoneyTrans::getAmount) //处理如果当天体现多条数据处理
                    .reduce(BigDecimal.ZERO, BigDecimal::add); //聚合函数
            if (ObjectUtil.isNotEmpty(sum)) {
                anchorBean.setDayAccumulate(sum);
            } else {
                anchorBean.setDayAccumulate(BigDecimal.ZERO);
            }
        }
        return moneyAnchorBeans;
    }

    /**
     * 新增主播收益
     *
     * @param moneyAnchorBean 主播收益
     * @return 结果
     */
    @Override
    public int insertMoneyAnchorBean(MoneyAnchorBean moneyAnchorBean) {
        return moneyAnchorBeanMapper.insertMoneyAnchorBean(moneyAnchorBean);
    }

    /**
     * 修改主播收益
     *
     * @param moneyAnchorBean 主播收益
     * @return 结果
     */
    @Override
    public int updateMoneyAnchorBean(MoneyAnchorBean moneyAnchorBean) {
        return moneyAnchorBeanMapper.updateMoneyAnchorBean(moneyAnchorBean);
    }

    /**
     * 批量删除主播收益
     *
     * @param ids 需要删除的主播收益主键
     * @return 结果
     */
    @Override
    public int deleteMoneyAnchorBeanByIds(Long[] ids) {
        return moneyAnchorBeanMapper.deleteMoneyAnchorBeanByIds(ids);
    }

    /**
     * 删除主播收益信息
     *
     * @param id 主播收益主键
     * @return 结果
     */
    @Override
    public int deleteMoneyAnchorBeanById(Long id) {
        return moneyAnchorBeanMapper.deleteMoneyAnchorBeanById(id);
    }

    @Override
    public List<MoneyAnchorBeanRecord> selectMoneyAnchorBeanRecordList(MoneyAnchorBean moneyAnchorBean) {
        return moneyAnchorBeanMapper.selectMoneyAnchorBeanRecordList(moneyAnchorBean);
    }
}
