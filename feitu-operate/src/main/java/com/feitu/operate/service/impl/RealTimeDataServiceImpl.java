package com.feitu.operate.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.operate.domain.RealTimeData;
import com.feitu.operate.mapper.RealTimeDataMapper;
import com.feitu.operate.service.IRealTimeDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 实时数据Service业务层处理
 *
 * @author feitu
 * @date 2023-12-05
 */
@Service
public class RealTimeDataServiceImpl extends ServiceImpl<RealTimeDataMapper, RealTimeData> implements IRealTimeDataService {
    @Autowired
    private RealTimeDataMapper realTimeDataMapper;

    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    @Override
    public RealTimeData selectRealTimeDataById(Long id) {
        return realTimeDataMapper.selectRealTimeDataById(id);
    }

    /**
     * 查询实时数据列表
     *
     * @param realTimeData 实时数据
     * @return 实时数据
     */
    @Override
    public List<RealTimeData> selectRealTimeDataList(RealTimeData realTimeData) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime midnight = LocalDateTime.of(now.toLocalDate(), LocalDateTime.MIN.toLocalTime());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        if(null!= SecurityUtils.getLoginUser().getUser().getGuildId()){
            realTimeData.setFamilyId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        realTimeData.setStartTime(midnight.format(formatter));
        realTimeData.setEndTime(now.format(formatter));
        List<RealTimeData> list=realTimeDataMapper.selectRealTimeDataList(realTimeData);
        for(RealTimeData realTimeData1:list){
            realTimeData1.setTotalfindRevenue(realTimeDataMapper.findRevenue(realTimeData1.getAnchorId(),midnight.format(formatter),now.format(formatter)));
            if(null==realTimeData1.getTotalfindRevenue()){
                realTimeData1.setTotalfindRevenue(new BigDecimal(0));
            }
        }
        return list;
    }

    /**
     * 新增实时数据
     *
     * @param realTimeData 实时数据
     * @return 结果
     */
    @Override
    public int insertRealTimeData(RealTimeData realTimeData) {
            return realTimeDataMapper.insertRealTimeData(realTimeData);
    }

    /**
     * 修改实时数据
     *
     * @param realTimeData 实时数据
     * @return 结果
     */
    @Override
    public int updateRealTimeData(RealTimeData realTimeData) {
        return realTimeDataMapper.updateRealTimeData(realTimeData);
    }

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键
     * @return 结果
     */
    @Override
    public int deleteRealTimeDataByIds(Long[] ids) {
        return realTimeDataMapper.deleteRealTimeDataByIds(ids);
    }

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    @Override
    public int deleteRealTimeDataById(Long id) {
        return realTimeDataMapper.deleteRealTimeDataById(id);
    }
}
