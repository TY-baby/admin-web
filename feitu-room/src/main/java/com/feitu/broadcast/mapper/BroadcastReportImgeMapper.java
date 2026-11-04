package com.feitu.broadcast.mapper;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastReportImge;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;


/**
 * 房间举报图片管理Mapper接口
 * 
 * @author LJ
 * @date 2023-12-28
 */
public interface BroadcastReportImgeMapper extends BaseMapper<BroadcastReportImge>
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
     * 根据房间举报id查询
     *
     * @param reportId 房间举报图片管理
     * @return 房间举报图片管理集合
     */
    public List<BroadcastReportImge> findByReportId(@Param("reportId") Long reportId);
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
     * 删除房间举报图片管理
     * 
     * @param imgeId 房间举报图片管理主键
     * @return 结果
     */
    public int deleteBroadcastReportImgeByImgeId(Long imgeId);

    /**
     * 批量删除房间举报图片管理
     * 
     * @param imgeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBroadcastReportImgeByImgeIds(Long[] imgeIds);
}
