package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.gift.domain.GiftGift;
import com.feitu.gift.mapper.GiftGiftMapper;
import com.feitu.treasurebox.domain.Boxgift;
import com.feitu.treasurebox.domain.Treasurebox;
import com.feitu.treasurebox.domain.TreasureboxGiftdto;
import com.feitu.treasurebox.mapper.BoxgiftMapper;
import com.feitu.treasurebox.service.IBoxgiftService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 宝箱礼物Service业务层处理
 *
 * @author feitu
 * @date 2023-10-31
 */
@Service
public class BoxgiftServiceImpl extends ServiceImpl<BoxgiftMapper, Boxgift> implements IBoxgiftService {
    @Autowired
    private BoxgiftMapper boxgiftMapper;
    @Autowired
    private GiftGiftMapper giftGiftMapper;

    /**
     * 查询宝箱礼物
     *
     * @param id 宝箱礼物主键
     * @return 宝箱礼物
     */
    @Override
    public Boxgift selectBoxgiftById(Long id) {
        return boxgiftMapper.selectBoxgiftById(id);
    }

    /**
     * 查询宝箱礼物列表
     *
     * @param boxgift 宝箱礼物
     * @return 宝箱礼物
     */
    @Override
    public List<Boxgift> selectBoxgiftList(Boxgift boxgift) {
        List<Boxgift> boxgifts = boxgiftMapper.findBymiddle(boxgift);
        return boxgifts;
    }

    /**
     * 新增宝箱礼物
     *
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    @Override
    public int insertBoxgift(TreasureboxGiftdto treasureboxGiftdto) {
        return boxgiftMapper.insertByMiddle(treasureboxGiftdto);
    }

    /**
     * 修改宝箱礼物
     *
     * @param treasureboxGiftdto 宝箱礼物
     * @return 结果
     */
    @Override
    public int updateBoxgift(TreasureboxGiftdto treasureboxGiftdto) {
        return boxgiftMapper.updateBoxgift(treasureboxGiftdto);
    }

    /**
     * 批量删除宝箱礼物
     *
     * @param ids 需要删除的宝箱礼物主键
     * @return 结果
     */
    @Override
    public int deleteBoxgiftByIds(Long[] ids) {
        return boxgiftMapper.deleteBoxgiftByIds(ids);
    }

    /**
     * 删除宝箱礼物信息
     *
     * @param id 宝箱礼物主键
     * @return 结果
     */
    @Override
    public int deleteBoxgiftById(Long id) {
        return boxgiftMapper.deleteBoxgiftById(id);
    }

    /**
     * 根据宝箱id查询奖品
     * @param boxId
     * @return
     */
    @Override
    public GiftGift selectGiftsByBox(Long boxId) {
        return giftGiftMapper.selectGiftGiftById(boxId);
    }

    /**
     * 查询所有宝箱礼物
     * @param giftGift
     * @return
     */
    @Override
    public List<GiftGift> selectgiftlist(GiftGift giftGift) {
        return giftGiftMapper.selectGiftGiftList(giftGift);
    }

    /**
     * 根据宝箱id和礼物id查询宝箱礼物
     * @param id
     * @return
     */
    @Override
    public TreasureboxGiftdto selectByGiftId(Long id) {
        TreasureboxGiftdto treasureboxGiftdto = boxgiftMapper.selectByGiftId(id);
        return treasureboxGiftdto;
    }

    /**
     * 获取当前宝箱中的所有礼物
     * @param id
     * @return
     */
    @Override
    public List<TreasureboxGiftdto> getBoxgiftDatil(Long id) {
        return boxgiftMapper.getBoxgiftDatil(id);
    }

    /**
     * 查询礼物详情
     * @param id
     * @return
     */
    @Override
    public TreasureboxGiftdto getGiftDatils(Long id) {
        return boxgiftMapper.getGiftDatils(id);
    }

    /**
     * 查询宝箱等级和id
     * @return
     */
    @Override
    public List<Treasurebox> getgiftListByMiddle() {
        return boxgiftMapper.getgiftListByMiddle();
    }

    /**
     * 从礼物表中查询宝箱礼物
     * @return
     */
    @Override
    public List<GiftGift> getGiftsList() {
        return boxgiftMapper.getGiftsList();
    }

    /**
     * 删除宝箱礼物
     * @param ids
     * @return
     */
    @Override
    public int deleteByMiddle(Long[] ids) {
        return boxgiftMapper.eleteByMiddle(ids);
    }

}
