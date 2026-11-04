package com.feitu.money.service.impl;

import java.util.List;

import com.feitu.common.utils.DateUtils;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyUserConsumeRecordMapper;
import com.feitu.money.domain.MoneyUserConsumeRecord;
import com.feitu.money.service.IMoneyUserConsumeRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 用户消费记录Service业务层处理
 *
 * @author feitu
 * @date 2023-10-24
 */
@Service
public class MoneyUserConsumeRecordServiceImpl extends ServiceImpl<MoneyUserConsumeRecordMapper, MoneyUserConsumeRecord> implements IMoneyUserConsumeRecordService {
    @Autowired
    private MoneyUserConsumeRecordMapper moneyUserConsumeRecordMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;

    /**
     * 查询用户消费记录
     *
     * @param id 用户消费记录主键
     * @return 用户消费记录
     */
    @Override
    public MoneyUserConsumeRecord selectMoneyUserConsumeRecordById(Long id) {
        return moneyUserConsumeRecordMapper.selectMoneyUserConsumeRecordById(id);
    }

    /**
     * 查询用户消费记录列表
     *
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 用户消费记录
     */
    @Override
    public List<MoneyUserConsumeRecord> selectMoneyUserConsumeRecordList(MoneyUserConsumeRecord moneyUserConsumeRecord) {
        List<MoneyUserConsumeRecord> moneyUserConsumeRecords = moneyUserConsumeRecordMapper.selectMoneyUserConsumeRecordList(moneyUserConsumeRecord);
        for (MoneyUserConsumeRecord moneyUserConsumeRecord1:moneyUserConsumeRecords){
            moneyUserConsumeRecord1.setNickName(sysUserInformationMapper.findNickName(moneyUserConsumeRecord1.getUserId()));
        }
        return moneyUserConsumeRecords;
    }

    /**
     * 新增用户消费记录
     *
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 结果
     */
    @Override
    public int insertMoneyUserConsumeRecord(MoneyUserConsumeRecord moneyUserConsumeRecord) {
        return moneyUserConsumeRecordMapper.insertMoneyUserConsumeRecord(moneyUserConsumeRecord);
    }

    /**
     * 修改用户消费记录
     *
     * @param moneyUserConsumeRecord 用户消费记录
     * @return 结果
     */
    @Override
    public int updateMoneyUserConsumeRecord(MoneyUserConsumeRecord moneyUserConsumeRecord) {
        moneyUserConsumeRecord.setUpdateTime(DateUtils.getNowDate());
        return moneyUserConsumeRecordMapper.updateMoneyUserConsumeRecord(moneyUserConsumeRecord);
    }

    /**
     * 批量删除用户消费记录
     *
     * @param ids 需要删除的用户消费记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserConsumeRecordByIds(Long[] ids) {
        return moneyUserConsumeRecordMapper.deleteMoneyUserConsumeRecordByIds(ids);
    }

    /**
     * 删除用户消费记录信息
     *
     * @param id 用户消费记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserConsumeRecordById(Long id) {
        return moneyUserConsumeRecordMapper.deleteMoneyUserConsumeRecordById(id);
    }
}
