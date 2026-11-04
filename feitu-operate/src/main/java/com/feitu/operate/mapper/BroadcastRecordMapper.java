package com.feitu.operate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.operate.domain.BroadcastRecord;

import java.util.List;

/**
 * 实时数据Mapper接口
 *
 * @author feitu
 * @date 2023-12-05
 */
public interface BroadcastRecordMapper extends BaseMapper<BroadcastRecord>
{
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
     * 删除实时数据
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteBroadcastRecordById(Long id);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastRecordByIds(Long[] ids);
}
