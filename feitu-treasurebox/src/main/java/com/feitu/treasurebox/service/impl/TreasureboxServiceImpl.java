package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.lottery.domain.BoxPercentageVO;
import com.feitu.lottery.domain.PercentageVO;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.mapper.TreasureboxMapper;
import com.feitu.treasurebox.service.ITreasureboxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * 宝箱Service业务层处理
 *
 * @author feitu
 * @date 2023-10-31
 */
@Service
public class TreasureboxServiceImpl extends ServiceImpl<TreasureboxMapper, Treasurebox> implements ITreasureboxService {
    @Autowired
    private TreasureboxMapper treasureboxMapper;

    /**
     * 查询宝箱
     *
     * @param id 宝箱主键
     * @return 宝箱
     */
    @Override
    public Treasurebox selectTreasureboxById(Long id) {
        return treasureboxMapper.selectTreasureboxById(id);
    }

    /**
     * 查询宝箱列表
     *
     * @param treasurebox 宝箱
     * @return 宝箱
     */
    @Override
    public List<Treasurebox> selectTreasureboxList(Treasurebox treasurebox) {
        return treasureboxMapper.selectTreasureboxList(treasurebox);
    }

    /**
     * 新增宝箱
     *
     * @param treasurebox 宝箱
     * @return 结果
     */
    @Override
    public int insertTreasurebox(Treasurebox treasurebox) {
            return treasureboxMapper.insertTreasurebox(treasurebox);
    }

    /**
     * 修改宝箱
     *
     * @param treasurebox 宝箱
     * @return 结果
     */
    @Override
    public int updateTreasurebox(Treasurebox treasurebox) {
        return treasureboxMapper.updateTreasurebox(treasurebox);
    }

    /**
     * 批量删除宝箱
     *
     * @param ids 需要删除的宝箱主键
     * @return 结果
     */
    @Override
    public int deleteTreasureboxByIds(Long[] ids) {
        return treasureboxMapper.deleteTreasureboxByIds(ids);
    }

    /**
     * 删除宝箱信息
     *
     * @param id 宝箱主键
     * @return 结果
     */
    @Override
    public int deleteTreasureboxById(Long id) {
        return treasureboxMapper.deleteTreasureboxById(id);
    }

    /**
     * 获取所有宝箱
     * @return
     */
    @Override
    public List<Treasurebox> getTreasurebox() {
        return treasureboxMapper.getTreasurebox();
    }

    /**
     * 根据当前宝箱id查询宝箱中的所有礼物
     * @param boxId
     * @return
     */
    @Override
    public List<PercentageVO> getboxGift(Long boxId) {
        List<BoxPercentageVO> boxPercentageVOS = treasureboxMapper.getboxGift(boxId);
        DecimalFormat decimalFormat = new DecimalFormat("0.00%");  // 格式化为带百分号的形式
        List<PercentageVO> vos = new ArrayList<>();
        for (BoxPercentageVO boxPercentageVO : boxPercentageVOS) {
            PercentageVO percentageVO = new PercentageVO();
            percentageVO.setGiftName(boxPercentageVO.getGift().getGiftName());
            BigDecimal percentage = boxPercentageVO.getPercentage();
            String formattedPercentage = decimalFormat.format(percentage);  // 格式化 percentage
            percentageVO.setPercentage(formattedPercentage);
            percentageVO.setGift(boxPercentageVO.getGift());
            vos.add(percentageVO);
        }
        return vos;
    }

    /**
     * 查询从当天凌晨0点起到发起请求的时间的所有中奖记录
     * @return
     */
    @Override
    public List<Boxrecord> getWinRecord() {
        return treasureboxMapper.getWinRecord();
    }

    /**
     * 根据宝箱id查询每种礼物的百分比
     * @param boxId
     * @return
     */
    @Override
    public List<PercentageVO> getBoxPercentage(Long boxId) {
        List<BoxPercentageVO> boxPercentageVOS = treasureboxMapper.selectByBoxId(boxId);
        DecimalFormat decimalFormat = new DecimalFormat("0.00%");  // 格式化为带百分号的形式
        List<PercentageVO> vos = new ArrayList<>();
        for (BoxPercentageVO boxPercentageVO : boxPercentageVOS) {
            PercentageVO percentageVO = new PercentageVO();
            percentageVO.setGiftName(boxPercentageVO.getGift().getGiftName());
            BigDecimal percentage = boxPercentageVO.getPercentage();
            String formattedPercentage = decimalFormat.format(percentage);  // 格式化 percentage
            percentageVO.setPercentage(formattedPercentage);
            vos.add(percentageVO);
        }
        return vos;
    }
}
