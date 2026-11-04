package com.feitu.money.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import com.feitu.money.domain.MoneyUserCoin;
import com.feitu.system.mapper.SysUserInformationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.money.mapper.MoneyUserCoinRecordMapper;
import com.feitu.money.domain.MoneyUserCoinRecord;
import com.feitu.money.service.IMoneyUserCoinRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 酷币记录Service业务层处理
 *
 * @author admin
 * @date 2023-12-17
 */
@Service
public class MoneyUserCoinRecordServiceImpl extends ServiceImpl<MoneyUserCoinRecordMapper, MoneyUserCoinRecord> implements IMoneyUserCoinRecordService {
    @Autowired
    private MoneyUserCoinRecordMapper moneyUserCoinRecordMapper;
    @Autowired
    private SysUserInformationMapper sysUserInformationMapper;
    /**
     * 查询酷币记录
     *
     * @param id 酷币记录主键
     * @return 酷币记录
     */
    @Override
    public MoneyUserCoinRecord selectMoneyUserCoinRecordById(Long id) {
        return moneyUserCoinRecordMapper.selectMoneyUserCoinRecordById(id);
    }

    /**
     * 查询酷币记录列表
     *
     * @param moneyUserCoinRecord 酷币记录
     * @return 酷币记录
     */
    @Override
    public List<MoneyUserCoinRecord> selectMoneyUserCoinRecordList(MoneyUserCoinRecord moneyUserCoinRecord) {
        List<MoneyUserCoinRecord> moneyUserCoinRecords=moneyUserCoinRecordMapper.selectMoneyUserCoinRecordList(moneyUserCoinRecord);
        moneyUserCoinRecords.stream().forEach(userDiamond->userDiamond.setNickName(sysUserInformationMapper.findNickName(userDiamond.getUserId())));
        return moneyUserCoinRecords;
    }

    /**
     * 新增酷币记录
     *
     * @param moneyUserCoinRecord 酷币记录
     * @return 结果
     */
    @Override
    public int insertMoneyUserCoinRecord(MoneyUserCoinRecord moneyUserCoinRecord) {
                moneyUserCoinRecord.setCreateTime(DateUtils.getNowDate());
            return moneyUserCoinRecordMapper.insertMoneyUserCoinRecord(moneyUserCoinRecord);
    }

    /**
     * 修改酷币记录
     *
     * @param moneyUserCoinRecord 酷币记录
     * @return 结果
     */
    @Override
    public int updateMoneyUserCoinRecord(MoneyUserCoinRecord moneyUserCoinRecord) {
        return moneyUserCoinRecordMapper.updateMoneyUserCoinRecord(moneyUserCoinRecord);
    }

    /**
     * 批量删除酷币记录
     *
     * @param ids 需要删除的酷币记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserCoinRecordByIds(Long[] ids) {
        return moneyUserCoinRecordMapper.deleteMoneyUserCoinRecordByIds(ids);
    }

    /**
     * 删除酷币记录信息
     *
     * @param id 酷币记录主键
     * @return 结果
     */
    @Override
    public int deleteMoneyUserCoinRecordById(Long id) {
        return moneyUserCoinRecordMapper.deleteMoneyUserCoinRecordById(id);
    }
}
