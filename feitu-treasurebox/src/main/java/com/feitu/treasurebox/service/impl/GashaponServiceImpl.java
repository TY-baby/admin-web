package com.feitu.treasurebox.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.treasurebox.domain.Gashapon;
import com.feitu.treasurebox.mapper.GashaponMapper;
import com.feitu.treasurebox.service.IGashaponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.*;

import static com.feitu.lottery.constant.GameConstant.PRIZE_POOL;
import static com.feitu.lottery.constant.GameConstant.TOKEN;

/**
 * 扭蛋机实体类Service业务层处理
 *
 * @author feitu
 * @date 2023-11-22
 */
@Service
public class GashaponServiceImpl extends ServiceImpl<GashaponMapper, Gashapon> implements IGashaponService {
    @Autowired
    private GashaponMapper gashaponMapper;

    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 查询扭蛋机实体类
     *
     * @param id 扭蛋机实体类主键
     * @return 扭蛋机实体类
     */
    @Override
    public Gashapon selectGashaponById(Long id) {
        return gashaponMapper.selectGashaponById(id);
    }

    /**
     * 查询扭蛋机实体类列表
     *
     * @param gashapon 扭蛋机实体类
     * @return 扭蛋机实体类
     */
    @Override
    public List<Gashapon> selectGashaponList(Gashapon gashapon) {
        return gashaponMapper.selectGashaponList(gashapon);
    }

    /**
     * 新增扭蛋机实体类
     *
     * @param gashapon 扭蛋机实体类
     * @return 结果
     */
    @Override
    public int insertGashapon(Gashapon gashapon) {
            return gashaponMapper.insertGashapon(gashapon);
    }

    /**
     * 修改扭蛋机实体类
     *
     * @param gashapon 扭蛋机实体类
     * @return 结果
     */
    @Override
    public int updateGashapon(Gashapon gashapon) {
        return gashaponMapper.updateGashapon(gashapon);
    }

    /**
     * 批量删除扭蛋机实体类
     *
     * @param ids 需要删除的扭蛋机实体类主键
     * @return 结果
     */
    @Override
    public int deleteGashaponByIds(Long[] ids) {
        return gashaponMapper.deleteGashaponByIds(ids);
    }

    /**
     * 删除扭蛋机实体类信息
     *
     * @param id 扭蛋机实体类主键
     * @return 结果
     */
    @Override
    public int deleteGashaponById(Long id) {
        return gashaponMapper.deleteGashaponById(id);
    }

    /**
     * 获取扭蛋
     * @return
     */
    @Override
    public Map<String,Object> selectAll(String userId) {
        List<Gashapon> gashapons = gashaponMapper.selectAll();
        Object o = redisTemplate.opsForValue().get(TOKEN);
        if(Objects.nonNull(o)){
            Object o1 = redisTemplate.opsForHash().get(PRIZE_POOL + (int) o, userId);
            if(Objects.nonNull(o1)){
                gashapons = (List<Gashapon>) o1;
            }
        }
        long sum = gashapons.stream().mapToLong(g -> g.getUserDefined().longValue()).sum();
        HashMap<String, Object> stringObjectHashMap = new HashMap<>();
        stringObjectHashMap.put("gashapons",gashapons);
        stringObjectHashMap.put("sum",sum);
        return stringObjectHashMap;
    }
}
