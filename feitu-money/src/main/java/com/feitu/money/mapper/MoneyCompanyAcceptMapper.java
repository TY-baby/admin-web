package com.feitu.money.mapper;

import java.util.List;
import com.feitu.money.domain.MoneyCompanyAccept;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * acceptMapper接口
 * 
 * @author admin
 * @date 2023-12-17
 */
public interface MoneyCompanyAcceptMapper extends BaseMapper<MoneyCompanyAccept>
{
    /**
     * 查询accept
     * 
     * @param id accept主键
     * @return accept
     */
    public MoneyCompanyAccept selectMoneyCompanyAcceptById(Long id);

    /**
     * 查询accept列表
     * 
     * @param moneyCompanyAccept accept
     * @return accept集合
     */
    public List<MoneyCompanyAccept> selectMoneyCompanyAcceptList(MoneyCompanyAccept moneyCompanyAccept);

    /**
     * 新增accept
     * 
     * @param moneyCompanyAccept accept
     * @return 结果
     */
    public int insertMoneyCompanyAccept(MoneyCompanyAccept moneyCompanyAccept);

    /**
     * 修改accept
     * 
     * @param moneyCompanyAccept accept
     * @return 结果
     */
    public int updateMoneyCompanyAccept(MoneyCompanyAccept moneyCompanyAccept);

    /**
     * 删除accept
     * 
     * @param id accept主键
     * @return 结果
     */
    public int deleteMoneyCompanyAcceptById(Long id);

    /**
     * 批量删除accept
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyCompanyAcceptByIds(Long[] ids);
}
