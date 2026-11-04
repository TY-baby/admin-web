package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyCompanyIncreaseDiamondLogMapper;
import com.feitu.money.domain.MoneyCompanyIncreaseDiamondLog;
import com.feitu.money.service.IMoneyCompanyIncreaseDiamondLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 公司进账(钻石)记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyCompanyIncreaseDiamondLogServiceImpl extends ServiceImpl<MoneyCompanyIncreaseDiamondLogMapper, MoneyCompanyIncreaseDiamondLog> implements IMoneyCompanyIncreaseDiamondLogService {
    @Autowired
    private MoneyCompanyIncreaseDiamondLogMapper moneyCompanyIncreaseDiamondLogMapper;

    /**
     * 查询公司进账(钻石)记录
     *
     * @param id 公司进账(钻石)记录主键
     * @return 公司进账(钻石)记录
     */
    @Override
    public MoneyCompanyIncreaseDiamondLog selectMoneyCompanyIncreaseDiamondLogById(Long id) {
        return moneyCompanyIncreaseDiamondLogMapper.selectMoneyCompanyIncreaseDiamondLogById(id);
    }

    /**
     * 查询公司进账(钻石)记录列表
     *
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 公司进账(钻石)记录
     */
    @Override
    public List<MoneyCompanyIncreaseDiamondLog> selectMoneyCompanyIncreaseDiamondLogList(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog) {
        return moneyCompanyIncreaseDiamondLogMapper.selectMoneyCompanyIncreaseDiamondLogList(moneyCompanyIncreaseDiamondLog);
    }

    /**
     * 新增公司进账(钻石)记录
     *
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 结果
     */
    @Override
    public int insertMoneyCompanyIncreaseDiamondLog(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog) {
            return moneyCompanyIncreaseDiamondLogMapper.insertMoneyCompanyIncreaseDiamondLog(moneyCompanyIncreaseDiamondLog);
    }

    /**
     * 修改公司进账(钻石)记录
     *
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 结果
     */
    @Override
    public int updateMoneyCompanyIncreaseDiamondLog(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog) {
                moneyCompanyIncreaseDiamondLog.setUpdateTime(DateUtils.getNowDate());
        return moneyCompanyIncreaseDiamondLogMapper.updateMoneyCompanyIncreaseDiamondLog(moneyCompanyIncreaseDiamondLog);
    }

    /**
     * 批量删除公司进账(钻石)记录
     *
     * @param ids 需要删除的公司进账(钻石)记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyIncreaseDiamondLogByIds(Long[] ids) {
        return moneyCompanyIncreaseDiamondLogMapper.deleteMoneyCompanyIncreaseDiamondLogByIds(ids);
    }

    /**
     * 删除公司进账(钻石)记录信息
     *
     * @param id 公司进账(钻石)记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyIncreaseDiamondLogById(Long id) {
        return moneyCompanyIncreaseDiamondLogMapper.deleteMoneyCompanyIncreaseDiamondLogById(id);
    }
}
