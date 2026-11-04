package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyCompanyAccount;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 公司账户Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyCompanyAccountService extends IService<MoneyCompanyAccount>
{
    /**
     * 查询公司账户
     * 
     * @param id 公司账户主键
     * @return 公司账户
     */
    public MoneyCompanyAccount selectMoneyCompanyAccountById(Long id);

    /**
     * 查询公司账户列表
     * 
     * @param moneyCompanyAccount 公司账户
     * @return 公司账户集合
     */
    public List<MoneyCompanyAccount> selectMoneyCompanyAccountList(MoneyCompanyAccount moneyCompanyAccount);

    /**
     * 新增公司账户
     * 
     * @param moneyCompanyAccount 公司账户
     * @return 结果
     */
    public int insertMoneyCompanyAccount(MoneyCompanyAccount moneyCompanyAccount);

    /**
     * 修改公司账户
     * 
     * @param moneyCompanyAccount 公司账户
     * @return 结果
     */
    public int updateMoneyCompanyAccount(MoneyCompanyAccount moneyCompanyAccount);

    /**
     * 批量删除公司账户
     * 
     * @param ids 需要删除的公司账户主键集合
     * @return 结果
     */
    public int deleteMoneyCompanyAccountByIds(Long[] ids);

    /**
     * 删除公司账户信息
     * 
     * @param id 公司账户主键
     * @return 结果
     */
    public int deleteMoneyCompanyAccountById(Long id);
}
