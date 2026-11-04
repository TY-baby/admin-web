package com.feitu.operate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.operate.domain.RealTimeData;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 实时数据Mapper接口
 *
 * @author feitu
 * @date 2023-12-05
 */
public interface RealTimeDataMapper extends BaseMapper<RealTimeData>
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
     * 删除实时数据
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteRealTimeDataById(Long id);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRealTimeDataByIds(Long[] ids);

    BigDecimal findRevenue(@Param("anchorId") Long anchorId,@Param("startTime") String startTime,@Param("endTime") String endTime);
}
