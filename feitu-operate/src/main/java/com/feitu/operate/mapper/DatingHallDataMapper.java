package com.feitu.operate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.operate.domain.DatingHallData;

import java.util.List;

public interface DatingHallDataMapper extends BaseMapper<DatingHallData> {
    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    public DatingHallData selectDatingHallDataById(Long id);

    /**
     * 查询实时数据列表
     *
     * @param datingHallData 实时数据
     * @return 实时数据集合
     */
    public List<DatingHallData> selectDatingHallDataList(DatingHallData datingHallData);

    /**
     * 新增实时数据
     *
     * @param datingHallData 实时数据
     * @return 结果
     */
    public int insertDatingHallData(DatingHallData datingHallData);

    /**
     * 修改实时数据
     *
     * @param datingHallData 实时数据
     * @return 结果
     */
    public int updateDatingHallData(DatingHallData datingHallData);

    /**
     * 删除实时数据
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteDatingHallDataById(Long id);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDatingHallDataByIds(Long[] ids);
}
