package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Seapeoplerecord;
import com.feitu.treasurebox.mapper.SeapeoplerecordMapper;
import com.feitu.treasurebox.service.ISeapeoplerecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 人鱼游戏抽奖记录Service业务层处理
 *
 * @author feitu
 * @date 2023-11-15
 */
@Service
public class SeapeoplerecordServiceImpl extends ServiceImpl<SeapeoplerecordMapper, Seapeoplerecord> implements ISeapeoplerecordService {
    @Autowired
    private SeapeoplerecordMapper seapeoplerecordMapper;

    /**
     * 查询人鱼游戏抽奖记录
     *
     * @param id 人鱼游戏抽奖记录主键
     * @return 人鱼游戏抽奖记录
     */
    @Override
    public Seapeoplerecord selectSeapeoplerecordById(Long id) {
        return seapeoplerecordMapper.selectSeapeoplerecordById(id);
    }

    /**
     * 查询人鱼游戏抽奖记录列表
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 人鱼游戏抽奖记录
     */
    @Override
    public List<Seapeoplerecord> selectSeapeoplerecordList(Seapeoplerecord seapeoplerecord) {
        return seapeoplerecordMapper.selectSeapeoplerecordList(seapeoplerecord);
    }

    /**
     * 新增人鱼游戏抽奖记录
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 结果
     */
    @Override
    public int insertSeapeoplerecord(Seapeoplerecord seapeoplerecord) {
            return seapeoplerecordMapper.insertSeapeoplerecord(seapeoplerecord);
    }

    /**
     * 修改人鱼游戏抽奖记录
     *
     * @param seapeoplerecord 人鱼游戏抽奖记录
     * @return 结果
     */
    @Override
    public int updateSeapeoplerecord(Seapeoplerecord seapeoplerecord) {
        return seapeoplerecordMapper.updateSeapeoplerecord(seapeoplerecord);
    }

    /**
     * 批量删除人鱼游戏抽奖记录
     *
     * @param ids 需要删除的人鱼游戏抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteSeapeoplerecordByIds(Long[] ids) {
        return seapeoplerecordMapper.deleteSeapeoplerecordByIds(ids);
    }

    /**
     * 删除人鱼游戏抽奖记录信息
     *
     * @param id 人鱼游戏抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteSeapeoplerecordById(Long id) {
        return seapeoplerecordMapper.deleteSeapeoplerecordById(id);
    }

    @Override
    public List<Seapeoplerecord> getSeapeoplerecord(Long userId) {
        return seapeoplerecordMapper.getSeapeoplerecord(userId);
    }
}
