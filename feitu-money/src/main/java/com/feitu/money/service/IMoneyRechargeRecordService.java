package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyRechargeRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户充值记录Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyRechargeRecordService extends IService<MoneyRechargeRecord>
{
    /**
     * 查询用户充值记录
     * 
     * @param id 用户充值记录主键
     * @return 用户充值记录
     */
    public MoneyRechargeRecord selectMoneyRechargeRecordById(Long id);

    /**
     * 查询用户充值记录列表
     * 
     * @param moneyRechargeRecord 用户充值记录
     * @return 用户充值记录集合
     */
    public List<MoneyRechargeRecord> selectMoneyRechargeRecordList(MoneyRechargeRecord moneyRechargeRecord);

    /**
     * 新增用户充值记录
     * 
     * @param moneyRechargeRecord 用户充值记录
     * @return 结果
     */
    public int insertMoneyRechargeRecord(MoneyRechargeRecord moneyRechargeRecord);

    /**
     * 修改用户充值记录
     * 
     * @param moneyRechargeRecord 用户充值记录
     * @return 结果
     */
    public int updateMoneyRechargeRecord(MoneyRechargeRecord moneyRechargeRecord);

    /**
     * 批量删除用户充值记录
     * 
     * @param ids 需要删除的用户充值记录主键集合
     * @return 结果
     */
    public int deleteMoneyRechargeRecordByIds(Long[] ids);

    /**
     * 删除用户充值记录信息
     * 
     * @param id 用户充值记录主键
     * @return 结果
     */
    public int deleteMoneyRechargeRecordById(Long id);
}
