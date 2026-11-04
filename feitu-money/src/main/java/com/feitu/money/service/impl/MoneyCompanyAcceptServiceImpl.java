package com.feitu.money.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyCompanyAcceptMapper;
import com.feitu.money.domain.MoneyCompanyAccept;
import com.feitu.money.service.IMoneyCompanyAcceptService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * acceptService业务层处理
 *
 * @author admin
 * @date 2023-12-17
 */
@Service
public class MoneyCompanyAcceptServiceImpl extends ServiceImpl<MoneyCompanyAcceptMapper, MoneyCompanyAccept> implements IMoneyCompanyAcceptService {
    @Autowired
    private MoneyCompanyAcceptMapper moneyCompanyAcceptMapper;

    /**
     * 查询accept
     *
     * @param id accept主键
     * @return accept
     */
    @Override
    public MoneyCompanyAccept selectMoneyCompanyAcceptById(Long id) {
        return moneyCompanyAcceptMapper.selectMoneyCompanyAcceptById(id);
    }

    /**
     * 查询accept列表
     *
     * @param moneyCompanyAccept accept
     * @return accept
     */
    @Override
    public List<MoneyCompanyAccept> selectMoneyCompanyAcceptList(MoneyCompanyAccept moneyCompanyAccept) {
        return moneyCompanyAcceptMapper.selectMoneyCompanyAcceptList(moneyCompanyAccept);
    }

    /**
     * 新增accept
     *
     * @param moneyCompanyAccept accept
     * @return 结果
     */
    @Override
    public int insertMoneyCompanyAccept(MoneyCompanyAccept moneyCompanyAccept) {
            return moneyCompanyAcceptMapper.insertMoneyCompanyAccept(moneyCompanyAccept);
    }

    /**
     * 修改accept
     *
     * @param moneyCompanyAccept accept
     * @return 结果
     */
    @Override
    public int updateMoneyCompanyAccept(MoneyCompanyAccept moneyCompanyAccept) {
        return moneyCompanyAcceptMapper.updateMoneyCompanyAccept(moneyCompanyAccept);
    }

    /**
     * 批量删除accept
     *
     * @param ids 需要删除的accept主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyAcceptByIds(Long[] ids) {
        return moneyCompanyAcceptMapper.deleteMoneyCompanyAcceptByIds(ids);
    }

    /**
     * 删除accept信息
     *
     * @param id accept主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyAcceptById(Long id) {
        return moneyCompanyAcceptMapper.deleteMoneyCompanyAcceptById(id);
    }
}
