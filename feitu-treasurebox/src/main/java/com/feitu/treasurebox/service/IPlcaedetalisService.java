package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Plcaedetalis;

import java.util.List;

/**
 * 魔法学院地点Service接口
 *
 * @author feitu
 * @date 2023-11-08
 */
public interface IPlcaedetalisService extends IService<Plcaedetalis>
{
    /**
     * 查询魔法学院地点
     *
     * @param id 魔法学院地点主键
     * @return 魔法学院地点
     */
    public Plcaedetalis selectPlcaedetalisById(Long id);

    /**
     * 查询魔法学院地点列表
     *
     * @param plcaedetalis 魔法学院地点
     * @return 魔法学院地点集合
     */
    public List<Plcaedetalis> selectPlcaedetalisList(Plcaedetalis plcaedetalis);

    /**
     * 新增魔法学院地点
     *
     * @param plcaedetalis 魔法学院地点
     * @return 结果
     */
    public int insertPlcaedetalis(Plcaedetalis plcaedetalis);

    /**
     * 修改魔法学院地点
     *
     * @param plcaedetalis 魔法学院地点
     * @return 结果
     */
    public int updatePlcaedetalis(Plcaedetalis plcaedetalis);

    /**
     * 批量删除魔法学院地点
     *
     * @param ids 需要删除的魔法学院地点主键集合
     * @return 结果
     */
    public int deletePlcaedetalisByIds(Long[] ids);

    /**
     * 删除魔法学院地点信息
     *
     * @param id 魔法学院地点主键
     * @return 结果
     */
    public int deletePlcaedetalisById(Long id);
}
