package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Magicprize;
import com.feitu.treasurebox.mapper.MagicprizeMapper;
import com.feitu.treasurebox.service.IMagicprizeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 魔法学院奖品Service业务层处理
 *
 * @author feitu
 * @date 2023-11-07
 */
@Service
public class MagicprizeServiceImpl extends ServiceImpl<MagicprizeMapper, Magicprize> implements IMagicprizeService {
    @Autowired
    private MagicprizeMapper magicprizeMapper;

    /**
     * 查询魔法学院奖品
     *
     * @param id 魔法学院奖品主键
     * @return 魔法学院奖品
     */
    @Override
    public Magicprize selectMagicprizeById(Long id) {
        return magicprizeMapper.selectMagicprizeById(id);
    }

    /**
     * 查询魔法学院奖品列表
     *
     * @param magicprize 魔法学院奖品
     * @return 魔法学院奖品
     */
    @Override
    public List<Magicprize> selectMagicprizeList(Magicprize magicprize) {
        return magicprizeMapper.selectMagicprizeList(magicprize);
    }

    /**
     * 新增魔法学院奖品
     *
     * @param magicprize 魔法学院奖品
     * @return 结果
     */
    @Override
    public int insertMagicprize(Magicprize magicprize) {
            return magicprizeMapper.insertMagicprize(magicprize);
    }

    /**
     * 修改魔法学院奖品
     *
     * @param magicprize 魔法学院奖品
     * @return 结果
     */
    @Override
    public int updateMagicprize(Magicprize magicprize) {
        return magicprizeMapper.updateMagicprize(magicprize);
    }

    /**
     * 批量删除魔法学院奖品
     *
     * @param ids 需要删除的魔法学院奖品主键
     * @return 结果
     */
    @Override
    public int deleteMagicprizeByIds(Long[] ids) {
        return magicprizeMapper.deleteMagicprizeByIds(ids);
    }

    /**
     * 删除魔法学院奖品信息
     *
     * @param id 魔法学院奖品主键
     * @return 结果
     */
    @Override
    public int deleteMagicprizeById(Long id) {
        return magicprizeMapper.deleteMagicprizeById(id);
    }
}
