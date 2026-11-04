package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyFamilyBeanMapper;
import com.feitu.money.domain.MoneyFamilyBean;
import com.feitu.money.service.IMoneyFamilyBeanService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 家族账号金豆Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyFamilyBeanServiceImpl extends ServiceImpl<MoneyFamilyBeanMapper, MoneyFamilyBean> implements IMoneyFamilyBeanService {
    @Autowired
    private MoneyFamilyBeanMapper moneyFamilyBeanMapper;

    /**
     * 查询家族账号金豆
     *
     * @param id 家族账号金豆主键
     * @return 家族账号金豆
     */
    @Override
    public MoneyFamilyBean selectMoneyFamilyBeanById(Long id) {
        return moneyFamilyBeanMapper.selectMoneyFamilyBeanById(id);
    }

    /**
     * 查询家族账号金豆列表
     *
     * @param moneyFamilyBean 家族账号金豆
     * @return 家族账号金豆
     */
    @Override
    public List<MoneyFamilyBean> selectMoneyFamilyBeanList(MoneyFamilyBean moneyFamilyBean) {
        return moneyFamilyBeanMapper.selectMoneyFamilyBeanList(moneyFamilyBean);
    }

    /**
     * 新增家族账号金豆
     *
     * @param moneyFamilyBean 家族账号金豆
     * @return 结果
     */
    @Override
    public int insertMoneyFamilyBean(MoneyFamilyBean moneyFamilyBean) {
            return moneyFamilyBeanMapper.insertMoneyFamilyBean(moneyFamilyBean);
    }

    /**
     * 修改家族账号金豆
     *
     * @param moneyFamilyBean 家族账号金豆
     * @return 结果
     */
    @Override
    public int updateMoneyFamilyBean(MoneyFamilyBean moneyFamilyBean) {
                moneyFamilyBean.setUpdateTime(DateUtils.getNowDate());
        return moneyFamilyBeanMapper.updateMoneyFamilyBean(moneyFamilyBean);
    }

    /**
     * 批量删除家族账号金豆
     *
     * @param ids 需要删除的家族账号金豆主键
     * @return 结果
     */
    @Override
    public int deleteMoneyFamilyBeanByIds(Long[] ids) {
        return moneyFamilyBeanMapper.deleteMoneyFamilyBeanByIds(ids);
    }

    /**
     * 删除家族账号金豆信息
     *
     * @param id 家族账号金豆主键
     * @return 结果
     */
    @Override
    public int deleteMoneyFamilyBeanById(Long id) {
        return moneyFamilyBeanMapper.deleteMoneyFamilyBeanById(id);
    }
}
