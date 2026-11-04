package com.feitu.treasurebox.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.gift.domain.GiftGift;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.domain.TreasureboxGiftdto;

import java.util.List;

/**
 * 宝箱礼物Mapper接口
 *
 * @author feitu
 * @date 2023-10-31
 */
public interface BoxgiftMapper extends BaseMapper<Boxgift>
{
    /**
     * 查询宝箱礼物
     *
     * @param id 宝箱礼物主键
     * @return 宝箱礼物
     */
    public Boxgift selectBoxgiftById(Long id);

    /**
     * 查询宝箱礼物列表
     *
     * @param boxgift 宝箱礼物
     * @return 宝箱礼物集合
     */
    public List<Boxgift> selectBoxgiftList(Boxgift boxgift);

    /**
     * 新增宝箱礼物
     *
     * @param boxgift 宝箱礼物
     * @return 结果
     */
    public int insertBoxgift(Boxgift boxgift);

    /**
     * 修改宝箱礼物
     *
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    public int updateBoxgift(TreasureboxGiftdto treasureboxGiftdto);

    /**
     * 删除宝箱礼物
     *
     * @param id 宝箱礼物主键
     * @return 结果
     */
    public int deleteBoxgiftById(Long id);

    /**
     * 批量删除宝箱礼物
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBoxgiftByIds(Long[] ids);

    /**
     * 根据宝箱id查询宝箱中的礼物
     * @param boxId
     * @return
     */
    List<Boxgift> selectGiftsByBox(Long boxId);

    /**
     * 根据礼物中的宝箱id查询宝箱
     * @param id
     * @return
     */
    List<Boxgift> selectTreasureboxById(Long id);

    /**
     * 查询宝箱礼物列表
     *
     * @return 宝箱礼物
     */
    List<Boxgift> findBymiddle(Boxgift boxgift);

    /**
     * 查询礼物
     * @param id
     * @return
     */
    List<Boxgift> selectByMiddle(Long id);

    /**
     * 新增宝箱礼物
     *
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    int insertByMiddle(TreasureboxGiftdto treasureboxGiftdto);

    /**
     * 根据宝箱id和礼物id查询宝箱礼物
     * @param id
     * @return
     */
    TreasureboxGiftdto selectByGiftId(Long id);

    /**
     * 获取当前宝箱中的所有礼物
     * @param id
     * @return
     */
    List<TreasureboxGiftdto> getBoxgiftDatil(Long id);

    /**
     * 查询礼物详情
     * @param id
     * @return
     */
    TreasureboxGiftdto getGiftDatils(Long id);

    /**
     * 查询宝箱等级和id
     * @return
     */
    List<Treasurebox> getgiftListByMiddle();

    /**
     * 从礼物表中查询宝箱礼物
     * @return
     */
    List<GiftGift> getGiftsList();

    /**
     * 删除宝箱礼物
     * @param ids
     * @return
     */
    int eleteByMiddle(Long[] ids);
}
