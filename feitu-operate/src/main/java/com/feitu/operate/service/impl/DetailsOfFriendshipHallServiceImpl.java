package com.feitu.operate.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.operate.domain.DetailsOfFriendshipHall;
import com.feitu.operate.mapper.DetailsOfFriendshipHallMapper;
import com.feitu.operate.service.IDetailsOfFriendshipHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 实时数据Service业务层处理
 *
 * @author feitu
 * @date 2023-12-05
 */
@Service
public class DetailsOfFriendshipHallServiceImpl extends ServiceImpl<DetailsOfFriendshipHallMapper, DetailsOfFriendshipHall> implements IDetailsOfFriendshipHallService {
    @Autowired
    private DetailsOfFriendshipHallMapper detailsOfFriendshipHallMapper;

    /**
     * 查询实时数据
     *
     * @param id 实时数据主键
     * @return 实时数据
     */
    @Override
    public DetailsOfFriendshipHall selectDetailsOfFriendshipHallById(Long id) {
        return detailsOfFriendshipHallMapper.selectDetailsOfFriendshipHallById(id);
    }

    /**
     * 查询实时数据列表
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 实时数据
     */
    @Override
    public List<DetailsOfFriendshipHall> selectDetailsOfFriendshipHallList(DetailsOfFriendshipHall detailsOfFriendshipHall) {
        if(null!= SecurityUtils.getLoginUser().getUser().getGuildId()){
            detailsOfFriendshipHall.setFamilyId(SecurityUtils.getLoginUser().getUser().getGuildId());
        }
        return detailsOfFriendshipHallMapper.selectDetailsOfFriendshipHallList(detailsOfFriendshipHall);
    }

    /**
     * 新增实时数据
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 结果
     */
    @Override
    public int insertDetailsOfFriendshipHall(DetailsOfFriendshipHall detailsOfFriendshipHall) {
            return detailsOfFriendshipHallMapper.insertDetailsOfFriendshipHall(detailsOfFriendshipHall);
    }

    /**
     * 修改实时数据
     *
     * @param detailsOfFriendshipHall 实时数据
     * @return 结果
     */
    @Override
    public int updateDetailsOfFriendshipHall(DetailsOfFriendshipHall detailsOfFriendshipHall) {
        return detailsOfFriendshipHallMapper.updateDetailsOfFriendshipHall(detailsOfFriendshipHall);
    }

    /**
     * 批量删除实时数据
     *
     * @param ids 需要删除的实时数据主键
     * @return 结果
     */
    @Override
    public int deleteDetailsOfFriendshipHallByIds(Long[] ids) {
        return detailsOfFriendshipHallMapper.deleteDetailsOfFriendshipHallByIds(ids);
    }

    /**
     * 删除实时数据信息
     *
     * @param id 实时数据主键
     * @return 结果
     */
    @Override
    public int deleteDetailsOfFriendshipHallById(Long id) {
        return detailsOfFriendshipHallMapper.deleteDetailsOfFriendshipHallById(id);
    }
}
