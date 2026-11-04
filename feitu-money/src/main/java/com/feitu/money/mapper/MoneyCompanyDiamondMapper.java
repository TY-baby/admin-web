package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyCompanyDiamond;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 公司账户Mapper接口
 * 
 * @author feitu
 * @date 2023-11-03
 */
public interface MoneyCompanyDiamondMapper extends BaseMapper<MoneyCompanyDiamond>
{
    /**
     * 查询公司账户
     * 
     * @param id 公司账户主键
     * @return 公司账户
     */
    public MoneyCompanyDiamond selectMoneyCompanyDiamondById(Long id);

    /**
     * 查询公司账户列表
     * 
     * @param moneyCompanyDiamond 公司账户
     * @return 公司账户集合
     */
    public List<MoneyCompanyDiamond> selectMoneyCompanyDiamondList(MoneyCompanyDiamond moneyCompanyDiamond);

    /**
     * 新增公司账户
     * 
     * @param moneyCompanyDiamond 公司账户
     * @return 结果
     */
    public int insertMoneyCompanyDiamond(MoneyCompanyDiamond moneyCompanyDiamond);

    /**
     * 修改公司账户
     * 
     * @param moneyCompanyDiamond 公司账户
     * @return 结果
     */
    public int updateMoneyCompanyDiamond(MoneyCompanyDiamond moneyCompanyDiamond);

    /**
     * 删除公司账户
     * 
     * @param id 公司账户主键
     * @return 结果
     */
    public int deleteMoneyCompanyDiamondById(Long id);

    /**
     * 批量删除公司账户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyCompanyDiamondByIds(Long[] ids);
}
