package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyUserCoinRecord;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 酷币记录Service接口
 * 
 * @author admin
 * @date 2023-12-17
 */
public interface IMoneyUserCoinRecordService extends IService<MoneyUserCoinRecord>
{
    /**
     * 查询酷币记录
     * 
     * @param id 酷币记录主键
     * @return 酷币记录
     */
    public MoneyUserCoinRecord selectMoneyUserCoinRecordById(Long id);

    /**
     * 查询酷币记录列表
     * 
     * @param moneyUserCoinRecord 酷币记录
     * @return 酷币记录集合
     */
    public List<MoneyUserCoinRecord> selectMoneyUserCoinRecordList(MoneyUserCoinRecord moneyUserCoinRecord);

    /**
     * 新增酷币记录
     * 
     * @param moneyUserCoinRecord 酷币记录
     * @return 结果
     */
    public int insertMoneyUserCoinRecord(MoneyUserCoinRecord moneyUserCoinRecord);

    /**
     * 修改酷币记录
     * 
     * @param moneyUserCoinRecord 酷币记录
     * @return 结果
     */
    public int updateMoneyUserCoinRecord(MoneyUserCoinRecord moneyUserCoinRecord);

    /**
     * 批量删除酷币记录
     * 
     * @param ids 需要删除的酷币记录主键集合
     * @return 结果
     */
    public int deleteMoneyUserCoinRecordByIds(Long[] ids);

    /**
     * 删除酷币记录信息
     * 
     * @param id 酷币记录主键
     * @return 结果
     */
    public int deleteMoneyUserCoinRecordById(Long id);
}
