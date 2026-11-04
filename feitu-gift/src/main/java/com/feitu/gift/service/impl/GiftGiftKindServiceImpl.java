package com.feitu.gift.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.gift.domain.GiftGiftKind;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.gift.domain.form.GiftKindForm;
import com.feitu.gift.mapper.GiftGiftKindMapper;
import com.feitu.gift.service.IGiftBackpackService;
import com.feitu.gift.service.IGiftGiftKindService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 礼物类型Service业务层处理
 *
 * @author feitu
 * @date 2023-11-11
 */
@Service
public class GiftGiftKindServiceImpl extends ServiceImpl<GiftGiftKindMapper, GiftGiftKind> implements IGiftGiftKindService {
    @Autowired
    private GiftGiftKindMapper giftGiftKindMapper;
    @Autowired
    private IGiftBackpackService giftBackpackService;

    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 查询礼物类型
     *
     * @param id 礼物类型主键
     * @return 礼物类型
     */
    @Override
    public GiftGiftKind selectGiftGiftKindById(Long id) {
        return giftGiftKindMapper.selectGiftGiftKindById(id);
    }

    /**
     * 查询礼物类型列表
     *
     * @param giftGiftKind 礼物类型
     * @return 礼物类型
     */
    @Override
    public List<GiftGiftKind> selectGiftGiftKindList(GiftGiftKind giftGiftKind) {
        return giftGiftKindMapper.selectGiftGiftKindList(giftGiftKind);
    }

    /**
     * 新增礼物类型
     *
     * @param giftGiftKind 礼物类型
     * @return 结果
     */
    @Override
    public int insertGiftGiftKind(GiftGiftKind giftGiftKind) {
        int i = giftGiftKindMapper.insertGiftGiftKind(giftGiftKind);
        giftGiftKindMapper.updateGiftGiftKind(giftGiftKind);
        return i;
    }

    /**
     * 修改礼物类型
     *
     * @param giftGiftKind 礼物类型
     * @return 结果
     */
    @Override
    public int updateGiftGiftKind(GiftGiftKind giftGiftKind) {
        giftGiftKind.setUpdateTime(DateUtils.getNowDate());
        int i = giftGiftKindMapper.updateGiftGiftKind(giftGiftKind);
        return i;
    }

    /**
     * 批量删除礼物类型
     *
     * @param ids 需要删除的礼物类型主键
     * @return 结果
     */
    @Override
    public int deleteGiftGiftKindByIds(Long delFlag, Long[] ids) {
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return giftGiftKindMapper.deleteGiftGiftKindByIds(delFlag, ids);
    }

    /**
     * 删除礼物类型信息
     *
     * @param id 礼物类型主键
     * @return 结果
     */
    @Override
    public int deleteGiftGiftKindById(Long delFlag, Long id) {
        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        return giftGiftKindMapper.deleteGiftGiftKindById(delFlag, id);
    }

    @Override
    public List<GiftKindForm> getTypeList() {
        Long userId = SecurityUtils.getUserId();
//        Long userId = 865713891L;
//        redisTemplate.delete(BaseConstans.BaseGift.FEITU_GIFT);
        List<GiftKindForm> giftGifts = new ArrayList<>();
        ZSetOperations zSetOperations = redisTemplate.opsForZSet();
        Set<GiftKindForm> feituGift = zSetOperations.range(BaseConstans.BaseGift.FEITU_GIFT, 0, -1);//宝箱 基础礼物
        assert feituGift != null;
        giftGifts = new ArrayList<>(feituGift);
        // 从reids中直接获取礼物，有就返回
        if (giftGifts.isEmpty()) {
            synchronized (GiftGiftServiceImpl.class) {
                if (!giftGifts.isEmpty()) {
                    return giftGifts;
                }
                //数据库中查出所有礼物,存入redis
                giftGifts = giftGiftKindMapper.getTypeList();
                List<GiftGiftForm> list = giftGiftKindMapper.getTreasureBoxLevel();
                for (GiftKindForm giftGift : giftGifts) {
                    if (giftGift.getId().intValue() == 98) {
                        giftGift.setGiftList(list);
                    }
                }
                giftGifts.forEach(k -> {
                    zSetOperations.add(BaseConstans.BaseGift.FEITU_GIFT, k, k.getId());
                });
            }
        }
        List<GiftGiftForm> myList = giftGiftKindMapper.getMyGift(userId);
        GiftKindForm giftKindForm = new GiftKindForm();
        giftKindForm.setId(99L);
        giftKindForm.setKindName("背包");
        giftKindForm.setGiftList(new ArrayList<>());
        myList = myList.stream().map(m -> {
            m.setGiftKindId(99L);
            return m;
        }).collect(Collectors.toList());
        if (!myList.isEmpty()) {
            giftKindForm.setGiftList(myList);
        }
        giftGifts.add(giftKindForm);
        return giftGifts;
    }

    @Override
    public List<GiftGiftKind> selectGiftKindList() {
        return giftGiftKindMapper.selectAllList();
    }
}
