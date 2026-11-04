package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyTransferRecordsAlipay;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 转账记录Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyTransferRecordsAlipayService extends IService<MoneyTransferRecordsAlipay>
{
    /**
     * 查询转账记录
     * 
     * @param id 转账记录主键
     * @return 转账记录
     */
    public MoneyTransferRecordsAlipay selectMoneyTransferRecordsAlipayById(Long id);

    /**
     * 查询转账记录列表
     * 
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 转账记录集合
     */
    public List<MoneyTransferRecordsAlipay> selectMoneyTransferRecordsAlipayList(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay);

    /**
     * 新增转账记录
     * 
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 结果
     */
    public int insertMoneyTransferRecordsAlipay(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay);

    /**
     * 修改转账记录
     * 
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 结果
     */
    public int updateMoneyTransferRecordsAlipay(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay);

    /**
     * 批量删除转账记录
     * 
     * @param ids 需要删除的转账记录主键集合
     * @return 结果
     */
    public int deleteMoneyTransferRecordsAlipayByIds(Long[] ids);

    /**
     * 删除转账记录信息
     * 
     * @param id 转账记录主键
     * @return 结果
     */
    public int deleteMoneyTransferRecordsAlipayById(Long id);
}
