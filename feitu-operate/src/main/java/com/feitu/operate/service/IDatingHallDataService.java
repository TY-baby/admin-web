package com.feitu.operate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.operate.domain.DatingHallData;

import java.util.List;

public interface IDatingHallDataService extends IService<DatingHallData> {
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
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键集合
     * @return 结果
     */
    public int deleteDatingHallDataByIds(Long[] ids);

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteDatingHallDataById(Long id);
}
