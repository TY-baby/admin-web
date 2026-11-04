package com.feitu.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.constant.ReportReviewConstants;
import com.feitu.app.domain.FeituReportReview;
import com.feitu.app.domain.dto.FeituReportReviewDto;
import com.feitu.app.mapper.FeituReportReviewMapper;
import com.feitu.app.service.IFeituReportReviewService;
import com.feitu.app.utils.AppRefreshTokenUtils;
import com.feitu.common.constant.Constants;
import com.feitu.common.core.redis.RedisCache;
import com.feitu.common.exception.base.BaseException;
import com.feitu.common.utils.MessageUtils;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.StringUtils;
import com.feitu.system.domain.SysUserPunish;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.system.service.SysUserPunishService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 举报违规审核Service业务层处理
 *
 * @author feitu
 * Date 2023-10-17
 */
@Service
public class FeituReportReviewServiceImpl extends ServiceImpl<FeituReportReviewMapper, FeituReportReview>
        implements IFeituReportReviewService {

    @Autowired
    private SysUserInformationService sysUserInformationService;

    @Autowired
    private FeituSysUserAppService feituSysUserAppService;

    @Autowired
    private SysUserPunishService sysUserPunishService;

    @Autowired
    private RedisCache redisCache;

    /**
     * 查询举报违规审核
     *
     * @param id 举报违规审核主键
     * @return 举报违规审核
     */
    @Override
    public FeituReportReview selectFeituReportReviewById(Long id) {
        FeituReportReview feituReportReview = baseMapper.selectFeituReportReviewById(id);
        /*修改拼接字符串*/ //判断举报类型是否为bull
        if (!StringUtils.isEmpty(feituReportReview.getViolationTypes())) {
            String collect = String.join(",", feituReportReview.getViolationTypes());
            feituReportReview.setViolationType(collect);
        }
        return feituReportReview;
    }

    /**
     * 查询举报违规审核列表
     *
     * @param feituReportReview 举报违规审核
     * @return 举报违规审核
     */
    @Override
    public List<FeituReportReviewDto> selectFeituReportReviewList(FeituReportReview feituReportReview) {

        List<FeituReportReview> feituReportReviews = baseMapper.selectFeituReportReviewList(feituReportReview);

        /*使用stream流将FeituReportReview对象转化成feituReportReviewDto对象，并且将违规类型拼接*/
        return feituReportReviews.stream().map(f -> {
            FeituReportReviewDto feituReportReviewDto = new FeituReportReviewDto();

            //修改类型  ps:因为没有影响加入举报类型 判断举报类型是否为null
            if (!StringUtils.isEmpty(f.getViolationTypes())) {
                String collect = String.join(",", f.getViolationTypes());
                f.setViolationType(collect);
            }

            //修改对象类型
            BeanUtils.copyProperties(f, feituReportReviewDto, FeituReportReviewDto.class);
            return feituReportReviewDto;
        }).collect(Collectors.toList());
    }

    /**
     * 查询举报违规历史列表
     *
     * @param feituReportReview 举报违规审核历史
     * @return 举报违规审核历史集合
     */
    @Override
    public List<FeituReportReviewDto> selectFeituReviewHistoryList(FeituReportReview feituReportReview) {

        List<FeituReportReview> feituReportReviews = baseMapper.selectFeituReviewHistoryList(feituReportReview);

        /*使用stream流将FeituReportReview对象转化成feituReportReviewDto对象，并且将违规类型拼接*/
        return feituReportReviews.stream().map(f -> {
            FeituReportReviewDto feituReportReviewDto = new FeituReportReviewDto();
            //修改类型
            if (!StringUtils.isEmpty(f.getViolationTypes())) {
                String collect = String.join(",", f.getViolationTypes());
                f.setViolationType(collect);
            }
            //修改对象类型
            BeanUtils.copyProperties(f, feituReportReviewDto, FeituReportReviewDto.class);
            return feituReportReviewDto;
        }).collect(Collectors.toList());
    }

    /**
     * 新增举报违规审核
     *
     * @param feituReportReviewDto 举报违规审核
     * @return 结果
     */
    @Override
    public boolean insertFeituReportReview(FeituReportReviewDto feituReportReviewDto) {
        //举报信息的ai审核
//        if (!(boolean) BaiduAuditUtil.censor(Arrays.asList(feituReportReviewDto.getReportContent()),
//                Arrays.stream(reportIamgesUrls).collect(Collectors.toList())).get("success")) {
//            throw new BaseException("举报内容存在违规信息！");
//        }

        Long userId = SecurityUtils.getUserId(); //自己id
        Long reportedUserId = feituReportReviewDto.getReportedUserId(); //被举报人id
        String reviewKey = ReportReviewConstants.APP_REVIEW_KEY + userId;
        feituReportReviewDto.setUserId(userId);

        //判断是否已经有存在未处理的举报信息
        if (reportedUserId.equals(redisCache.getCacheObject(reviewKey))) {
            return true;
        }

        //举报自己判断
        if (reportedUserId.equals(userId)) {
            throw new BaseException(MessageUtils.message("app.user.picture.oneself"));
        }

        //判断举报用户是否真实
        if (ObjectUtils.isEmpty(sysUserInformationService.getById(reportedUserId))) {
            throw new BaseException(MessageUtils.message("app.user.not.exists"));
        }

        //取出审核图片
        String[] reportIamgesUrls = feituReportReviewDto.getReportIamgesUrls();
        //举报图片处理
        String reportIamgesUrl = null;
        if (ObjectUtils.isEmpty(reportIamgesUrls)) {
            log.warn("没有举报图片数据");
//                throw new BaseException(MessageUtils.message("app.picture.not.exists"));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            for (String i : reportIamgesUrls) {
                stringBuilder.append(i).append(",");
            }
            reportIamgesUrl = stringBuilder.substring(0, stringBuilder.length() - 1);
        }

        //对象拷贝feituReportReviewDto拷贝为feituReportReview对象
        FeituReportReview feituReportReview = new FeituReportReview();
        BeanUtils.copyProperties(feituReportReviewDto, feituReportReview, FeituReportReview.class);
        //添加图片字符串地址
        feituReportReview.setReportIamgesUrl(reportIamgesUrl);

        if (baseMapper.insertFeituReportReview(feituReportReview) > 0) {
            //保存 限时 举报信息
            redisCache.setCacheObject(reviewKey, reportedUserId, 24, TimeUnit.HOURS);
            return true;
        }
        return false;
    }

    @Autowired
    private AppRefreshTokenUtils appRefreshTokenUtils;

    /**
     * 修改举报违规审核
     *
     * @param feituReportReview 举报违规审核
     * @return 结果
     */
    @Override
    public int updateFeituReportReview(FeituReportReview feituReportReview) {
        //审核修改
        FeituReportReview reportReview = new FeituReportReview();
        reportReview.setId(feituReportReview.getId());
        //处理的结果
        String processingResults = feituReportReview.getProcessingResults();

        switch (feituReportReview.getStatus()) {
            case "0": //未审核状态
                reportReview.setStatus(Constants.FAIL); // 1初审状态
                reportReview.setProcessingResults(processingResults);
                break;
            case "1": //初次审核状态
                reportReview.setProcessingResults(processingResults);
                break;
            case "2": //申诉状态
                reportReview.setStatus("3"); //设置申诉状态
                reportReview.setAppealResults(processingResults);
                break;
            case "3": //审核完成状态
                reportReview.setAppealResults(processingResults);
                break;
            default:
                throw new BaseException("审核失败！");
        }

        //TODO:用户违规发送通知未做
        //惩罚三天封禁
        Long reportedUserId = feituReportReview.getReportedUserId();
        if (Constants.FAIL.equals(processingResults)) {
            System.out.println(reportedUserId + "用户违规");

            //惩罚对象插入
//            SysUserPunish sysUserPunish = new SysUserPunish();
//            sysUserPunish.setUserId(reportedUserId);
//            sysUserPunish.setPunishTypeId(2L);
//            Calendar calendar = Calendar.getInstance();
//            calendar.setTime(new Date());
//            calendar.add(Calendar.HOUR,72);
//            sysUserPunish.setEndTime(calendar.getTime());
//            sysUserPunish.setReason(feituReportReview.getViolationType());
//            sysUserPunishService.insertPunish(sysUserPunish);

            // TODO: 审核后 惩罚 添加redis举报参数
//            redisCache.setCacheObject(Constants.REPORTED + reportedUserId,
//                    String.valueOf(feituReportReview.getViolationTypes()), 3, TimeUnit.DAYS);

            // 修改用户异常状态
//            feituSysUserAppService.updateUserStatus(reportedUserId, processingResults);
        }
        appRefreshTokenUtils.refreshToken(reportedUserId);

        return baseMapper.updateFeituReportReview(reportReview);
    }

    /**
     * 批量删除举报违规审核
     *
     * @param ids 需要删除的举报违规审核主键
     * @return 操作成功 > 1
     */
    @Override
    public int deleteFeituReportReviewByIds(Long[] ids) {
        return baseMapper.deleteFeituReportReviewByIds(ids);
    }

    /**
     * 删除举报违规审核信息
     *
     * @param id 举报违规审核主键
     * @return 操作成功 > 1
     */
    @Override
    public int deleteFeituReportReviewById(Long id) {
        return baseMapper.deleteFeituReportReviewById(id);
    }

    /**
     * 举报申诉
     *
     * @return true:申诉成功，false：申诉失败
     */
    @Override
    public boolean appealReportReview(Long id) {
        FeituReportReview feituReportReview = baseMapper.selectFeituReportReviewById(id);
        if ("3".equals(feituReportReview.getStatus())) {
            return false;
        } else {
            return baseMapper.appealReportReview(id);
        }
    }
}
