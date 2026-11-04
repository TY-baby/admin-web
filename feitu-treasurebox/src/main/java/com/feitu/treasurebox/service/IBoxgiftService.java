package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.gift.domain.GiftGift;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.domain.TreasureboxGiftdto;

import java.util.List;

/**
 * 宝箱礼物Service接口
 *
 * @author feitu
 * @date 2023-10-31
 */
public interface IBoxgiftService extends IService<Boxgift>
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
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    public int insertBoxgift(TreasureboxGiftdto treasureboxGiftdto);

    /**
     * 修改宝箱礼物
     *
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    public int updateBoxgift(TreasureboxGiftdto treasureboxGiftdto);

    /**
     * 批量删除宝箱礼物
     *
     * @param ids 需要删除的宝箱礼物主键集合
     * @return 结果
     */
    public int deleteBoxgiftByIds(Long[] ids);

    /**
     * 删除宝箱礼物信息
     *
     * @param id 宝箱礼物主键
     * @return 结果
     */
    public int deleteBoxgiftById(Long id);

    /**
     * 根据宝箱id查询奖品
     * @param boxId
     * @return
     */
    GiftGift selectGiftsByBox(Long boxId);

    /**
     * 查询所有宝箱礼物
     * @param giftGift
     * @return
     */
    List<GiftGift> selectgiftlist(GiftGift giftGift);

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
     * 获取礼物详情（宝箱列表中）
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
    int deleteByMiddle(Long[] ids);
}
