package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyAnchorBean;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.money.domain.MoneyAnchorBeanRecord;

/**
 * 主播收益Service接口
 *
 * @author feitu
 * @date 2023-12-01
 */
public interface IMoneyAnchorBeanService extends IService<MoneyAnchorBean>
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
     * 批量删除主播收益
     *
     * @param ids 需要删除的主播收益主键集合
     * @return 结果
     */
    public int deleteMoneyAnchorBeanByIds(Long[] ids);

    /**
     * 删除主播收益信息
     *
     * @param id 主播收益主键
     * @return 结果
     */
    public int deleteMoneyAnchorBeanById(Long id);

    List<MoneyAnchorBeanRecord> selectMoneyAnchorBeanRecordList(MoneyAnchorBean moneyAnchorBean);
}
