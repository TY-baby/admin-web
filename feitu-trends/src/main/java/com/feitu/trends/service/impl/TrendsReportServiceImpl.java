package com.feitu.trends.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.trends.domain.TrendsReport;
import com.feitu.trends.domain.dto.TrendsDTO;
import com.feitu.trends.mapper.TrendsReportMapper;
import com.feitu.trends.service.ITrendsReportService;
import com.feitu.trends.service.ITrendsTrendsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 举报动态Service业务层处理
 *
 * @author feitu
 * @date 2023-11-11
 */
@Service
public class TrendsReportServiceImpl extends ServiceImpl<TrendsReportMapper, TrendsReport> implements ITrendsReportService {
    @Autowired
    private TrendsReportMapper trendsReportMapper;

    @Autowired
    private ITrendsTrendsService trendsTrendsService;

    /**
     * 查询举报动态
     *
     * @param reportId 举报动态主键
     * @return 举报动态
     */
    @Override
    public TrendsReport selectTrendsReportByReportId(Long reportId) {
        return trendsReportMapper.selectTrendsReportByReportId(reportId);
    }

    /**
     * 查询举报动态列表
     *
     * @param trendsReport 举报动态
     * @return 举报动态
     */
    @Override
    public List<TrendsReport> selectTrendsReportList(TrendsReport trendsReport) {
        return trendsReportMapper.selectTrendsReportList(trendsReport);
    }
    @Override
    public List<TrendsReport> selectReportList(TrendsReport trendsReport) {
        return trendsReportMapper.selectReportList(trendsReport);
    }

    /**
     * 新增举报动态
     *
     * @param trendsReport 举报动态
     * @return 结果
     */
    @Override
    public int insertTrendsReport(TrendsReport trendsReport) {
        return trendsReportMapper.insertTrendsReport(trendsReport);
    }

    /**
     * 修改举报动态
     *
     * @param trendsReport 举报动态
     * @return 结果
     */
    @Override
    public int updateTrendsReport(TrendsReport trendsReport) {
        return trendsReportMapper.updateTrendsReport(trendsReport);
    }

    /**
     * 批量删除举报动态
     *
     * @param reportIds 需要删除的举报动态主键
     * @return 结果
     */
    @Override
    public int deleteTrendsReportByReportIds(Long[] reportIds) {
        return trendsReportMapper.deleteTrendsReportByReportIds(reportIds);
    }

    /**
     * 删除举报动态信息
     *
     * @param reportId 举报动态主键
     * @return 结果
     */
    @Override
    public int deleteTrendsReportByReportId(Long reportId) {
        return trendsReportMapper.deleteTrendsReportByReportId(reportId);
    }

    @Override
    @Transactional
    public int report(TrendsReport trendsReport) {
        MiaoYuAssert.isNotNull(trendsReport.getReportedUserId(), ResponseCode.RESPONSE_CODE_400);
        MiaoYuAssert.isNotBlank(trendsReport.getReportedContext(),ResponseCode.RESPONSE_CODE_400);
        MiaoYuAssert.isNotBlank(trendsReport.getReportImg(),ResponseCode.RESPONSE_CODE_400);
        trendsReport.setUserId(SecurityUtils.getUserId());
        trendsReport.setCreatedTime(new Date());
        trendsReport.setStatus(0);
        return trendsReportMapper.insertTrendsReport(trendsReport);
    }

    @Override
    @Transactional
    public int updateReport(TrendsReport trendsReport) {
        int temp = 0;
        // 更新举报表的状态(0=举报失败，1=举报成功)
        temp = trendsReportMapper.updateReport(trendsReport.getReportId(),trendsReport.getStatus());
        if(trendsReport.getStatus()==2){
            TrendsDTO trendsDTO = new TrendsDTO();
            trendsDTO.setTrendsId(trendsReport.getTrendsId());
            trendsDTO.setCommentId(trendsReport.getCommentId());
            trendsDTO.setReplieId(trendsReport.getReplyId());
            trendsDTO.setUserId(trendsReport.getReportedUserId());
            temp = trendsTrendsService.deleteTrends(trendsDTO);
        }else{
            TrendsDTO trendsDTO = new TrendsDTO();
            trendsDTO.setTrendsId(trendsReport.getTrendsId());
            trendsDTO.setCommentId(trendsReport.getCommentId());
            trendsDTO.setReplieId(trendsReport.getReplyId());
            trendsDTO.setUserId(trendsReport.getReportedUserId());
            temp = trendsTrendsService.restore(trendsDTO);
        }
        return temp;
    }
}
