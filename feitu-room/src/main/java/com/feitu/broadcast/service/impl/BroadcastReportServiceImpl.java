package com.feitu.broadcast.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.broadcast.domain.BroadcastDebutLog;
import com.feitu.broadcast.domain.BroadcastRoom;
import com.feitu.broadcast.domain.dto.BroadcastReportDto;
import com.feitu.broadcast.service.IBroadcastDebutLogService;
import com.feitu.broadcast.service.IBroadcastReportImgeService;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.broadcast.mapper.BroadcastReportMapper;
import com.feitu.broadcast.domain.BroadcastReport;
import com.feitu.broadcast.service.IBroadcastReportService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;

import static com.feitu.common.constant.NumberConstant.*;

/**
 * 房间举报Service业务层处理
 *
 * @author LJ
 * @date 2023-12-28
 */
@Service
public class BroadcastReportServiceImpl extends ServiceImpl<BroadcastReportMapper, BroadcastReport> implements IBroadcastReportService {
    @Autowired
    private BroadcastReportMapper broadcastReportMapper;
    @Autowired
    private IBroadcastReportImgeService broadcastReportImgeService;
    @Autowired
    private IBroadcastDebutLogService broadcastDebutLog;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;

    /**
     * 查询房间举报
     *
     * @param reportId 房间举报主键
     * @return 房间举报
     */
    @Override
    public BroadcastReport selectBroadcastReportByReportId(Long reportId) {
        return broadcastReportMapper.selectBroadcastReportByReportId(reportId);
    }

    /**
     * 查询房间举报列表
     *
     * @param broadcastReport 房间举报
     * @return 房间举报
     */
    @Override
    public List<BroadcastReport> selectBroadcastReportList(BroadcastReport broadcastReport) {
        return broadcastReportMapper.selectBroadcastReportList(broadcastReport);
    }

    /**
     * 新增房间举报
     *
     * @param broadcastReport 房间举报
     * @return 结果
     */
    @Override
    public int insertBroadcastReport(BroadcastReport broadcastReport) {
        return broadcastReportMapper.insertBroadcastReport(broadcastReport);
    }

    /**
     * 修改房间举报
     *
     * @param broadcastReport 房间举报
     * @return 结果
     */
    @Override
    public int updateBroadcastReport(BroadcastReport broadcastReport) {
        return broadcastReportMapper.updateBroadcastReport(broadcastReport);
    }

    /**
     * 批量删除房间举报
     *
     * @param reportIds 需要删除的房间举报主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastReportByReportIds(Long[] reportIds) {
        return broadcastReportMapper.deleteBroadcastReportByReportIds(reportIds);
    }

    /**
     * 删除房间举报信息
     *
     * @param reportId 房间举报主键
     * @return 结果
     */
    @Override
    public int deleteBroadcastReportByReportId(Long reportId) {
        return broadcastReportMapper.deleteBroadcastReportByReportId(reportId);
    }

    /**
     * 新增房间举报
     */
    @Transactional
    public int add(BroadcastReportDto broadcastReport) {
        BroadcastReport br = MyBeanUtils.entityListToVO(broadcastReport, BroadcastReport.class);
        int a = ZERO;
        //添加举报内容
        a=broadcastReportMapper.insert(br);
        if (broadcastReport.getImges() != null && broadcastReport.getImges().size() != 0) {
            broadcastReport.getImges().stream().forEach(l -> {
                l.setReportId(br.getReportId());
            });
            //添加举报图片
            a = broadcastReportImgeService.insertImge(broadcastReport.getImges());
        }
        return a;
    }

    /**
     * 处理房间举报
     */
    @Transactional
    public int handleReport(BroadcastReport broadcastReport) {
        //判断处理结果是否为1
        if (ONE_STRING.equals(broadcastReport.getHandleStatus())) {
            //判断房间是否在直播
            BroadcastDebutLog byRoomId = broadcastDebutLog.findByRoomId(broadcastReport.getRoomId());
            if (byRoomId != null) {
                //关闭房间
                broadcastDebutLog.updateEndTime(byRoomId);
            }
            //修改房间使用状态
            BroadcastRoom broadcastRoom = new BroadcastRoom();
            broadcastRoom.setRoomId(broadcastReport.getRoomId());
            broadcastRoom.setRoomStatus(ONE_STRING);
            broadcastRoomService.updateBroadcastRoom(broadcastRoom);
            broadcastReport.setReportId(null);
           return broadcastReportMapper.update(broadcastReport,
                    new LambdaQueryWrapper<BroadcastReport>()
                            .eq(BroadcastReport::getRoomId,broadcastReport.getRoomId())
                            .eq(BroadcastReport::getHandleStatus, ZERO_STRING));
        }
        //修改举报信息
        return broadcastReportMapper.updateById(broadcastReport);
    }

}
