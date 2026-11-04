package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.TreasureboxResultVO;
import com.feitu.treasurebox.mapper.BoxrecordMapper;
import com.feitu.treasurebox.service.IBoxrecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 抽奖记录Service业务层处理
 *
 * @author feitu
 * @date 2023-11-03
 */
@Service
public class BoxrecordServiceImpl extends ServiceImpl<BoxrecordMapper, Boxrecord> implements IBoxrecordService {

    @Autowired
    private BoxrecordMapper boxrecordMapper;

    /**
     * 查询抽奖记录
     *
     * @param id 抽奖记录主键
     * @return 抽奖记录
     */
    @Override
    public Boxrecord selectBoxrecordById(Long id) {
        return boxrecordMapper.selectBoxrecordById(id);
    }

    /**
     * 查询抽奖记录列表
     *
     * @param boxrecord 抽奖记录
     * @return 抽奖记录
     */
    @Override
    public List<Boxrecord> selectBoxrecordList(Boxrecord boxrecord) {
        return boxrecordMapper.selectBoxrecordList(boxrecord);
    }

    /**
     * 新增抽奖记录
     *
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    @Override
    public int insertBoxrecord(Boxrecord boxrecord) {
        return boxrecordMapper.insertBoxrecord(boxrecord);
    }

    /**
     * 修改抽奖记录
     *
     * @param boxrecord 抽奖记录
     * @return 结果
     */
    @Override
    public int updateBoxrecord(Boxrecord boxrecord) {
        return boxrecordMapper.updateBoxrecord(boxrecord);
    }

    /**
     * 批量删除抽奖记录
     *
     * @param ids 需要删除的抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteBoxrecordByIds(Long[] ids) {
        return boxrecordMapper.deleteBoxrecordByIds(ids);
    }

    /**
     * 删除抽奖记录信息
     *
     * @param id 抽奖记录主键
     * @return 结果
     */
    @Override
    public int deleteBoxrecordById(Long id) {
        return boxrecordMapper.deleteBoxrecordById(id);
    }

    /**
     * 用户宝箱抽奖记录查询
     * @return
     */
    @Override
    public List<Boxrecord> getBoxrecord(Long userId) {
        return boxrecordMapper.getBoxrecord(userId);
    }

    /**
     * 宝箱抽奖历史记录营收比
     * @return
     */
    @Override
    public TreasureboxResultVO treasureboxRevenueRatioHistory() {
        return boxrecordMapper.treasureboxRevenueRatioHistory();
    }

    /**
     * 宝箱抽奖今日记录营收比
     * @return
     */
    @Override
    public TreasureboxResultVO treasureboxRevenueRatioNow() {
        return boxrecordMapper.treasureboxRevenueRatioNow();
    }

}
