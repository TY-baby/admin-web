package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyUserCoin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 酷币Mapper接口
 * 
 * @author admin
 * @date 2023-12-17
 */
public interface MoneyUserCoinMapper extends BaseMapper<MoneyUserCoin>
{
    /**
     * 查询酷币
     * 
     * @param id 酷币主键
     * @return 酷币
     */
    public MoneyUserCoin selectMoneyUserCoinById(Long id);

    /**
     * 查询酷币列表
     * 
     * @param moneyUserCoin 酷币
     * @return 酷币集合
     */
    public List<MoneyUserCoin> selectMoneyUserCoinList(MoneyUserCoin moneyUserCoin);

    /**
     * 新增酷币
     * 
     * @param moneyUserCoin 酷币
     * @return 结果
     */
    public int insertMoneyUserCoin(MoneyUserCoin moneyUserCoin);

    /**
     * 修改酷币
     * 
     * @param moneyUserCoin 酷币
     * @return 结果
     */
    public int updateMoneyUserCoin(MoneyUserCoin moneyUserCoin);

    /**
     * 删除酷币
     * 
     * @param id 酷币主键
     * @return 结果
     */
    public int deleteMoneyUserCoinById(Long id);

    /**
     * 批量删除酷币
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyUserCoinByIds(Long[] ids);
}
