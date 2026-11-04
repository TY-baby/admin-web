package com.feitu.gift.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.domain.GiftGiftForm;
import com.feitu.common.exception.RestAssert;
import com.feitu.gift.domain.GiftBackpack;
import com.feitu.gift.mapper.GiftBackpackMapper;
import com.feitu.gift.service.IGiftBackpackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * 礼物背包Service业务层处理
 *
 * @author feitu
 * @date 2023-11-11
 */
@Service
public class GiftBackpackServiceImpl extends ServiceImpl<GiftBackpackMapper, GiftBackpack> implements IGiftBackpackService {
    @Autowired
    private GiftBackpackMapper giftBackpackMapper;

    /**
     * 查询礼物背包
     *
     * @param id 礼物背包主键
     * @return 礼物背包
     */
    @Override
    public GiftBackpack selectGiftBackpackById(Long id) {
        return giftBackpackMapper.selectGiftBackpackById(id);
    }

    /**
     * 查询礼物背包列表
     *
     * @param giftBackpack 礼物背包
     * @return 礼物背包
     */
    @Override
    public List<GiftBackpack> selectGiftBackpackList(GiftBackpack giftBackpack) {
        return giftBackpackMapper.selectGiftBackpackList(giftBackpack);
    }

    /**
     * 新增礼物背包
     *
     * @param giftBackpack 礼物背包
     * @return 结果
     */
    @Override
    public int insertGiftBackpack(GiftBackpack giftBackpack) {
        return giftBackpackMapper.insertGiftBackpack(giftBackpack);
    }

    /**
     * 修改礼物背包
     *
     * @param giftBackpack 礼物背包
     * @return 结果
     */
    @Override
    public int updateGiftBackpack(GiftBackpack giftBackpack) {
        return giftBackpackMapper.updateGiftBackpack(giftBackpack);
    }

    /**
     * 批量删除礼物背包
     *
     * @param ids 需要删除的礼物背包主键
     * @return 结果
     */
    @Override
    public int deleteGiftBackpackByIds(Long isDelete, Long[] ids) {
        return giftBackpackMapper.deleteGiftBackpackByIds(isDelete, ids);
    }

    /**
     * 删除礼物背包信息
     *
     * @param id 礼物背包主键
     * @return 结果
     */
    @Override
    public int deleteGiftBackpackById(Long isDelete, Long id) {
        return giftBackpackMapper.deleteGiftBackpackById(isDelete, id);
    }


    @Override
    public List<GiftGiftForm> selectUserBack(Long userId) {
        return giftBackpackMapper.selectUserBack(userId);
    }

    @Override
    public int updateUserBack(Long id, Long giftNum) {
        return giftBackpackMapper.updateUserBack(id,giftNum);
    }

    @Override
    public GiftBackpack selectGift(Long giftId, Long userId) {
        return giftBackpackMapper.selectGift(giftId, userId);
    }

    @Override
    public int updateGift(GiftBackpack giftBackpack) {
        return giftBackpackMapper.updateGiftBackpack(giftBackpack);
    }

    /**
     * 礼物入背包
     *
     * @param giftBackpack 礼物集合
     */
    @Override
    public boolean giftToBackpack(GiftBackpack giftBackpack) {
        if (null == giftBackpack) {
            return true;
        }
        RestAssert.fail(null == giftBackpack.getGiftId()
                        || null == giftBackpack.getUserId()
                , "礼物id和用户id不能为空!");
        GiftBackpack one = super.getOne(Wrappers.<GiftBackpack>lambdaQuery().eq(GiftBackpack::getUserId, giftBackpack.getUserId()).eq(GiftBackpack::getGiftId, giftBackpack.getGiftId()));
        if (one == null) {
            giftBackpack.setGiftNum(1L);
            giftBackpack.setCreatedTime(new Date());
            return super.save(giftBackpack);
        }
        one.setUpdatedTime(new Date());
        one.setGiftNum(one.getGiftNum() + 1L);
        return super.updateById(one);
    }

    /**
     * 批量礼物入背包 - 同一用户
     *
     * @param giftList 礼物集合
     */
    @Override
    public boolean giftToBackpackBatch(List<GiftBackpack> giftList) {
        if (CollectionUtils.isEmpty(giftList)) {
            return true;
        }
        for (GiftBackpack giftBackpack : giftList) {
            RestAssert.fail(null == giftBackpack.getGiftId()
                            || null == giftBackpack.getUserId()
                    , "礼物id和用户id不能为空!");
        }
        Long userId = giftList.get(0).getUserId();
        List<Long> giftIds = giftList.stream().map(GiftBackpack::getGiftId).distinct().collect(toList());
        List<GiftBackpack> giftRecords = super.list(Wrappers.<GiftBackpack>lambdaQuery().eq(GiftBackpack::getUserId, userId).in(GiftBackpack::getGiftId, giftIds));
        Map<Long, List<GiftBackpack>> giftListMap = new HashMap<>();
        for (GiftBackpack giftBackpack : giftList) {
            giftListMap.computeIfAbsent(giftBackpack.getGiftId(), k -> new ArrayList<>()).add(giftBackpack);
        }
        Map<Long, GiftBackpack> recordMap = giftRecords.stream().collect(Collectors.toMap(GiftBackpack::getGiftId, Function.identity(), (k1, k2) -> k1));
        List<GiftBackpack> insertOrUpdates = new ArrayList<>();
        if (CollectionUtils.isEmpty(giftRecords)) {
            for (Map.Entry<Long, List<GiftBackpack>> entry : giftListMap.entrySet()) {
                GiftBackpack giftBackpack = new GiftBackpack();
                giftBackpack.setUserId(userId);
                giftBackpack.setGiftId(entry.getKey());
                giftBackpack.setCreatedTime(new Date());
                giftBackpack.setGiftNum((long) entry.getValue().size());
                insertOrUpdates.add(giftBackpack);
            }
            return super.saveBatch(insertOrUpdates);
        }
        for (Long giftId : giftIds) {
            GiftBackpack dbRecord = recordMap.get(giftId);
            long giftNum = giftListMap.get(giftId).size();
            //取到了说明这个礼物数据库中存在,则更新
            if (Objects.nonNull(dbRecord)) {
                dbRecord.setGiftNum(dbRecord.getGiftNum() + giftNum);
                dbRecord.setUpdatedTime(new Date());
                insertOrUpdates.add(dbRecord);
                continue;
            }
            //没取到插入新的
            GiftBackpack giftBackpack = new GiftBackpack();
            giftBackpack.setUserId(userId);
            giftBackpack.setGiftId(giftId);
            giftBackpack.setCreatedTime(new Date());
            giftBackpack.setGiftNum(giftNum);
            insertOrUpdates.add(giftBackpack);
        }
        return super.saveOrUpdateBatch(insertOrUpdates);
    }


}
