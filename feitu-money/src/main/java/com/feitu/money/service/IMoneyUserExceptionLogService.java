package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyUserExceptionLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户异常风控Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyUserExceptionLogService extends IService<MoneyUserExceptionLog>
{
    /**
     * 查询用户异常风控
     * 
     * @param id 用户异常风控主键
     * @return 用户异常风控
     */
    public MoneyUserExceptionLog selectMoneyUserExceptionLogById(Long id);

    /**
     * 查询用户异常风控列表
     * 
     * @param moneyUserExceptionLog 用户异常风控
     * @return 用户异常风控集合
     */
    public List<MoneyUserExceptionLog> selectMoneyUserExceptionLogList(MoneyUserExceptionLog moneyUserExceptionLog);

    /**
     * 新增用户异常风控
     * 
     * @param moneyUserExceptionLog 用户异常风控
     * @return 结果
     */
    public int insertMoneyUserExceptionLog(MoneyUserExceptionLog moneyUserExceptionLog);

    /**
     * 修改用户异常风控
     * 
     * @param moneyUserExceptionLog 用户异常风控
     * @return 结果
     */
    public int updateMoneyUserExceptionLog(MoneyUserExceptionLog moneyUserExceptionLog);

    /**
     * 批量删除用户异常风控
     * 
     * @param ids 需要删除的用户异常风控主键集合
     * @return 结果
     */
    public int deleteMoneyUserExceptionLogByIds(Long[] ids);

    /**
     * 删除用户异常风控信息
     * 
     * @param id 用户异常风控主键
     * @return 结果
     */
    public int deleteMoneyUserExceptionLogById(Long id);
}
