package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.treasurebox.domain.Seapeople;

import java.util.List;

/**
 * 人鱼玩法Mapper接口
 *
 * @author feitu
 * @date 2023-11-15
 */
public interface SeapeopleMapper extends BaseMapper<Seapeople>
{
    /**
     * 查询人鱼玩法
     *
     * @param id 人鱼玩法主键
     * @return 人鱼玩法
     */
    public Seapeople selectSeapeopleById(Long id);

    /**
     * 查询人鱼玩法列表
     *
     * @param seapeople 人鱼玩法
     * @return 人鱼玩法集合
     */
    public List<Seapeople> selectSeapeopleList(Seapeople seapeople);

    /**
     * 新增人鱼玩法
     *
     * @param seapeople 人鱼玩法
     * @return 结果
     */
    public int insertSeapeople(Seapeople seapeople);

    /**
     * 修改人鱼玩法
     *
     * @param seapeople 人鱼玩法
     * @return 结果
     */
    public int updateSeapeople(Seapeople seapeople);

    /**
     * 删除人鱼玩法
     *
     * @param id 人鱼玩法主键
     * @return 结果
     */
    public int deleteSeapeopleById(Long id);

    /**
     * 批量删除人鱼玩法
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSeapeopleByIds(Long[] ids);

    List<Seapeople> selectAll();

}
