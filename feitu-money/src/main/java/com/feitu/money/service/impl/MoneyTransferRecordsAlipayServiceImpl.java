package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyTransferRecordsAlipayMapper;
import com.feitu.money.domain.MoneyTransferRecordsAlipay;
import com.feitu.money.service.IMoneyTransferRecordsAlipayService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 转账记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyTransferRecordsAlipayServiceImpl extends ServiceImpl<MoneyTransferRecordsAlipayMapper, MoneyTransferRecordsAlipay> implements IMoneyTransferRecordsAlipayService {
    @Autowired
    private MoneyTransferRecordsAlipayMapper moneyTransferRecordsAlipayMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    /**
     * 查询转账记录
     *
     * @param id 转账记录主键
     * @return 转账记录
     */
    @Override
    public MoneyTransferRecordsAlipay selectMoneyTransferRecordsAlipayById(Long id) {
        return moneyTransferRecordsAlipayMapper.selectMoneyTransferRecordsAlipayById(id);
    }

    /**
     * 查询转账记录列表
     *
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 转账记录
     */
    @Override
    public List<MoneyTransferRecordsAlipay> selectMoneyTransferRecordsAlipayList(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
        List<MoneyTransferRecordsAlipay> moneyTransferRecordsAlipays=moneyTransferRecordsAlipayMapper.selectMoneyTransferRecordsAlipayList(moneyTransferRecordsAlipay);
        for (MoneyTransferRecordsAlipay moneyTransferRecordsAlipay1 : moneyTransferRecordsAlipays){
            moneyTransferRecordsAlipay1.setNickName(sysUserInformationMapper.findNickName(moneyTransferRecordsAlipay1.getUserId()));
        }
        return moneyTransferRecordsAlipays;
    }

    /**
     * 新增转账记录
     *
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 结果
     */
    @Override
    public int insertMoneyTransferRecordsAlipay(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {


            return moneyTransferRecordsAlipayMapper.insertMoneyTransferRecordsAlipay(moneyTransferRecordsAlipay);
    }

    /**
     * 修改转账记录
     *
     * @param moneyTransferRecordsAlipay 转账记录
     * @return 结果
     */
    @Override
    public int updateMoneyTransferRecordsAlipay(MoneyTransferRecordsAlipay moneyTransferRecordsAlipay) {
                moneyTransferRecordsAlipay.setUpdateTime(DateUtils.getNowDate());
        return moneyTransferRecordsAlipayMapper.updateMoneyTransferRecordsAlipay(moneyTransferRecordsAlipay);
    }

    /**
     * 批量删除转账记录
     *
     *
     *
     *
     *
     *
     *
     *
     *
     *
     * @param ids 需要删除的转账记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyTransferRecordsAlipayByIds(Long[] ids) {
        return moneyTransferRecordsAlipayMapper.deleteMoneyTransferRecordsAlipayByIds(ids);
    }

    /**
     * 删除转账记录信息
     *
     * @param id 转账记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyTransferRecordsAlipayById(Long id) {
        return moneyTransferRecordsAlipayMapper.deleteMoneyTransferRecordsAlipayById(id);
    }
}
