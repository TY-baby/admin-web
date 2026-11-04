package com.feitu.operate.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.operate.domain.DatingHallData;
import com.feitu.operate.mapper.DatingHallDataMapper;
import com.feitu.operate.service.IDatingHallDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatingHallDataServiceImpl extends ServiceImpl<DatingHallDataMapper, DatingHallData> implements IDatingHallDataService {

    @Autowired
    private DatingHallDataMapper datingHallDataMapper;

    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    @Override
    public DatingHallData selectDatingHallDataById(Long id) {
        return datingHallDataMapper.selectDatingHallDataById(id);
    }

    /**
     * 查询实时数据列表
     *
     * @param datingHallData 实时数据
     * @return 实时数据
     */
    @Override
    public List<DatingHallData> selectDatingHallDataList(DatingHallData datingHallData) {
        if(null!= SecurityUtils.getLoginUser().getUser().getGuildId()){
            datingHallData.setGuildId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        return datingHallDataMapper.selectDatingHallDataList(datingHallData);
    }

    /**
     * 新增实时数据
     *
     * @param datingHallData 实时数据
     * @return 结果
     */
    @Override
    public int insertDatingHallData(DatingHallData datingHallData) {
        return datingHallDataMapper.insertDatingHallData(datingHallData);
    }

    /**
     * 修改实时数据
     *
     * @param datingHallData 实时数据
     * @return 结果
     */
    @Override
    public int updateDatingHallData(DatingHallData datingHallData) {
        return datingHallDataMapper.updateDatingHallData(datingHallData);
    }

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键
     * @return 结果
     */
    @Override
    public int deleteDatingHallDataByIds(Long[] ids) {
        return datingHallDataMapper.deleteDatingHallDataByIds(ids);
    }

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    @Override
    public int deleteDatingHallDataById(Long id) {
        return datingHallDataMapper.deleteDatingHallDataById(id);
    }
}
