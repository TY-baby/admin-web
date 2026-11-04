package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyUserConsumediamond;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户在不同主播那里消费的钻石数，用于计算等级Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyUserConsumediamondService extends IService<MoneyUserConsumediamond>
{
    /**
     * 查询用户在不同主播那里消费的钻石数，用于计算等级
     * 
     * @param id 用户在不同主播那里消费的钻石数，用于计算等级主键
     * @return 用户在不同主播那里消费的钻石数，用于计算等级
     */
    public MoneyUserConsumediamond selectMoneyUserConsumediamondById(Long id);

    /**
     * 查询用户在不同主播那里消费的钻石数，用于计算等级列表
     * 
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 用户在不同主播那里消费的钻石数，用于计算等级集合
     */
    public List<MoneyUserConsumediamond> selectMoneyUserConsumediamondList(MoneyUserConsumediamond moneyUserConsumediamond);

    /**
     * 新增用户在不同主播那里消费的钻石数，用于计算等级
     * 
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 结果
     */
    public int insertMoneyUserConsumediamond(MoneyUserConsumediamond moneyUserConsumediamond);

    /**
     * 修改用户在不同主播那里消费的钻石数，用于计算等级
     * 
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 结果
     */
    public int updateMoneyUserConsumediamond(MoneyUserConsumediamond moneyUserConsumediamond);

    /**
     * 批量删除用户在不同主播那里消费的钻石数，用于计算等级
     * 
     * @param ids 需要删除的用户在不同主播那里消费的钻石数，用于计算等级主键集合
     * @return 结果
     */
    public int deleteMoneyUserConsumediamondByIds(Long[] ids);

    /**
     * 删除用户在不同主播那里消费的钻石数，用于计算等级信息
     * 
     * @param id 用户在不同主播那里消费的钻石数，用于计算等级主键
     * @return 结果
     */
    public int deleteMoneyUserConsumediamondById(Long id);
}
