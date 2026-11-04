package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyUserExceptionLogMapper;
import com.feitu.money.domain.MoneyUserExceptionLog;
import com.feitu.money.service.IMoneyUserExceptionLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 用户异常风控Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyUserExceptionLogServiceImpl extends ServiceImpl<MoneyUserExceptionLogMapper, MoneyUserExceptionLog> implements IMoneyUserExceptionLogService {
    @Autowired
    private MoneyUserExceptionLogMapper moneyUserExceptionLogMapper;

    /**
     * 查询用户异常风控
     *
     * @param id 用户异常风控主键
     * @return 用户异常风控
     */
    @Override
    public MoneyUserExceptionLog selectMoneyUserExceptionLogById(Long id) {
        return moneyUserExceptionLogMapper.selectMoneyUserExceptionLogById(id);
    }

    /**
     * 查询用户异常风控列表
     *
     * @param moneyUserExceptionLog 用户异常风控
     * @return 用户异常风控
     */
    @Override
    public List<MoneyUserExceptionLog> selectMoneyUserExceptionLogList(MoneyUserExceptionLog moneyUserExceptionLog) {
        return moneyUserExceptionLogMapper.selectMoneyUserExceptionLogList(moneyUserExceptionLog);
    }

    /**
     * 新增用户异常风控
     *
     * @param moneyUserExceptionLog 用户异常风控
     * @return 结果
     */
    @Override
    public int insertMoneyUserExceptionLog(MoneyUserExceptionLog moneyUserExceptionLog) {
            return moneyUserExceptionLogMapper.insertMoneyUserExceptionLog(moneyUserExceptionLog);
    }

    /**
     * 修改用户异常风控
     *
     * @param moneyUserExceptionLog 用户异常风控
     * @return 结果
     */
    @Override
    public int updateMoneyUserExceptionLog(MoneyUserExceptionLog moneyUserExceptionLog) {
                moneyUserExceptionLog.setUpdateTime(DateUtils.getNowDate());
        return moneyUserExceptionLogMapper.updateMoneyUserExceptionLog(moneyUserExceptionLog);
    }

    /**
     * 批量删除用户异常风控
     *
     * @param ids 需要删除的用户异常风控主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserExceptionLogByIds(Long[] ids) {
        return moneyUserExceptionLogMapper.deleteMoneyUserExceptionLogByIds(ids);
    }

    /**
     * 删除用户异常风控信息
     *
     * @param id 用户异常风控主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserExceptionLogById(Long id) {
        return moneyUserExceptionLogMapper.deleteMoneyUserExceptionLogById(id);
    }
}
