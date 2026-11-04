package com.feitu.money.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.money.domain.MoneyUserCoin;
import com.feitu.money.mapper.MoneyUserCoinMapper;
import com.feitu.money.service.IMoneyUserCoinService;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 酷币Service业务层处理
 *
 * @author admin
 * @date 2023-12-17
 */
@Service
public class MoneyUserCoinServiceImpl extends ServiceImpl<MoneyUserCoinMapper, MoneyUserCoin> implements IMoneyUserCoinService {
    @Autowired
    private MoneyUserCoinMapper moneyUserCoinMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;

    /**
     * 查询酷币
     *
     * @param id 酷币主键
     * @return 酷币
     */
    @Override
    public MoneyUserCoin selectMoneyUserCoinById(Long id) {
        return moneyUserCoinMapper.selectMoneyUserCoinById(id);
    }

    /**
     * 查询酷币列表
     *
     * @param moneyUserCoin 酷币
     * @return 酷币
     */
    @Override
    public List<MoneyUserCoin> selectMoneyUserCoinList(MoneyUserCoin moneyUserCoin) {
        List<MoneyUserCoin> moneyUserCoins = moneyUserCoinMapper.selectMoneyUserCoinList(moneyUserCoin);
        moneyUserCoins.stream().forEach(userDiamond -> userDiamond.setNickName(sysUserInformationMapper.findNickName(userDiamond.getUserId())));
        return moneyUserCoins;
    }

    /**
     * 新增酷币
     *
     * @param moneyUserCoin 酷币
     * @return 结果
     */
    @Override
    public int insertMoneyUserCoin(MoneyUserCoin moneyUserCoin) {
        return moneyUserCoinMapper.insertMoneyUserCoin(moneyUserCoin);
    }

    /**
     * 修改酷币
     *
     * @param moneyUserCoin 酷币
     * @return 结果
     */
    @Override
    public int updateMoneyUserCoin(MoneyUserCoin moneyUserCoin) {
        return moneyUserCoinMapper.updateMoneyUserCoin(moneyUserCoin);
    }

    /**
     * 批量删除酷币
     *
     * @param ids 需要删除的酷币主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserCoinByIds(Long[] ids) {
        return moneyUserCoinMapper.deleteMoneyUserCoinByIds(ids);
    }

    /**
     * 删除酷币信息
     *
     * @param id 酷币主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserCoinById(Long id) {
        return moneyUserCoinMapper.deleteMoneyUserCoinById(id);
    }

    @Override
    public MoneyUserCoin getByUserId(Long userId) {
        if (null == userId) {
            return new MoneyUserCoin();
        }
        return super.getOne(Wrappers.<MoneyUserCoin>lambdaQuery().eq(MoneyUserCoin::getUserId, userId));
    }
}
