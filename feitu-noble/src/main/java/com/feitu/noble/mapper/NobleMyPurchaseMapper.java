package com.feitu.noble.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.noble.domain.NobleMyPurchase;
import com.feitu.noble.domain.form.UserNobleForm;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 拥有的贵族Mapper接口
 *
 * @author feitu
 * @date 2023-12-14
 */
public interface NobleMyPurchaseMapper extends BaseMapper<NobleMyPurchase>
{
    /**
     * 查询拥有的贵族
     *
     * @param id 拥有的贵族主键
     * @return 拥有的贵族
     */
    public NobleMyPurchase selectNobleMyPurchaseById(Long id);

    /**
     * 查询拥有的贵族列表
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 拥有的贵族集合
     */
    public List<NobleMyPurchase> selectNobleMyPurchaseList(NobleMyPurchase nobleMyPurchase);

    /**
     * 新增拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    public int insertNobleMyPurchase(NobleMyPurchase nobleMyPurchase);

    /**
     * 修改拥有的贵族
     *
     * @param nobleMyPurchase 拥有的贵族
     * @return 结果
     */
    public int updateNobleMyPurchase(NobleMyPurchase nobleMyPurchase);

    /**
     * 删除拥有的贵族
     *
     * @param id 拥有的贵族主键
     * @return 结果
     */
    public int deleteNobleMyPurchaseById(Long id);

    /**
     * 批量删除拥有的贵族
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteNobleMyPurchaseByIds(Long[] ids);

    List<NobleMyPurchase> selectNobleMyPurchaseFindIds(@Param("userId") Long userId);

    int updateNobleMyPurchaseList(@Param("userId") Long userId,@Param("id")Long id);

    NobleMyPurchase selectNobleMyPurchase(@Param("userId") Long userId,@Param("useStatus") Integer useStatus,@Param("isDelete") Integer isDelete);

    int updateByUserId(NobleMyPurchase nobleMyPurchase3);

    List<NobleMyPurchase> selectUseStatusOne(@Param("nobleUserId") Long nobleUserId,@Param("useStatus") int useStatus);

    List<UserNobleForm> selectUserNoble(Long userId);
}
