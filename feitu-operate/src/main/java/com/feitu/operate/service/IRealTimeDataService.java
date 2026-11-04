package com.feitu.operate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.operate.domain.RealTimeData;

import java.util.List;

/**
 * 实时数据Service接口
 *
 * @author feitu
 * @date 2023-12-05
 */
public interface IRealTimeDataService extends IService<RealTimeData>
{
    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    public RealTimeData selectRealTimeDataById(Long id);

    /**
     * 查询实时数据列表
     *
     * @param realTimeData 实时数据
     * @return 实时数据集合
     */
    public List<RealTimeData> selectRealTimeDataList(RealTimeData realTimeData);

    /**
     * 新增实时数据
     *
     * @param realTimeData 实时数据
     * @return 结果
     */
    public int insertRealTimeData(RealTimeData realTimeData);

    /**
     * 修改实时数据
     *
     * @param realTimeData 实时数据
     * @return 结果
     */
    public int updateRealTimeData(RealTimeData realTimeData);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键集合
     * @return 结果
     */
    public int deleteRealTimeDataByIds(Long[] ids);

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteRealTimeDataById(Long id);
}
