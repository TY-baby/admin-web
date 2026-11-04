package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.lottery.domain.PercentageVO;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.Treasurebox;

import java.util.List;

/**
 * 宝箱Service接口
 *
 * @author feitu
 * @date 2023-10-31
 */
public interface ITreasureboxService extends IService<Treasurebox>
{
    /**
     * 查询宝箱
     *
     * @param id 宝箱主键
     * @return 宝箱
     */
    public Treasurebox selectTreasureboxById(Long id);

    /**
     * 查询宝箱列表
     *
     * @param treasurebox 宝箱
     * @return 宝箱集合
     */
    public List<Treasurebox> selectTreasureboxList(Treasurebox treasurebox);

    /**
     * 新增宝箱
     *
     * @param treasurebox 宝箱
     * @return 结果
     */
    public int insertTreasurebox(Treasurebox treasurebox);

    /**
     * 修改宝箱
     *
     * @param treasurebox 宝箱
     * @return 结果
     */
    public int updateTreasurebox(Treasurebox treasurebox);

    /**
     * 批量删除宝箱
     *
     * @param ids 需要删除的宝箱主键集合
     * @return 结果
     */
    public int deleteTreasureboxByIds(Long[] ids);

    /**
     * 删除宝箱信息
     *
     * @param id 宝箱主键
     * @return 结果
     */
    public int deleteTreasureboxById(Long id);

    /**
     * 获取所有宝箱
     * @return
     */
    List<Treasurebox> getTreasurebox();

    /**
     * 根据当前宝箱id查询宝箱中的所有礼物
     * @param boxId
     * @return
     */
    List<PercentageVO> getboxGift(Long boxId);

    /**
     * 查询从当天凌晨0点起到发起请求的时间的所有中奖记录
     * @return
     */
    List<Boxrecord> getWinRecord();

    /**
     * 根据宝箱id查询每种礼物的百分比
     * @param boxId
     * @return
     */
    List<PercentageVO> getBoxPercentage(Long boxId);
}
