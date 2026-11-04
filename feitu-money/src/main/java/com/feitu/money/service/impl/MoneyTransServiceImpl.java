package com.feitu.money.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.feitu.money.mapper.TopUpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyTransMapper;
import com.feitu.money.domain.MoneyTrans;
import com.feitu.money.service.IMoneyTransService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

/**
 * moneyTransService业务层处理
 *
 * @author feitu
 * @date 2024-01-31
 */
@Service
public class MoneyTransServiceImpl extends ServiceImpl<MoneyTransMapper, MoneyTrans> implements IMoneyTransService {
    @Autowired
    private MoneyTransMapper moneyTransMapper;
    @Autowired
    private TopUpMapper topUpMapper;
    /**
     * 查询moneyTrans
     *
     * @param id moneyTrans主键
     * @return moneyTrans
     */
    @Override
    public MoneyTrans selectMoneyTransById(Long id) {
        return moneyTransMapper.selectMoneyTransById(id);
    }

    /**
     * 查询moneyTrans列表
     *
     * @param moneyTrans moneyTrans
     * @return moneyTrans
     */
    @Override
    public List<MoneyTrans> selectMoneyTransList(MoneyTrans moneyTrans) {
        return moneyTransMapper.selectMoneyTransList(moneyTrans);
    }

    /**
     * 新增moneyTrans
     *
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    @Override
    public int insertMoneyTrans(MoneyTrans moneyTrans) {
            return moneyTransMapper.insertMoneyTrans(moneyTrans);
    }

    /**
     * 修改moneyTrans
     *
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    @Override
    @Transactional
    public int updateMoneyTrans(MoneyTrans moneyTrans) {
        int i=0;
        int m=0;
        if(!moneyTrans.getStatus().equals("提现成功")){
            i=topUpMapper.anchorBeanPlus(moneyTrans.getAmount().multiply(new BigDecimal("10")).toString(), moneyTrans.getUserId());
        }else {
            i=1;
        }
        //改状态
        m=moneyTransMapper.updateMoneyTrans(moneyTrans);
        if(i==0||m==0){
            throw new RuntimeException("提现收益回退失败");
        }
        return 1;
    }

    /**
     * 批量删除moneyTrans
     *
     * @param ids 需要删除的moneyTrans主键
     * @return 结果
     */
    @Override
    public int deleteMoneyTransByIds(Long[] ids) {
        return moneyTransMapper.deleteMoneyTransByIds(ids);
    }

    /**
     * 删除moneyTrans信息
     *
     * @param id moneyTrans主键
     * @return 结果
     */
    @Override
    public int deleteMoneyTransById(Long id) {
        return moneyTransMapper.deleteMoneyTransById(id);
    }
}
