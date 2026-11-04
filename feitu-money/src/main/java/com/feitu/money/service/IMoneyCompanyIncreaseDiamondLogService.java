package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyCompanyIncreaseDiamondLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 公司进账(钻石)记录Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyCompanyIncreaseDiamondLogService extends IService<MoneyCompanyIncreaseDiamondLog>
{
    /**
     * 查询公司进账(钻石)记录
     * 
     * @param id 公司进账(钻石)记录主键
     * @return 公司进账(钻石)记录
     */
    public MoneyCompanyIncreaseDiamondLog selectMoneyCompanyIncreaseDiamondLogById(Long id);

    /**
     * 查询公司进账(钻石)记录列表
     * 
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 公司进账(钻石)记录集合
     */
    public List<MoneyCompanyIncreaseDiamondLog> selectMoneyCompanyIncreaseDiamondLogList(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog);

    /**
     * 新增公司进账(钻石)记录
     * 
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 结果
     */
    public int insertMoneyCompanyIncreaseDiamondLog(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog);

    /**
     * 修改公司进账(钻石)记录
     * 
     * @param moneyCompanyIncreaseDiamondLog 公司进账(钻石)记录
     * @return 结果
     */
    public int updateMoneyCompanyIncreaseDiamondLog(MoneyCompanyIncreaseDiamondLog moneyCompanyIncreaseDiamondLog);

    /**
     * 批量删除公司进账(钻石)记录
     * 
     * @param ids 需要删除的公司进账(钻石)记录主键集合
     * @return 结果
     */
    public int deleteMoneyCompanyIncreaseDiamondLogByIds(Long[] ids);

    /**
     * 删除公司进账(钻石)记录信息
     * 
     * @param id 公司进账(钻石)记录主键
     * @return 结果
     */
    public int deleteMoneyCompanyIncreaseDiamondLogById(Long id);
}
