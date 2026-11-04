package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneySettlementLetter;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 结算函Mapper接口
 * 
 * @author feitu
 * @date 2023-11-10
 */
public interface MoneySettlementLetterMapper extends BaseMapper<MoneySettlementLetter>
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
     * 删除结算函
     * 
     * @param id 结算函主键
     * @return 结果
     */
    public int deleteMoneySettlementLetterById(Long id);

    /**
     * 批量删除结算函
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneySettlementLetterByIds(Long[] ids);
}
