package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyRechargeRecordMapper;
import com.feitu.money.domain.MoneyRechargeRecord;
import com.feitu.money.service.IMoneyRechargeRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 用户充值记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyRechargeRecordServiceImpl extends ServiceImpl<MoneyRechargeRecordMapper, MoneyRechargeRecord> implements IMoneyRechargeRecordService {
    @Autowired
    private MoneyRechargeRecordMapper moneyRechargeRecordMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    /**
     * 查询用户充值记录
     *
     * @param id 用户充值记录主键
     * @return 用户充值记录
     */
    @Override
    public MoneyRechargeRecord selectMoneyRechargeRecordById(Long id) {
        return moneyRechargeRecordMapper.selectMoneyRechargeRecordById(id);
    }

    /**
     * 查询用户充值记录列表
     *
     * @param moneyRechargeRecord 用户充值记录
     * @return 用户充值记录
     */
    @Override
    public List<MoneyRechargeRecord> selectMoneyRechargeRecordList(MoneyRechargeRecord moneyRechargeRecord) {
        List<MoneyRechargeRecord> moneyRechargeRecords= moneyRechargeRecordMapper.selectMoneyRechargeRecordList(moneyRechargeRecord);
        for (MoneyRechargeRecord moneyRechargeRecord1:moneyRechargeRecords){
            moneyRechargeRecord1.setNickName(sysUserInformationMapper.findNickName(moneyRechargeRecord1.getUserId()));
        }
        return moneyRechargeRecords;
    }

    /**
     * 新增用户充值记录
     *
     * @param moneyRechargeRecord 用户充值记录
     * @return 结果
     */
    @Override
    public int insertMoneyRechargeRecord(MoneyRechargeRecord moneyRechargeRecord) {
        return moneyRechargeRecordMapper.insertMoneyRechargeRecord(moneyRechargeRecord);
    }

    /**
     * 修改用户充值记录
     *
     * @param moneyRechargeRecord 用户充值记录
     * @return 结果
     */
    @Override
    public int updateMoneyRechargeRecord(MoneyRechargeRecord moneyRechargeRecord) {
                moneyRechargeRecord.setUpdateTime(DateUtils.getNowDate());
        return moneyRechargeRecordMapper.updateMoneyRechargeRecord(moneyRechargeRecord);
    }

    /**
     * 批量删除用户充值记录
     *
     * @param ids 需要删除的用户充值记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyRechargeRecordByIds(Long[] ids) {
        return moneyRechargeRecordMapper.deleteMoneyRechargeRecordByIds(ids);
    }

    /**
     * 删除用户充值记录信息
     *
     * @param id 用户充值记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyRechargeRecordById(Long id) {
        return moneyRechargeRecordMapper.deleteMoneyRechargeRecordById(id);
    }
}
