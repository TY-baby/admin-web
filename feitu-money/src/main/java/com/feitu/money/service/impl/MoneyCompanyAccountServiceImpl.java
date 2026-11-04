package com.feitu.money.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyCompanyAccountMapper;
import com.feitu.money.domain.MoneyCompanyAccount;
import com.feitu.money.service.IMoneyCompanyAccountService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 公司账户Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyCompanyAccountServiceImpl extends ServiceImpl<MoneyCompanyAccountMapper, MoneyCompanyAccount> implements IMoneyCompanyAccountService {
    @Autowired
    private MoneyCompanyAccountMapper moneyCompanyAccountMapper;

    /**
     * 查询公司账户
     *
     * @param id 公司账户主键
     * @return 公司账户
     */
    @Override
    public MoneyCompanyAccount selectMoneyCompanyAccountById(Long id) {
        return moneyCompanyAccountMapper.selectMoneyCompanyAccountById(id);
    }

    /**
     * 查询公司账户列表
     *
     * @param moneyCompanyAccount 公司账户
     * @return 公司账户
     */
    @Override
    public List<MoneyCompanyAccount> selectMoneyCompanyAccountList(MoneyCompanyAccount moneyCompanyAccount) {
        return moneyCompanyAccountMapper.selectMoneyCompanyAccountList(moneyCompanyAccount);
    }

    /**
     * 新增公司账户
     *
     * @param moneyCompanyAccount 公司账户
     * @return 结果
     */
    @Override
    public int insertMoneyCompanyAccount(MoneyCompanyAccount moneyCompanyAccount) {
            return moneyCompanyAccountMapper.insertMoneyCompanyAccount(moneyCompanyAccount);
    }

    /**
     * 修改公司账户
     *
     * @param moneyCompanyAccount 公司账户
     * @return 结果
     */
    @Override
    public int updateMoneyCompanyAccount(MoneyCompanyAccount moneyCompanyAccount) {
        return moneyCompanyAccountMapper.updateMoneyCompanyAccount(moneyCompanyAccount);
    }

    /**
     * 批量删除公司账户
     *
     * @param ids 需要删除的公司账户主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyAccountByIds(Long[] ids) {
        return moneyCompanyAccountMapper.deleteMoneyCompanyAccountByIds(ids);
    }

    /**
     * 删除公司账户信息
     *
     * @param id 公司账户主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyAccountById(Long id) {
        return moneyCompanyAccountMapper.deleteMoneyCompanyAccountById(id);
    }
}
