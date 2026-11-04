package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Seapeoplerecord;

import java.util.List;

/**
 * 人鱼游戏抽奖记录Service接口
 *
 * @author feitu
 * @date 2023-11-15
 */
public interface ISeapeoplerecordService extends IService<Seapeoplerecord>
{
    /**
     * 查询人鱼游戏抽奖记录
     *
     * @param id 人鱼游戏抽奖记录主键
     * @return 人鱼游戏抽奖记录
     */
    public Seapeoplerecord selectSeapeoplerecordById(Long id);

    /**
     * 查询人鱼游戏抽奖记录列表
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 人鱼游戏抽奖记录集合
     */
    public List<Seapeoplerecord> selectSeapeoplerecordList(Seapeoplerecord seapeoplerecord);

    /**
     * 新增人鱼游戏抽奖记录
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 结果
     */
    public int insertSeapeoplerecord(Seapeoplerecord seapeoplerecord);

    /**
     * 修改人鱼游戏抽奖记录
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 结果
     */
    public int updateSeapeoplerecord(Seapeoplerecord seapeoplerecord);

    /**
     * 批量删除人鱼游戏抽奖记录
     *
     * @param ids 需要删除的人鱼游戏抽奖记录主键集合
     * @return 结果
     */
    public int deleteSeapeoplerecordByIds(Long[] ids);

    /**
     * 删除人鱼游戏抽奖记录信息
     *
     * @param id 人鱼游戏抽奖记录主键
     * @return 结果
     */
    public int deleteSeapeoplerecordById(Long id);

    List<Seapeoplerecord> getSeapeoplerecord(Long userId);
}
