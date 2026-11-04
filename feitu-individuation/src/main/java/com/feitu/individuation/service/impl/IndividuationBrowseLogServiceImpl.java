package com.feitu.individuation.service.impl;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.DateUtils;
import com.feitu.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.individuation.mapper.IndividuationBrowseLogMapper;
import com.feitu.individuation.domain.IndividuationBrowseLog;
import com.feitu.individuation.service.IIndividuationBrowseLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import static com.feitu.common.constant.NumberConstant.ONE;
import static com.feitu.individuation.constant.BaseConstans.L_3600;

/**
 * 浏览痕迹记录Service业务层处理
 *
 * @author feitu
 * @date 2024-01-08
 */
@Service
public class IndividuationBrowseLogServiceImpl extends ServiceImpl<IndividuationBrowseLogMapper, IndividuationBrowseLog> implements IIndividuationBrowseLogService {
    @Autowired
    private IndividuationBrowseLogMapper individuationBrowseLogMapper;

    /**
     * 查询浏览痕迹记录
     *
     * @param browseId 浏览痕迹记录主键
     * @return 浏览痕迹记录
     */
    @Override
    public IndividuationBrowseLog selectIndividuationBrowseLogByBrowseId(Long browseId) {
        return individuationBrowseLogMapper.selectIndividuationBrowseLogByBrowseId(browseId);
    }

    /**
     * 查询浏览痕迹记录列表
     *
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 浏览痕迹记录
     */
    @Override
    public List<IndividuationBrowseLog> selectIndividuationBrowseLogList(IndividuationBrowseLog individuationBrowseLog) {
        return individuationBrowseLogMapper.selectIndividuationBrowseLogList(individuationBrowseLog);
    }

    /**
     * 新增浏览痕迹记录
     *
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 结果
     */
    @Override
    public int insertIndividuationBrowseLog(IndividuationBrowseLog individuationBrowseLog) {

//        IndividuationBrowseLog ib = individuationBrowseLogMapper.selectOne(
//                new LambdaQueryWrapper<IndividuationBrowseLog>()
//                        .eq(IndividuationBrowseLog::getUserPassive, individuationBrowseLog.getUserPassive())
//                        .eq(IndividuationBrowseLog::getUserActive, individuationBrowseLog.getUserActive())
//                        .orderByDesc(IndividuationBrowseLog::getCreateTime)
//                        .last("limit 1")
//        );
        //一小时内重复访问去重
//        if (Objects.nonNull(ib) && ChronoUnit.SECONDS.between(ib.getCreateTime(), LocalDateTime.now())<=L_3600) return ONE;
        if (!SecurityUtils.getUserId().equals(individuationBrowseLog.getPassiveAvatar())) {
            individuationBrowseLog.setCreateTime(LocalDateTime.now());
            individuationBrowseLogMapper.insertIndividuationBrowseLog(individuationBrowseLog);
        }
        return 1;
    }

    /**
     * 修改浏览痕迹记录
     *
     * @param individuationBrowseLog 浏览痕迹记录
     * @return 结果
     */
    @Override
    public int updateIndividuationBrowseLog(IndividuationBrowseLog individuationBrowseLog) {
        return individuationBrowseLogMapper.updateIndividuationBrowseLog(individuationBrowseLog);
    }

    /**
     * 批量删除浏览痕迹记录
     *
     * @param browseIds 需要删除的浏览痕迹记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationBrowseLogByBrowseIds(Long[] browseIds) {
        return individuationBrowseLogMapper.deleteIndividuationBrowseLogByBrowseIds(browseIds);
    }

    /**
     * 删除浏览痕迹记录信息
     *
     * @param browseId 浏览痕迹记录主键
     * @return 结果
     */
    @Override
    public int deleteIndividuationBrowseLogByBrowseId(Long browseId) {
        return individuationBrowseLogMapper.deleteIndividuationBrowseLogByBrowseId(browseId);
    }

    /**
     * 查看访问记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    public List<IndividuationBrowseLog> getActive(Long userId) {
        return individuationBrowseLogMapper.getActive(userId);
    }

    /**
     * 查看访客记录(结合user_vip表排除vip且开启无痕浏览的用户)
     */
    public List<IndividuationBrowseLog> getPassive(Long userId) {
        return individuationBrowseLogMapper.getPassive(userId);
    }
}
