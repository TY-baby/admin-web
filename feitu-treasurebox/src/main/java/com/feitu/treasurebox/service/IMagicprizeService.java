package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Magicprize;

import java.util.List;

/**
 * 魔法学院奖品Service接口
 *
 * @author feitu
 * @date 2023-11-07
 */
public interface IMagicprizeService extends IService<Magicprize>
{
    /**
     * 查询魔法学院奖品
     *
     * @param id 魔法学院奖品主键
     * @return 魔法学院奖品
     */
    public Magicprize selectMagicprizeById(Long id);

    /**
     * 查询魔法学院奖品列表
     *
     * @param magicprize 魔法学院奖品
     * @return 魔法学院奖品集合
     */
    public List<Magicprize> selectMagicprizeList(Magicprize magicprize);

    /**
     * 新增魔法学院奖品
     *
     * @param magicprize 魔法学院奖品
     * @return 结果
     */
    public int insertMagicprize(Magicprize magicprize);

    /**
     * 修改魔法学院奖品
     *
     * @param magicprize 魔法学院奖品
     * @return 结果
     */
    public int updateMagicprize(Magicprize magicprize);

    /**
     * 批量删除魔法学院奖品
     *
     * @param ids 需要删除的魔法学院奖品主键集合
     * @return 结果
     */
    public int deleteMagicprizeByIds(Long[] ids);

    /**
     * 删除魔法学院奖品信息
     *
     * @param id 魔法学院奖品主键
     * @return 结果
     */
    public int deleteMagicprizeById(Long id);
}
