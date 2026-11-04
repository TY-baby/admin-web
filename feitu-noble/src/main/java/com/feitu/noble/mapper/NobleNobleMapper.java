package com.feitu.noble.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.common.domain.AttireMyattire;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.NobleNoble;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.List;

/**
 * 贵族Mapper接口
 *
 * @author feitu
 * @date 2023-11-03
 */
public interface NobleNobleMapper extends BaseMapper<NobleNoble>
{
    /**
     * 查询贵族
     *
     * @param nobleId 贵族主键
     * @return 贵族
     */
    public NobleNoble selectNobleNobleByNobleId(Long nobleId);

    /**
     * 查询贵族列表
     *
     * @param nobleNoble 贵族
     * @return 贵族集合
     */
    public List<NobleNoble> selectNobleNobleList(NobleNoble nobleNoble);

    /**
     * 新增贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    public int insertNobleNoble(NobleNoble nobleNoble);

    /**
     * 修改贵族
     *
     * @param nobleNoble 贵族
     * @return 结果
     */
    public int updateNobleNoble(NobleNoble nobleNoble);

    /**
     * 删除贵族
     *
     * @param nobleId 贵族主键
     * @return 结果
     */
    public int deleteNobleNobleByNobleId(Long nobleId);

    /**
     * 批量删除贵族
     *
     * @param nobleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteNobleNobleByNobleIds(Long[] nobleIds);

    List<NobleNoble> selectNobleList();

    List<NobleNoble> getNobleList();

    int updateMyNoble(NobleMyPurchase msg);

    /***
     *	\* @param nobleId 贵族id
     *	\* @return com.feitu.noble.domain.NobleNoble
     *  \* @Date 2023/12/22 11:45
     *  \* @Author Predator
     *  \* @Description
     *  \*  根据贵族id获取特效
     **/
    NobleNoble getById(Long nobleId);

    NobleNoble getNoble(String nobleId);

    int updateAttire(@Param("id") Long id, @Param("shopImg") String shopImg);

    int selectMyAttire(@Param("s") String s,@Param("userId") Long userId);

    Long selectAttire(String s);

    int insertMyAttire(AttireMyattire attireMyattire);

    int updateMyAttire(AttireMyattire attireMyattire);

    List<AttireMyattire> getMyAttire(Long userId);

    int updateMyAttireStatus(@Param("attireMyattires") List<AttireMyattire> attireMyattires);

    int updateMyattireStatus(Long userId);
}
