package com.feitu.operate.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.operate.domain.BroadcastRecord;
import com.feitu.operate.mapper.BroadcastRecordMapper;
import com.feitu.operate.service.IBroadcastRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 实时数据Service业务层处理
 *
 * @author feitu
 * @date 2023-12-05
 */
@Service
public class BroadcastRecordServiceImpl extends ServiceImpl<BroadcastRecordMapper, BroadcastRecord> implements IBroadcastRecordService {
    @Autowired
    private BroadcastRecordMapper broadcastRecordMapper;

    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    @Override
    public BroadcastRecord selectBroadcastRecordById(Long id) {
        return broadcastRecordMapper.selectBroadcastRecordById(id);
    }

    /**
     * 查询实时数据列表
     *
     * @param broadcastRecord 实时数据
     * @return 实时数据
     */
    @Override
    public List<BroadcastRecord> selectBroadcastRecordList(BroadcastRecord broadcastRecord) {
        if(null!=SecurityUtils.getLoginUser().getUser().getGuildId()){
            broadcastRecord.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        return broadcastRecordMapper.selectBroadcastRecordList(broadcastRecord);
    }

    /**
     * 新增实时数据
     *
     * @param broadcastRecord 实时数据
     * @return 结果
     */
    @Override
    public int insertBroadcastRecord(BroadcastRecord broadcastRecord) {
        return broadcastRecordMapper.insertBroadcastRecord(broadcastRecord);
    }

    /**
     * 修改实时数据
     *
     * @param broadcastRecord 实时数据
     * @return 结果
     */
    @Override
    public int updateBroadcastRecord(BroadcastRecord broadcastRecord) {
        return broadcastRecordMapper.updateBroadcastRecord(broadcastRecord);
    }

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRecordByIds(Long[] ids) {
        return broadcastRecordMapper.deleteBroadcastRecordByIds(ids);
    }

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastRecordById(Long id) {
        return broadcastRecordMapper.deleteBroadcastRecordById(id);
    }
}
