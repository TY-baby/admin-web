package com.feitu.money.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneySettlementLetterMapper;
import com.feitu.money.domain.MoneySettlementLetter;
import com.feitu.money.service.IMoneySettlementLetterService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 结算函Service业务层处理
 *
 * @author feitu
 * @date 2023-11-10
 */
@Service
public class MoneySettlementLetterServiceImpl extends ServiceImpl<MoneySettlementLetterMapper, MoneySettlementLetter> implements IMoneySettlementLetterService {
    @Autowired
    private MoneySettlementLetterMapper moneySettlementLetterMapper;

    /**
     * 查询结算函
     *
     * @param id 结算函主键
     * @return 结算函
     */
    @Override
    public MoneySettlementLetter selectMoneySettlementLetterById(Long id) {
        return moneySettlementLetterMapper.selectMoneySettlementLetterById(id);
    }

    /**
     * 查询结算函列表
     *
     * @param moneySettlementLetter 结算函
     * @return 结算函
     */
    @Override
    public List<MoneySettlementLetter> selectMoneySettlementLetterList(MoneySettlementLetter moneySettlementLetter) {
        return moneySettlementLetterMapper.selectMoneySettlementLetterList(moneySettlementLetter);
    }

    /**
     * 新增结算函
     *
     * @param moneySettlementLetter 结算函
     * @return 结果
     */
    @Override
    public int insertMoneySettlementLetter(MoneySettlementLetter moneySettlementLetter) {
            return moneySettlementLetterMapper.insertMoneySettlementLetter(moneySettlementLetter);
    }

    /**
     * 修改结算函
     *
     * @param moneySettlementLetter 结算函
     * @return 结果
     */
    @Override
    public int updateMoneySettlementLetter(MoneySettlementLetter moneySettlementLetter) {
        return moneySettlementLetterMapper.updateMoneySettlementLetter(moneySettlementLetter);
    }

    /**
     * 批量删除结算函
     *
     * @param ids 需要删除的结算函主键
     * @return 结果
     */
    @Override
    public int deleteMoneySettlementLetterByIds(Long[] ids) {
        return moneySettlementLetterMapper.deleteMoneySettlementLetterByIds(ids);
    }

    /**
     * 删除结算函信息
     *
     * @param id 结算函主键
     * @return 结果
     */
    @Override
    public int deleteMoneySettlementLetterById(Long id) {
        return moneySettlementLetterMapper.deleteMoneySettlementLetterById(id);
    }
}
