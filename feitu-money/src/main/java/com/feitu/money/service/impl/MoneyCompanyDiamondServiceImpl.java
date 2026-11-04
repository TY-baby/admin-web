package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyCompanyDiamondMapper;
import com.feitu.money.domain.MoneyCompanyDiamond;
import com.feitu.money.service.IMoneyCompanyDiamondService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 公司账户Service业务层处理
 *
 * @author feitu
 * @date 2023-11-03
 */
@Service
public class MoneyCompanyDiamondServiceImpl extends ServiceImpl<MoneyCompanyDiamondMapper, MoneyCompanyDiamond> implements IMoneyCompanyDiamondService {
    @Autowired
    private MoneyCompanyDiamondMapper moneyCompanyDiamondMapper;

    /**
     * 查询公司账户
     *
     * @param id 公司账户主键
     * @return 公司账户
     */
    @Override
    public MoneyCompanyDiamond selectMoneyCompanyDiamondById(Long id) {
        return moneyCompanyDiamondMapper.selectMoneyCompanyDiamondById(id);
    }

    /**
     * 查询公司账户列表
     *
     * @param moneyCompanyDiamond 公司账户
     * @return 公司账户
     */
    @Override
    public List<MoneyCompanyDiamond> selectMoneyCompanyDiamondList(MoneyCompanyDiamond moneyCompanyDiamond) {
        return moneyCompanyDiamondMapper.selectMoneyCompanyDiamondList(moneyCompanyDiamond);
    }

    /**
     * 新增公司账户
     *
     * @param moneyCompanyDiamond 公司账户
     * @return 结果
     */
    @Override
    public int insertMoneyCompanyDiamond(MoneyCompanyDiamond moneyCompanyDiamond) {
            return moneyCompanyDiamondMapper.insertMoneyCompanyDiamond(moneyCompanyDiamond);
    }

    /**
     * 修改公司账户
     *
     * @param moneyCompanyDiamond 公司账户
     * @return 结果
     */
    @Override
    public int updateMoneyCompanyDiamond(MoneyCompanyDiamond moneyCompanyDiamond) {
                moneyCompanyDiamond.setUpdateTime(DateUtils.getNowDate());
        return moneyCompanyDiamondMapper.updateMoneyCompanyDiamond(moneyCompanyDiamond);
    }

    /**
     * 批量删除公司账户
     *
     * @param ids 需要删除的公司账户主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyDiamondByIds(Long[] ids) {
        return moneyCompanyDiamondMapper.deleteMoneyCompanyDiamondByIds(ids);
    }

    /**
     * 删除公司账户信息
     *
     * @param id 公司账户主键
     * @return 结果
     */
    @Override
    public int deleteMoneyCompanyDiamondById(Long id) {
        return moneyCompanyDiamondMapper.deleteMoneyCompanyDiamondById(id);
    }
}
