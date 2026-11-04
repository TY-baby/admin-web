package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Plcaedetalis;
import com.feitu.treasurebox.mapper.PlcaedetalisMapper;
import com.feitu.treasurebox.service.IPlcaedetalisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 魔法学院地点Service业务层处理
 *
 * @author feitu
 * @date 2023-11-08
 */
@Service
public class PlcaedetalisServiceImpl extends ServiceImpl<PlcaedetalisMapper, Plcaedetalis> implements IPlcaedetalisService {
    @Autowired
    private PlcaedetalisMapper plcaedetalisMapper;

    /**
     * 查询魔法学院地点
     *
     * @param id 魔法学院地点主键
     * @return 魔法学院地点
     */
    @Override
    public Plcaedetalis selectPlcaedetalisById(Long id) {
        return plcaedetalisMapper.selectPlcaedetalisById(id);
    }

    /**
     * 查询魔法学院地点列表
     *
     * @param plcaedetalis 魔法学院地点
     * @return 魔法学院地点
     */
    @Override
    public List<Plcaedetalis> selectPlcaedetalisList(Plcaedetalis plcaedetalis) {
        return plcaedetalisMapper.selectPlcaedetalisList(plcaedetalis);
    }

    /**
     * 新增魔法学院地点
     *
     * @param plcaedetalis 魔法学院地点
     * @return 结果
     */
    @Override
    public int insertPlcaedetalis(Plcaedetalis plcaedetalis) {
            return plcaedetalisMapper.insertPlcaedetalis(plcaedetalis);
    }

    /**
     * 修改魔法学院地点
     *
     * @param plcaedetalis 魔法学院地点
     * @return 结果
     */
    @Override
    public int updatePlcaedetalis(Plcaedetalis plcaedetalis) {
        return plcaedetalisMapper.updatePlcaedetalis(plcaedetalis);
    }

    /**
     * 批量删除魔法学院地点
     *
     * @param ids 需要删除的魔法学院地点主键
     * @return 结果
     */
    @Override
    public int deletePlcaedetalisByIds(Long[] ids) {
        return plcaedetalisMapper.deletePlcaedetalisByIds(ids);
    }

    /**
     * 删除魔法学院地点信息
     *
     * @param id 魔法学院地点主键
     * @return 结果
     */
    @Override
    public int deletePlcaedetalisById(Long id) {
        return plcaedetalisMapper.deletePlcaedetalisById(id);
    }
}
