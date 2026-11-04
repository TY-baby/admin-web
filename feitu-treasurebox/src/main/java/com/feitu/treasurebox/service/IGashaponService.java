package com.feitu.treasurebox.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.treasurebox.domain.Gashapon;

import java.util.List;
import java.util.Map;

/**
 * 扭蛋机实体类Service接口
 *
 * @author feitu
 * @date 2023-11-22
 */
public interface IGashaponService extends IService<Gashapon>
{
    /**
     * 查询扭蛋机实体类
     *
     * @param id 扭蛋机实体类主键
     * @return 扭蛋机实体类
     */
    public Gashapon selectGashaponById(Long id);

    /**
     * 查询扭蛋机实体类列表
     *
     * @param gashapon 扭蛋机实体类
     * @return 扭蛋机实体类集合
     */
    public List<Gashapon> selectGashaponList(Gashapon gashapon);

    /**
     * 新增扭蛋机实体类
     *
     * @param gashapon 扭蛋机实体类
     * @return 结果
     */
    public int insertGashapon(Gashapon gashapon);

    /**
     * 修改扭蛋机实体类
     *
     * @param gashapon 扭蛋机实体类
     * @return 结果
     */
    public int updateGashapon(Gashapon gashapon);

    /**
     * 批量删除扭蛋机实体类
     *
     * @param ids 需要删除的扭蛋机实体类主键集合
     * @return 结果
     */
    public int deleteGashaponByIds(Long[] ids);

    /**
     * 删除扭蛋机实体类信息
     *
     * @param id 扭蛋机实体类主键
     * @return 结果
     */
    public int deleteGashaponById(Long id);

    /**
     * 获取扭蛋
     * @return
     */
    Map<String,Object> selectAll(String userId);

}
