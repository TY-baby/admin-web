package com.feitu.operate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.operate.domain.DetailsOfFriendshipHall;

import java.util.List;

/**
 * 实时数据Service接口
 *
 * @author feitu
 * @date 2023-12-05
 */
public interface IDetailsOfFriendshipHallService extends IService<DetailsOfFriendshipHall>
{
    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    public DetailsOfFriendshipHall selectDetailsOfFriendshipHallById(Long id);

    /**
     * 查询实时数据列表
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 实时数据集合
     */
    public List<DetailsOfFriendshipHall> selectDetailsOfFriendshipHallList(DetailsOfFriendshipHall detailsOfFriendshipHall);

    /**
     * 新增实时数据
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 结果
     */
    public int insertDetailsOfFriendshipHall(DetailsOfFriendshipHall detailsOfFriendshipHall);

    /**
     * 修改实时数据
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 结果
     */
    public int updateDetailsOfFriendshipHall(DetailsOfFriendshipHall detailsOfFriendshipHall);

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键集合
     * @return 结果
     */
    public int deleteDetailsOfFriendshipHallByIds(Long[] ids);

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    public int deleteDetailsOfFriendshipHallById(Long id);
}
