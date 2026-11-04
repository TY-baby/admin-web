package com.feitu.broadcast.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastReportImgeMapper;
import com.feitu.broadcast.domain.BroadcastReportImge;
import com.feitu.broadcast.service.IBroadcastReportImgeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 房间举报图片管理Service业务层处理
 *
 * @author LJ
 * @date 2023-12-28
 */
@Service
public class BroadcastReportImgeServiceImpl extends ServiceImpl<BroadcastReportImgeMapper, BroadcastReportImge> implements IBroadcastReportImgeService {
    @Autowired
    private BroadcastReportImgeMapper broadcastReportImgeMapper;

    /**
     * 查询房间举报图片管理
     *
     * @param imgeId 房间举报图片管理主键
     * @return 房间举报图片管理
     */
    @Override
    public BroadcastReportImge selectBroadcastReportImgeByImgeId(Long imgeId) {
        return broadcastReportImgeMapper.selectBroadcastReportImgeByImgeId(imgeId);
    }

    /**
     * 查询房间举报图片管理列表
     *
     * @param broadcastReportImge 房间举报图片管理
     * @return 房间举报图片管理
     */
    @Override
    public List<BroadcastReportImge> selectBroadcastReportImgeList(BroadcastReportImge broadcastReportImge) {
        return broadcastReportImgeMapper.selectBroadcastReportImgeList(broadcastReportImge);
    }

    /**
     * 新增房间举报图片管理
     *
     * @param broadcastReportImge 房间举报图片管理
     * @return 结果
     */
    @Override
    public int insertBroadcastReportImge(BroadcastReportImge broadcastReportImge) {
            return broadcastReportImgeMapper.insertBroadcastReportImge(broadcastReportImge);
    }
    /**
     * 批量新增
     *
     * @param list 房间举报图片管理
     * @return 结果
     */
    public int insertImge(List<BroadcastReportImge> list){
        return broadcastReportImgeMapper.insertImge(list);
    }
    /**
     * 修改房间举报图片管理
     *
     * @param broadcastReportImge 房间举报图片管理
     * @return 结果
     */
    @Override
    public int updateBroadcastReportImge(BroadcastReportImge broadcastReportImge) {
        return broadcastReportImgeMapper.updateBroadcastReportImge(broadcastReportImge);
    }

    /**
     * 批量删除房间举报图片管理
     *
     * @param imgeIds 需要删除的房间举报图片管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastReportImgeByImgeIds(Long[] imgeIds) {
        return broadcastReportImgeMapper.deleteBroadcastReportImgeByImgeIds(imgeIds);
    }

    /**
     * 删除房间举报图片管理信息
     *
     * @param imgeId 房间举报图片管理主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastReportImgeByImgeId(Long imgeId) {
        return broadcastReportImgeMapper.deleteBroadcastReportImgeByImgeId(imgeId);
    }
}
