package com.feitu.unionApplication.mapper;

import java.util.List;
import com.feitu.unionApplication.domain.UnionApplication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 工会申请Mapper接口
 *
 * @author feitu
 * @date 2024-01-28
 */
public interface UnionApplicationMapper extends BaseMapper<UnionApplication>
{
    /**
     * 查询工会申请
     *
     * @param unionApplicationId 工会申请主键
     * @return 工会申请
     */
    public UnionApplication selectUnionApplicationByUnionApplicationId(String unionApplicationId);

    /**
     * 查询工会申请列表
     *
     * @param unionApplication 工会申请
     * @return 工会申请集合
     */
    public List<UnionApplication> selectUnionApplicationList(UnionApplication unionApplication);

    /**
     * 新增工会申请
     *
     * @param unionApplication 工会申请
     * @return 结果
     */
    public int insertUnionApplication(UnionApplication unionApplication);

    /**
     * 修改工会申请
     *
     * @param unionApplication 工会申请
     * @return 结果
     */
    public int updateUnionApplication(UnionApplication unionApplication);

    /**
     * 删除工会申请
     *
     * @param unionApplicationId 工会申请主键
     * @return 结果
     */
    public int deleteUnionApplicationByUnionApplicationId(String unionApplicationId);

    /**
     * 批量删除工会申请
     *
     * @param unionApplicationIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUnionApplicationByUnionApplicationIds(String[] unionApplicationIds);
}
