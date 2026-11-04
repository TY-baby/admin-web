package com.feitu.broadcast.service.impl;

import java.util.List;
        import com.feitu.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastCareMapper;
import com.feitu.broadcast.domain.BroadcastCare;
import com.feitu.broadcast.service.IBroadcastCareService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 关注Service业务层处理
 *
 * @author LJ
 * @date 2023-10-14
 */
@Service
public class BroadcastCareServiceImpl extends ServiceImpl<BroadcastCareMapper, BroadcastCare> implements IBroadcastCareService {
    @Autowired
    private BroadcastCareMapper broadcastCareMapper;

    /**
     * 查询关注
     *
     * @param careId 关注主键
     * @return 关注
     */
    @Override
    public BroadcastCare selectBroadcastCareByCareId(Long careId) {
        return broadcastCareMapper.selectBroadcastCareByCareId(careId);
    }

    /**
     * 查询关注列表
     *
     * @param broadcastCare 关注
     * @return 关注
     */
    @Override
    public List<BroadcastCare> selectBroadcastCareList(BroadcastCare broadcastCare) {
        return broadcastCareMapper.selectBroadcastCareList(broadcastCare);
    }

    /**
     * 新增关注
     *
     * @param broadcastCare 关注
     * @return 结果
     */
    @Override
    public int insertBroadcastCare(BroadcastCare broadcastCare) {
                broadcastCare.setCreateTime(DateUtils.getNowDate());
            return broadcastCareMapper.insertBroadcastCare(broadcastCare);
    }

    /**
     * 修改关注
     *
     * @param broadcastCare 关注
     * @return 结果
     */
    @Override
    public int updateBroadcastCare(BroadcastCare broadcastCare) {
        return broadcastCareMapper.updateBroadcastCare(broadcastCare);
    }

    /**
     * 批量删除关注
     *
     * @param careIds 需要删除的关注主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCareByCareIds(Long[] careIds) {
        return broadcastCareMapper.deleteBroadcastCareByCareIds(careIds);
    }

    /**
     * 删除关注信息
     *
     * @param careId 关注主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastCareByCareId(Long careId) {
        return broadcastCareMapper.deleteBroadcastCareByCareId(careId);
    }
}
