package com.feitu.money.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.feitu.money.domain.MoneyAnchorBean;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.money.domain.MoneyAnchorBeanRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 主播收益Mapper接口
 *
 * @author feitu
 * @date 2023-12-01
 */
public interface MoneyAnchorBeanMapper extends BaseMapper<MoneyAnchorBean>
{
    /**
     * 查询主播收益
     *
     * @param id 主播收益主键
     * @return 主播收益
     */
    public MoneyAnchorBean selectMoneyAnchorBeanById(Long id);

    /**
     * 查询主播收益列表
     *
     * @param moneyAnchorBean 主播收益
     * @return 主播收益集合
     */
    public List<MoneyAnchorBean> selectMoneyAnchorBeanList(MoneyAnchorBean moneyAnchorBean);

    /**
     * 新增主播收益
     *
     * @param moneyAnchorBean 主播收益
     * @return 结果
     */
    public int insertMoneyAnchorBean(MoneyAnchorBean moneyAnchorBean);

    /**
     * 修改主播收益
     *
     * @param moneyAnchorBean 主播收益
     * @return 结果
     */
    public int updateMoneyAnchorBean(MoneyAnchorBean moneyAnchorBean);

    /**
     * 删除主播收益
     *
     * @param id 主播收益主键
     * @return 结果
     */
    public int deleteMoneyAnchorBeanById(Long id);

    /**
     * 批量删除主播收益
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoneyAnchorBeanByIds(Long[] ids);

    List<MoneyAnchorBeanRecord> selectMoneyAnchorBeanRecordList(MoneyAnchorBean moneyAnchorBean);

    /**
     * @param userId 用户ID
     * @param money 金钱
     * @return boolean
     * @Date 2024/2/29 10:58
     * @Author Predator
     * @Description 扣减收益
     **/
    boolean reduceAnchorBean(@Param("userId") Long userId, @Param("money") String money);

    /**
     * @param userId 用户id
     * @return BigDecimal
     * @Date 2024/2/29 11:23
     * @Author Predator
     * @Description 根据用户id查询用户账户
     **/
    BigDecimal selectByUserId(@Param("userId") Long userId);
}
