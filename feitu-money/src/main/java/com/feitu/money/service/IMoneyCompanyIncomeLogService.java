package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyCompanyIncomeLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 公司账户记录Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyCompanyIncomeLogService extends IService<MoneyCompanyIncomeLog>
{
    /**
     * 查询公司账户记录
     * 
     * @param id 公司账户记录主键
     * @return 公司账户记录
     */
    public MoneyCompanyIncomeLog selectMoneyCompanyIncomeLogById(Long id);

    /**
     * 查询公司账户记录列表
     * 
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 公司账户记录集合
     */
    public List<MoneyCompanyIncomeLog> selectMoneyCompanyIncomeLogList(MoneyCompanyIncomeLog moneyCompanyIncomeLog);

    /**
     * 新增公司账户记录
     * 
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 结果
     */
    public int insertMoneyCompanyIncomeLog(MoneyCompanyIncomeLog moneyCompanyIncomeLog);

    /**
     * 修改公司账户记录
     * 
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 结果
     */
    public int updateMoneyCompanyIncomeLog(MoneyCompanyIncomeLog moneyCompanyIncomeLog);

    /**
     * 批量删除公司账户记录
     * 
     * @param ids 需要删除的公司账户记录主键集合
     * @return 结果
     */
    public int deleteMoneyCompanyIncomeLogByIds(Long[] ids);

    /**
     * 删除公司账户记录信息
     * 
     * @param id 公司账户记录主键
     * @return 结果
     */
    public int deleteMoneyCompanyIncomeLogById(Long id);
}
