package com.feitu.titivate.mapper;

import com.feitu.titivate.domain.AttireShop;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 装扮列Mapper接口
 *
 * @author feitu
 * @date 2023-10-12
 */
public interface AttireShopMapper
{
    /**
     * 查询装扮列
     *
     * @param id 装扮列主键
     * @return 装扮列
     */
    public AttireShop selectAttireShopById(Long id);

    /**
     * 查询装扮列列表
     *
     * @param attireShop 装扮列
     * @return 装扮列集合
     */
    public List<AttireShop> selectAttireShopList(AttireShop attireShop);

    /**
     * 新增装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    public int insertAttireShop(AttireShop attireShop);

    /**
     * 修改装扮列
     *
     * @param attireShop 装扮列
     * @return 结果
     */
    public int updateAttireShop(AttireShop attireShop);

    /**
     * 删除装扮列
     *
     * @param id 装扮列主键
     * @return 结果
     */
    public int deleteAttireShopById(Long id);

    /**
     * 批量删除装扮列
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttireShopByIds(Long[] ids);

    List<AttireShop> getShopList();



    List<AttireShop> selectBatchIds(@Param("ids") List<Long> ids);

    int batchUpdate(@Param("ids")List<Long> ids,@Param("shopStateOffsale") int shopStateOffsale);



    Long selectUserDiamondNow(Long userId);


    int selectFindByUser(Long recipientId);

    List<AttireShop> selectAttireList();
    int addFirstAttire(Long userId);

    List<AttireShop> selectAttireListByType(@Param("type") Long type);
}
