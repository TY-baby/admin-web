package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastReportImge;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 房间举报图片管理Service接口
 * 
 * @author LJ
 * @date 2023-12-28
 */
public interface IBroadcastReportImgeService extends IService<BroadcastReportImge>
{
    /**
     * 查询房间举报图片管理
     * 
     * @param imgeId 房间举报图片管理主键
     * @return 房间举报图片管理
     */
    public BroadcastReportImge selectBroadcastReportImgeByImgeId(Long imgeId);

    /**
     * 查询房间举报图片管理列表
     * 
     * @param broadcastReportImge 房间举报图片管理
     * @return 房间举报图片管理集合
     */
    public List<BroadcastReportImge> selectBroadcastReportImgeList(BroadcastReportImge broadcastReportImge);

    /**
     * 新增房间举报图片管理
     * 
     * @param broadcastReportImge 房间举报图片管理
     * @return 结果
     */
    public int insertBroadcastReportImge(BroadcastReportImge broadcastReportImge);
    /**
     * 批量新增
     *
     * @param list 房间举报图片管理
     * @return 结果
     */
    public int insertImge(List<BroadcastReportImge> list);
    /**
     * 修改房间举报图片管理
     * 
     * @param broadcastReportImge 房间举报图片管理
     * @return 结果
     */
    public int updateBroadcastReportImge(BroadcastReportImge broadcastReportImge);

    /**
     * 批量删除房间举报图片管理
     * 
     * @param imgeIds 需要删除的房间举报图片管理主键集合
     * @return 结果
     */
    public int deleteBroadcastReportImgeByImgeIds(Long[] imgeIds);

    /**
     * 删除房间举报图片管理信息
     * 
     * @param imgeId 房间举报图片管理主键
     * @return 结果
     */
    public int deleteBroadcastReportImgeByImgeId(Long imgeId);
}
