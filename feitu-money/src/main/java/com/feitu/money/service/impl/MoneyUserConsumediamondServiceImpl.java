package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyUserConsumediamondMapper;
import com.feitu.money.domain.MoneyUserConsumediamond;
import com.feitu.money.service.IMoneyUserConsumediamondService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 用户在不同主播那里消费的钻石数，用于计算等级Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyUserConsumediamondServiceImpl extends ServiceImpl<MoneyUserConsumediamondMapper, MoneyUserConsumediamond> implements IMoneyUserConsumediamondService {
    @Autowired
    private MoneyUserConsumediamondMapper moneyUserConsumediamondMapper;

    /**
     * 查询用户在不同主播那里消费的钻石数，用于计算等级
     *
     * @param id 用户在不同主播那里消费的钻石数，用于计算等级主键
     * @return 用户在不同主播那里消费的钻石数，用于计算等级
     */
    @Override
    public MoneyUserConsumediamond selectMoneyUserConsumediamondById(Long id) {
        return moneyUserConsumediamondMapper.selectMoneyUserConsumediamondById(id);
    }

    /**
     * 查询用户在不同主播那里消费的钻石数，用于计算等级列表
     *
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 用户在不同主播那里消费的钻石数，用于计算等级
     */
    @Override
    public List<MoneyUserConsumediamond> selectMoneyUserConsumediamondList(MoneyUserConsumediamond moneyUserConsumediamond) {
        return moneyUserConsumediamondMapper.selectMoneyUserConsumediamondList(moneyUserConsumediamond);
    }

    /**
     * 新增用户在不同主播那里消费的钻石数，用于计算等级
     *
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 结果
     */
    @Override
    public int insertMoneyUserConsumediamond(MoneyUserConsumediamond moneyUserConsumediamond) {
            return moneyUserConsumediamondMapper.insertMoneyUserConsumediamond(moneyUserConsumediamond);
    }

    /**
     * 修改用户在不同主播那里消费的钻石数，用于计算等级
     *
     * @param moneyUserConsumediamond 用户在不同主播那里消费的钻石数，用于计算等级
     * @return 结果
     */
    @Override
    public int updateMoneyUserConsumediamond(MoneyUserConsumediamond moneyUserConsumediamond) {
                moneyUserConsumediamond.setUpdateTime(DateUtils.getNowDate());
        return moneyUserConsumediamondMapper.updateMoneyUserConsumediamond(moneyUserConsumediamond);
    }

    /**
     * 批量删除用户在不同主播那里消费的钻石数，用于计算等级
     *
     * @param ids 需要删除的用户在不同主播那里消费的钻石数，用于计算等级主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserConsumediamondByIds(Long[] ids) {
        return moneyUserConsumediamondMapper.deleteMoneyUserConsumediamondByIds(ids);
    }

    /**
     * 删除用户在不同主播那里消费的钻石数，用于计算等级信息
     *
     * @param id 用户在不同主播那里消费的钻石数，用于计算等级主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserConsumediamondById(Long id) {
        return moneyUserConsumediamondMapper.deleteMoneyUserConsumediamondById(id);
    }
}
