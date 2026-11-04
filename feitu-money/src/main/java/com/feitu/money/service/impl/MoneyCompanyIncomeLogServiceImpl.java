package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyCompanyIncomeLogMapper;
import com.feitu.money.domain.MoneyCompanyIncomeLog;
import com.feitu.money.service.IMoneyCompanyIncomeLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 公司账户记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyCompanyIncomeLogServiceImpl extends ServiceImpl<MoneyCompanyIncomeLogMapper, MoneyCompanyIncomeLog> implements IMoneyCompanyIncomeLogService {
    @Autowired
    private MoneyCompanyIncomeLogMapper moneyCompanyIncomeLogMapper;

    /**
     * 查询公司账户记录
     *
     * @param id 公司账户记录主键
     * @return 公司账户记录
     */
    @Override
    public MoneyCompanyIncomeLog selectMoneyCompanyIncomeLogById(Long id) {
        return moneyCompanyIncomeLogMapper.selectMoneyCompanyIncomeLogById(id);
    }

    /**
     * 查询公司账户记录列表
     *
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 公司账户记录
     */
    @Override
    public List<MoneyCompanyIncomeLog> selectMoneyCompanyIncomeLogList(MoneyCompanyIncomeLog moneyCompanyIncomeLog) {
        return moneyCompanyIncomeLogMapper.selectMoneyCompanyIncomeLogList(moneyCompanyIncomeLog);
    }

    /**
     * 新增公司账户记录
     *
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 结果
     */
    @Override
    public int insertMoneyCompanyIncomeLog(MoneyCompanyIncomeLog moneyCompanyIncomeLog) {
            return moneyCompanyIncomeLogMapper.insertMoneyCompanyIncomeLog(moneyCompanyIncomeLog);
    }

    /**
     * 修改公司账户记录
     *
     * @param moneyCompanyIncomeLog 公司账户记录
     * @return 结果
     */
    @Override
    public int updateMoneyCompanyIncomeLog(MoneyCompanyIncomeLog moneyCompanyIncomeLog) {
                moneyCompanyIncomeLog.setUpdateTime(DateUtils.getNowDate());
        return moneyCompanyIncomeLogMapper.updateMoneyCompanyIncomeLog(moneyCompanyIncomeLog);
    }

    /**
     * 批量删除公司账户记录
     *
     * @param ids 需要删除的公司账户记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyIncomeLogByIds(Long[] ids) {
        return moneyCompanyIncomeLogMapper.deleteMoneyCompanyIncomeLogByIds(ids);
    }

    /**
     * 删除公司账户记录信息
     *
     * @param id 公司账户记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyIncomeLogById(Long id) {
        return moneyCompanyIncomeLogMapper.deleteMoneyCompanyIncomeLogById(id);
    }
}
