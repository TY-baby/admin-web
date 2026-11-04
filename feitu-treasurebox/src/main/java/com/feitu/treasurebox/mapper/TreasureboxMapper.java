package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.lottery.domain.BoxPercentageVO;
import com.feitu.treasurebox.domain.BoxVO;
import com.feitu.treasurebox.domain.Boxrecord;
import com.feitu.treasurebox.domain.Treasurebox;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 宝箱Mapper接口
 *
 * @author feitu
 * @date 2023-10-31
 */
public interface TreasureboxMapper extends BaseMapper<Treasurebox>
{
    /**
     * 查询宝箱
     *
     * @param id 宝箱主键
     * @return 宝箱
     */
    public Treasurebox selectTreasureboxById(@Param("id") Long id);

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
     * 删除宝箱
     *
     * @param id 宝箱主键
     * @return 结果
     */
    public int deleteTreasureboxById(Long id);

    /**
     * 批量删除宝箱
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTreasureboxByIds(Long[] ids);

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
    List<BoxPercentageVO> getboxGift(Long boxId);

    /**
     * 查询从当天凌晨0点起到发起请求的时间的所有中奖记录
     * @return
     */
    List<Boxrecord> getWinRecord();

    /**
     * 根据宝箱id查询当前宝箱的所有礼物
     * @param boxId
     * @return
     */
    List<BoxPercentageVO> selectByBoxId(Long boxId);

    void insertGift(BoxVO boxVO);

    List<Long> selectTemporary();
}
