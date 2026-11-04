package com.feitu.operate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.operate.domain.BroadcastRecord;

import java.util.List;

public interface IBroadcastRecordService extends IService<BroadcastRecord> {
    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    public BroadcastRecord selectBroadcastRecordById(Long id);

    /**
     * 查询实时数据列表
     *
     * @param broadcastRecord 实时数据
     * @return 实时数据集合
     */
    public List<BroadcastRecord> selectBroadcastRecordList(BroadcastRecord broadcastRecord);

    /**
     * 新增实时数据
     *
     * @param broadcastRecord 实时数据
     * @return 结果
     */
    public int insertBroadcastRecord(BroadcastRecord broadcastRecord);

    /**
     * 修改实时数据
     *
     * @param broadcastRecord 实时数据
     * @return 结果
     */
    public int updateBroadcastRecord(BroadcastRecord broadcastRecord);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRecordByIds(Long[] ids);

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteBroadcastRecordById(Long id);
}
