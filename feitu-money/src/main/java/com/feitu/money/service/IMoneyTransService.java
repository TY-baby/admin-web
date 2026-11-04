package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyTrans;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * moneyTransService接口
 * 
 * @author feitu
 * @date 2024-01-31
 */
public interface IMoneyTransService extends IService<MoneyTrans>
{
    /**
     * 查询moneyTrans
     * 
     * @param id moneyTrans主键
     * @return moneyTrans
     */
    public MoneyTrans selectMoneyTransById(Long id);

    /**
     * 查询moneyTrans列表
     * 
     * @param moneyTrans moneyTrans
     * @return moneyTrans集合
     */
    public List<MoneyTrans> selectMoneyTransList(MoneyTrans moneyTrans);

    /**
     * 新增moneyTrans
     * 
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    public int insertMoneyTrans(MoneyTrans moneyTrans);

    /**
     * 修改moneyTrans
     * 
     * @param moneyTrans moneyTrans
     * @return 结果
     */
    public int updateMoneyTrans(MoneyTrans moneyTrans);

    /**
     * 批量删除moneyTrans
     * 
     * @param ids 需要删除的moneyTrans主键集合
     * @return 结果
     */
    public int deleteMoneyTransByIds(Long[] ids);

    /**
     * 删除moneyTrans信息
     * 
     * @param id moneyTrans主键
     * @return 结果
     */
    public int deleteMoneyTransById(Long id);
}
