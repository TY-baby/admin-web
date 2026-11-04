package com.feitu.money.service;

import java.util.List;
import com.feitu.money.domain.MoneyFamilyBean;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 家族账号金豆Service接口
 * 
 * @author feitu
 * @date 2023-10-24
 */
public interface IMoneyFamilyBeanService extends IService<MoneyFamilyBean>
{
    /**
     * 查询家族账号金豆
     * 
     * @param id 家族账号金豆主键
     * @return 家族账号金豆
     */
    public MoneyFamilyBean selectMoneyFamilyBeanById(Long id);

    /**
     * 查询家族账号金豆列表
     * 
     * @param moneyFamilyBean 家族账号金豆
     * @return 家族账号金豆集合
     */
    public List<MoneyFamilyBean> selectMoneyFamilyBeanList(MoneyFamilyBean moneyFamilyBean);

    /**
     * 新增家族账号金豆
     * 
     * @param moneyFamilyBean 家族账号金豆
     * @return 结果
     */
    public int insertMoneyFamilyBean(MoneyFamilyBean moneyFamilyBean);

    /**
     * 修改家族账号金豆
     * 
     * @param moneyFamilyBean 家族账号金豆
     * @return 结果
     */
    public int updateMoneyFamilyBean(MoneyFamilyBean moneyFamilyBean);

    /**
     * 批量删除家族账号金豆
     * 
     * @param ids 需要删除的家族账号金豆主键集合
     * @return 结果
     */
    public int deleteMoneyFamilyBeanByIds(Long[] ids);

    /**
     * 删除家族账号金豆信息
     * 
     * @param id 家族账号金豆主键
     * @return 结果
     */
    public int deleteMoneyFamilyBeanById(Long id);
}
