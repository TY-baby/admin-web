package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneySettlementLetter;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 结算函Service接口
 * 
 * @author feitu
 * @date 2023-11-10
 */
public interface IMoneySettlementLetterService extends IService<MoneySettlementLetter>
{
    /**
     * 查询结算函
     * 
     * @param id 结算函主键
     * @return 结算函
     */
    public MoneySettlementLetter selectMoneySettlementLetterById(Long id);

    /**
     * 查询结算函列表
     * 
     * @param moneySettlementLetter 结算函
     * @return 结算函集合
     */
    public List<MoneySettlementLetter> selectMoneySettlementLetterList(MoneySettlementLetter moneySettlementLetter);

    /**
     * 新增结算函
     * 
     * @param moneySettlementLetter 结算函
     * @return 结果
     */
    public int insertMoneySettlementLetter(MoneySettlementLetter moneySettlementLetter);

    /**
     * 修改结算函
     * 
     * @param moneySettlementLetter 结算函
     * @return 结果
     */
    public int updateMoneySettlementLetter(MoneySettlementLetter moneySettlementLetter);

    /**
     * 批量删除结算函
     * 
     * @param ids 需要删除的结算函主键集合
     * @return 结果
     */
    public int deleteMoneySettlementLetterByIds(Long[] ids);

    /**
     * 删除结算函信息
     * 
     * @param id 结算函主键
     * @return 结果
     */
    public int deleteMoneySettlementLetterById(Long id);
}
