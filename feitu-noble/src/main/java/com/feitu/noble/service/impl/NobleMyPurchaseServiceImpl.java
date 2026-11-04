package com.feitu.noble.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.form.UserNobleForm;
import com.feitu.noble.mapper.NobleMyPurchaseMapper;
import com.feitu.noble.service.INobleMyPurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 拥有的贵族Service业务层处理
 *
 * @author feitu
 * @date 2023-12-14
 */
@Service
public class NobleMyPurchaseServiceImpl extends ServiceImpl<NobleMyPurchaseMapper, NobleMyPurchase> implements INobleMyPurchaseService {
    @Autowired
    private NobleMyPurchaseMapper nobleMyPurchaseMapper;

    /**
     * 查询拥有的贵族
     *
     * @param id 拥有的贵族主键
     * @return 拥有的贵族
     */
    @Override
    public NobleMyPurchase selectNobleMyPurchaseById(Long id) {
        return nobleMyPurchaseMapper.selectNobleMyPurchaseById(id);
    }

    /**
     * 查询拥有的贵族列表
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 拥有的贵族
     */
    @Override
    public List<NobleMyPurchase> selectNobleMyPurchaseList(NobleMyPurchase nobleMyPurchase) {
        return nobleMyPurchaseMapper.selectNobleMyPurchaseList(nobleMyPurchase);
    }

    /**
     * 新增拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    @Override
    public int insertNobleMyPurchase(NobleMyPurchase nobleMyPurchase) {
            return nobleMyPurchaseMapper.insertNobleMyPurchase(nobleMyPurchase);
    }

    /**
     * 修改拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    @Override
    public int updateNobleMyPurchase(NobleMyPurchase nobleMyPurchase) {
        return nobleMyPurchaseMapper.updateNobleMyPurchase(nobleMyPurchase);
    }

    /**
     * 批量删除拥有的贵族
     *
     * @param ids 需要删除的拥有的贵族主键
     * @return 结果
     */
    @Override
    public int deleteNobleMyPurchaseByIds(Long[] ids) {
        return nobleMyPurchaseMapper.deleteNobleMyPurchaseByIds(ids);
    }

    /**
     * 删除拥有的贵族信息
     *
     * @param id 拥有的贵族主键
     * @return 结果
     */
    @Override
    public int deleteNobleMyPurchaseById(Long id) {
        return nobleMyPurchaseMapper.deleteNobleMyPurchaseById(id);
    }

    @Override
    public List<NobleMyPurchase> selectNobleMyPurchaseFindIds(Long userId) {

        return nobleMyPurchaseMapper.selectNobleMyPurchaseFindIds(userId);
    }

    @Override
    public int updateNobleMyPurchaseList(Long userId,Long id) {
        return nobleMyPurchaseMapper.updateNobleMyPurchaseList(userId,id);
    }

    @Override
    public NobleMyPurchase selectNobleMyPurchase(Long userId,Integer useStatus,Integer isDelete) {
        return nobleMyPurchaseMapper.selectNobleMyPurchase(userId,useStatus,isDelete);
    }

    @Override
    public int updateByUserId(NobleMyPurchase nobleMyPurchase3) {
        return nobleMyPurchaseMapper.updateByUserId(nobleMyPurchase3);
    }

    @Override
    public List<UserNobleForm> selectUserNoble(Long userId) {
        return nobleMyPurchaseMapper.selectUserNoble(userId);
    }


}
