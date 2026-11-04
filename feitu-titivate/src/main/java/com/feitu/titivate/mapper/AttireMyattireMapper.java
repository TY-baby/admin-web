package com.feitu.titivate.mapper;

import com.feitu.common.domain.AttireMyattire;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 我的装扮Mapper接口
 *
 * @author feitu
 * @date 2023-10-12
 */
public interface AttireMyattireMapper
{
    /**
     * 查询我的装扮
     *
     * @param id 我的装扮主键
     * @return 我的装扮
     */
    public AttireMyattire selectAttireMyattireById(Long id);

    /**
     * 查询我的装扮列表
     *
     * @param attireMyattire 我的装扮
     * @return 我的装扮集合
     */
    public List<AttireMyattire> selectAttireMyattireList(AttireMyattire attireMyattire);

    /**
     * 新增我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    public int insertAttireMyattire(AttireMyattire attireMyattire);

    /**
     * 修改我的装扮
     *
     * @param attireMyattire 我的装扮
     * @return 结果
     */
    public int updateAttireMyattire(AttireMyattire attireMyattire);

    /**
     * 删除我的装扮
     *
     * @param id 我的装扮主键
     * @return 结果
     */
    public int deleteAttireMyattireById(Long id);

    /**
     * 批量删除我的装扮
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttireMyattireByIds(Long[] ids);

    void updateAttirePurchase(Long userId);

    AttireMyattire selectAttireMyattireFindById(@Param("userId")Long  userId,@Param("shopId") Long shopId);

    int updateAttireMyattireUserId(AttireMyattire attireMyattire);

    List<AttireMyattire> selectByFindUserId(Long userId);

    int updateMyattireStatus(Long userId);

    int updateStatus(Long myAttireId);

    List<String> selectNobleList();

    int updateUserStatus(@Param("categoryId") Long categoryId,@Param("userId") Long userId);

    int updateBatchByUserIdAndShopId(@Param("updates") List<AttireMyattire> updates);
}
