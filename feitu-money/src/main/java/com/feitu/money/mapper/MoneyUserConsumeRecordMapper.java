package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyUserConsumeRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 用户消费记录Mapper接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface MoneyUserConsumeRecordMapper extends BaseMapper<MoneyUserConsumeRecord>
{
    /**
     * 查询用户消费记录
     * 
     * @param id 用户消费记录主键
     * @return 用户消费记录
     */
    public MoneyUserConsumeRecord selectMoneyUserConsumeRecordById(Long id);

    /**
     * 查询用户消费记录列表
     * 
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 用户消费记录集合
     */
    public List<MoneyUserConsumeRecord> selectMoneyUserConsumeRecordList(MoneyUserConsumeRecord moneyUserConsumeRecord);

    /**
     * 新增用户消费记录
     * 
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 结果
     */
    public int insertMoneyUserConsumeRecord(MoneyUserConsumeRecord moneyUserConsumeRecord);

    /**
     * 修改用户消费记录
     * 
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 结果
     */
    public int updateMoneyUserConsumeRecord(MoneyUserConsumeRecord moneyUserConsumeRecord);

    /**
     * 删除用户消费记录
     * 
     * @param id 用户消费记录主键
     * @return 结果
     */
    public int deleteMoneyUserConsumeRecordById(Long id);

    /**
     * 批量删除用户消费记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyUserConsumeRecordByIds(Long[] ids);
}
