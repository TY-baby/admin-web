package com.feitu.trends.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.feitu.app.app.service.impl.FeituFriendServiceImpl;
import com.feitu.common.constant.BaseConstans;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.domain.entity.SysUserInformation;
import com.feitu.common.exception.BusinessException;
import com.feitu.common.utils.BaiduAuditUtil;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.SnowFlakeUtil;
import com.feitu.common.utils.StringUtils;
import com.feitu.common.exception.MiaoYuAssert;
import com.feitu.common.exception.ResponseCode;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.trends.domain.*;
import com.feitu.trends.domain.dto.LikeDTO;
import com.feitu.trends.domain.dto.ReportDTO;
import com.feitu.trends.domain.dto.TrendsDTO;
import com.feitu.trends.mapper.*;
import com.feitu.trends.service.ITrendsLikeService;
import com.feitu.trends.service.ITrendsTrendsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 动态Service业务层处理
 *
 * @author feitu
 * @date 2023-10-25
 */
@Service
public class TrendsTrendsServiceImpl extends ServiceImpl<TrendsTrendsMapper, TrendsTrends> implements ITrendsTrendsService {
    @Autowired
    private TrendsTrendsMapper trendsTrendsMapper;

    @Autowired
    private TrendsMediaMapper trendsMediaMapper;

    @Autowired
    private TrendsCommentMapper trendsCommentMapper;

    @Autowired
    private TrendsRepliesMapper trendsRepliesMapper;

    @Autowired
    private TrendsLikeMapper trendsLikeMapper;

    @Autowired
    private ITrendsLikeService trendsLikeService;
    @Autowired
    private FeituFriendServiceImpl feituFriendService;
    @Autowired
    private SysUserInformationService sysUserInformationService;


    /**
     * 查询动态
     *
     * @param trendsId 动态主键
     * @return 动态
     */
    @Override
    public TrendsTrends selectTrendsTrendsByTrendsId(Long trendsId) {
        return trendsTrendsMapper.selectTrendsTrendsByTrendsId(trendsId);
    }

    /**
     * 查询动态列表
     *
     * @param trendsTrends 动态
     * @return 动态
     */
    @Override
    public List<TrendsTrends> selectTrendsTrendsList(TrendsTrends trendsTrends) {
        System.out.println(trendsTrends);
        List<TrendsTrends> trends = trendsTrendsMapper.selectTrendsTrendsList(trendsTrends);
        trends.stream().forEach(t -> {
            List<TrendsMedia> trendsMedia = trendsMediaMapper.selectTrendsMediaList(t.getTrendsId());
            t.setMedias(trendsMedia);
        });
        return trends;
    }

    /**
     * 新增动态
     *
     * @param trendsTrends 动态
     * @return 结果
     */
    @Override
    public int insertTrendsTrends(TrendsTrends trendsTrends) {
        return trendsTrendsMapper.insertTrendsTrends(trendsTrends);
    }

    /**
     * 修改动态
     *
     * @param trendsTrends 动态
     * @return 结果
     */
    @Override
    public int updateTrendsTrends(TrendsTrends trendsTrends) {
        System.out.println(trendsTrends);
        return trendsTrendsMapper.updateTrendsTrends(trendsTrends);
    }

    /**
     * 批量删除动态
     *
     * @param trendsIds 需要删除的动态主键
     * @return 结果
     */
    @Override
    public int deleteTrendsTrendsByTrendsIds(Long[] trendsIds) {
        return trendsTrendsMapper.deleteTrendsTrendsByTrendsIds(trendsIds);
    }

    /**
     * 删除动态信息
     *
     * @param trendsId 动态主键
     * @return 结果
     */
    @Override
    public int deleteTrendsTrendsByTrendsId(Long trendsId) {
        return trendsTrendsMapper.deleteTrendsTrendsByTrendsId(trendsId);
    }

    /**
     * 发布动态
     *
     * @param trendsDTO
     * @return
     */
    @Override
    @Transactional
    public HashMap<String, Object> release(TrendsDTO trendsDTO) {
        HashMap<String, Object> hashMap = new HashMap<>();
        SysUserInformation sysUserInformation = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation();
        String avatar = sysUserInformation.getAvatar();
        String nickName = sysUserInformation.getNickName();
//        if (StringUtils.isEmpty(trendsDTO.getContent())) {

//        String avatar = SecurityUtils.getLoginUser().getSysUserApp().getSysUserInformation().getAvatar();
        // 获取用户信息
        Long userId = SecurityUtils.getUserId();
        if (Objects.isNull(userId)) {
            MiaoYuAssert.isNotNull(userId, ResponseCode.RESPONSE_CODE_40031);
        }
        List<Long> longs = new ArrayList<>();
        // 用户动态存入
        TrendsTrends trendsTrends = new TrendsTrends();
        trendsTrends.setUserId(userId);
        trendsTrends.setContent(trendsDTO.getContent());
        trendsTrends.setMediaType(BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG);
        trendsTrends.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_NO);
        Date date = new Date();
        trendsTrends.setCreatedTime(date);
        trendsTrendsMapper.insertTrendsTrends(trendsTrends);
        List<TrendsMedia> listMedia = new ArrayList<>();
        // 将媒体文件存入媒体表做备份
        if (trendsDTO.getList().size() > 0) {
            for (int i = 0; i < trendsDTO.getList().size(); i++) {
                Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
                longs.add(snowFlakeId);
                List<ImagePath> list = trendsDTO.getList();
                TrendsMedia trendsMedia = new TrendsMedia(snowFlakeId, list.get(i).getValue(), BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG, userId);
                trendsMediaMapper.insertMedia(trendsMedia);
                listMedia.add(trendsMedia);
            }
            // 存入中间表
            trendsTrendsMapper.insertTrendsMid(new TrendsMediaMid(trendsTrends.getTrendsId(), longs, BaseConstans.BaseTrends.TRENDS_TRENDS));
        }
        // 做百度数据审核，审核文本和媒体文件 , 返回状态
        HashMap<String, Object> util = util(trendsDTO);
        if ((int) util.get("status") == BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS) {
            trendsTrends.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
            trendsTrends.setCreatedTime(null);
            trendsTrends.setUpdatedTime(date);
            trendsTrends.setIsDelete(BaseConstans.BaseTrends.TRENDS_NO_DELETE);
            trendsTrends.setMedias(listMedia);
            trendsTrends.setLikeCount(BaseConstans.BaseTrends.TRENDS_LIKE_COUNT);
            trendsTrends.setCurrentLikeStatus(BaseConstans.BaseTrends.TRENDS_NO_LIKE);
//                trendsTrends.set
            trendsTrends.setCommentCount(BaseConstans.BaseTrends.TRENDS_LIKE_COUNT);
            trendsTrends.setPageviews(BaseConstans.BaseTrends.TRENDS_NO_LIKE);
            trendsTrends.setAvatar(avatar);
            trendsTrends.setNickName(nickName);
            trendsTrendsMapper.updateTrendsTrends(trendsTrends);
            trendsTrendsMapper.insertLog(userId, (String) util.get("message"));
            hashMap.put("message", "审核通过");
            hashMap.put("trends", trendsTrends);
        } else {
            trendsTrends.setIsDelete(BaseConstans.BaseTrends.TRENDS_IS_DELETE);
            trendsTrendsMapper.updateTrendsTrends(trendsTrends);
            String str =(String) util.get("message");
            hashMap.put("message", "审核不通过,内容包含:" + str);
            throw new BusinessException(500,"审核不通过,内容包含:" + str);
        }

        return hashMap;
    }

    /**
     * 动态查询
     *
     * @param trendsDTO
     * @return
     */

    @Override
    public Map<String, Object> trendsSelect(TrendsDTO trendsDTO) {
        HashMap<String, Object> map = new HashMap<>();
        if (trendsDTO.getPageSizes() > 30 && trendsDTO.getPageNums() > 0 && trendsDTO.getPageNums() < 30) {
            MiaoYuAssert.isZero(BaseConstans.CONSTANT_ZERO, ResponseCode.RESPONSE_CODE_400);
        }
        Long userId = SecurityUtils.getUserId();
        trendsDTO.setPageNums((trendsDTO.getPageNums() - 1) * trendsDTO.getPageSizes());
        if (trendsDTO.getFinder() == 1) {
            // 根据当前用户查询关注列表
            List<Long> othersByUserId = feituFriendService.getOthersByUserId(userId);
            trendsDTO.setUserIds(othersByUserId);
        }
        //查询total
        int total = trendsTrendsMapper.selectAllNum(trendsDTO.getUserIds());
        List<TrendsTrends> trendsTrends = trendsTrendsMapper.selectTrendsList(trendsDTO);
        trendsTrends = trendsTrends.stream().map(l -> {
            List<TrendsMedia> trendsMedia = trendsMediaMapper.selectTrendsMediaList(l.getTrendsId());
            // 判断当前用户是否点过赞
            trendsDTO.setUserId(userId);
            trendsDTO.setTrendsId(l.getTrendsId());
            l.setCurrentLikeStatus(isLike(trendsDTO));
            l.setMedias(trendsMedia);
            int information = feituFriendService.information(userId, l.getUserId());
            SysUserInformation informationAXNByID = sysUserInformationService.getInformationAXNByID(l.getUserId());
            l.setBirthdayTime(informationAXNByID.getBirthdayTime());
            l.setSex(informationAXNByID.getSex());
            l.setCareType(information);
            return l;
        }).collect(Collectors.toList());
        map.put("rows", trendsTrends);
        map.put("total", total);
        return map;
    }

    /**
     * 评论列表
     *
     * @param commentDTO
     * @return
     */
    @Override
    public Map<String, Object> trendsCommentSelect(TrendsDTO commentDTO) {
        Map<String, Object> map = new HashMap<String, Object>();
        if (commentDTO.getPageSizes() > 30) {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        Long userId = SecurityUtils.getUserId();
        commentDTO.setUserId(userId);
        // 浏览量+1
        trendsTrendsMapper.updatePageviews(commentDTO.getTrendsId());
        // 查询出对应的动态
        TrendsTrends trendsTrends = trendsTrendsMapper.selectTrendsTrendsByTrendsId(commentDTO.getTrendsId());
        commentDTO.setUserId(SecurityUtils.getUserId());
        trendsTrends.setCurrentLikeStatus(isLike(commentDTO));

        List<TrendsMedia> trendsMedia = trendsMediaMapper.selectTrendsMediaList(trendsTrends.getTrendsId());
        trendsTrends.setMedias(trendsMedia);
        // 查询评论的total
        int total = trendsCommentMapper.selectTotal(commentDTO.getTrendsId());

        // 根据动态id查询评论
        List<TrendsComment> trendsComments = trendsCommentMapper
                .selectComment(commentDTO.getTrendsId(), (commentDTO.getPageNums() - 1) * commentDTO.getPageSizes(), commentDTO.getPageSizes());//(pageNumber - 1) * pageSize
        // 预显示2条回复
        List<TrendsComment> collect = trendsComments.stream().map(t -> {
            // 判断当前用户是否点过赞
            commentDTO.setCommentId(t.getCommentId());
            commentDTO.setTrendsId(null);
            t.setCurrentLikeStatus(isLike(commentDTO));
            List<TrendsReplies> threeReplies = trendsRepliesMapper.findThreeReplies(t.getCommentId());
            commentDTO.setCommentId(null);
            threeReplies = threeReplies.stream().map(r -> {
                commentDTO.setReplieId(r.getReplieId());
                r.setCurrentLikeStatus(isLike(commentDTO));
                return r;
            }).collect(Collectors.toList());
            t.setReplies(threeReplies);
            return t;
        }).collect(Collectors.toList());
        if (collect.size() > 0) {
            trendsTrends.setTrendsCommentList(collect);
        }
        map.put("rows", trendsTrends);
        map.put("total", total);
        return map;
    }

    @Override
    @Transactional
    public int trendsTrendsLike(LikeDTO likeDTO) {
        Long userId = SecurityUtils.getUserId();
        likeDTO.setUserId(userId);
        LikeDTO dto = trendsLikeMapper.findByUser(likeDTO);
        int temp = 0;
        if (likeDTO.getLike() == BaseConstans.BaseTrends.TRENDS_LIKE && Objects.isNull(dto)) {
            temp = likeNumber(likeDTO);
            trendsLikeMapper.insertLike(likeDTO);
        } else if (Objects.nonNull(dto)) {
            temp = likeNumber(likeDTO);
            if (dto.getStatus() == likeDTO.getLike()) {
                MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
            }
            trendsLikeMapper.updateLike(likeDTO);
        } else {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        return temp;
    }

    /**
     * 获取回复详情
     *
     * @param trendsDTO
     * @return
     */
    @Override
    public Map<String, Object> repliesInfo(TrendsDTO trendsDTO) {
        if (trendsDTO.getPageSizes() > 30) {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        Map<String, Object> map = new HashMap<>();
        trendsDTO.setUserId(SecurityUtils.getUserId());
        trendsDTO.setTrendsId(null);
        trendsDTO.setReplieId(null);
        TrendsComment trendsComment = trendsCommentMapper.findById(trendsDTO.getCommentId());
        trendsComment.setCurrentLikeStatus(isLike(trendsDTO));
        // 查询回复total
        int total = trendsRepliesMapper.selectTotal(trendsDTO.getCommentId());
        List<TrendsReplies> replies = trendsRepliesMapper.findThreeRepliesAll(trendsDTO.getCommentId(), (trendsDTO.getPageNums() - 1) * trendsDTO.getPageSizes(), trendsDTO.getPageSizes());
        replies = replies.stream().map(r -> {
            // 判断当前用户是否点过赞
            trendsDTO.setCommentId(null);
            trendsDTO.setReplieId(r.getReplieId());
            r.setCurrentLikeStatus(isLike(trendsDTO));
            return r;
        }).collect(Collectors.toList());
        trendsComment.setReplies(replies);
        map.put("rows", trendsComment);
        map.put("total", total);
        return map;
    }

    /**
     * 发布评论
     *
     * @param trendsDTO
     * @return
     */

    @Override
    @Transactional
    public Map<String, Object> comment(TrendsDTO trendsDTO) {
        HashMap<String, Object> hashMap = new HashMap<>();
        // 没有内容和媒体不允许发布
        // trendsDTO.getList().size() == BaseConstans.BaseTrends.TRENDS_TRENDS_MEDIA_LIST &&
        if (StringUtils.isEmpty(trendsDTO.getContent())) {
            MiaoYuAssert.isNotNull(null, ResponseCode.RESPONSE_CODE_40031);
        } else {
            // 获取用户信息
            Long userId = SecurityUtils.getUserId();
            List<Long> longs = new ArrayList<>();
            // 用户评论存入
            TrendsComment trendsComment = new TrendsComment();
            trendsComment.setTrendsId(trendsDTO.getTrendsId());
            trendsComment.setContent(trendsDTO.getContent());
            Date date = new Date();
            trendsComment.setCreatedTime(date);
            trendsComment.setUserId(userId);
            trendsComment.setMediaType(BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG);
            trendsComment.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_NO);
            trendsCommentMapper.insertTrendsComment(trendsComment);
            // 将媒体文件存入媒体表做备份
            if (!ObjectUtils.isEmpty(trendsDTO.getList())) {
                for (int i = 0; i < trendsDTO.getList().size(); i++) {
                    Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
                    longs.add(snowFlakeId);
                    trendsMediaMapper.insertMedia(new TrendsMedia(snowFlakeId, trendsDTO.getList().get(i).getValue(), BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG, userId));
                }
                // 存入中间表
                trendsTrendsMapper.insertTrendsMid(new TrendsMediaMid(trendsComment.getTrendsId(), longs, BaseConstans.BaseTrends.TRENDS_COMMENT));
            }

            // 做百度数据审核，审核文本和媒体文件 , 返回状态
            HashMap<String, Object> util = util(trendsDTO);
            if ((int) util.get("status") == BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS) {
                trendsComment.setCommentId(trendsComment.getCommentId());
                trendsComment.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
                trendsComment.setCreatedTime(null);
                trendsComment.setUpdatedTime(date);
                trendsComment.setIsDelete(BaseConstans.BaseTrends.TRENDS_NO_DELETE);
                trendsCommentMapper.updateTrendsComment(trendsComment);
                trendsTrendsMapper.insertLog(userId, (String) util.get("message"));
                hashMap.put("message", "审核通过");
                hashMap.put("comment", trendsComment);
                // 动态评论数+1

                trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_ADD);
            } else {
                trendsComment.setIsDelete(BaseConstans.BaseTrends.TRENDS_IS_DELETE);
                trendsCommentMapper.updateTrendsComment(trendsComment);
                String str =(String) util.get("message");
                hashMap.put("message", "审核不通过,内容包含:" + str);
                throw new BusinessException(500,"审核不通过,内容包含:" + str);
            }

        }
        return hashMap;
    }

    @Override
    public Map<String, Object> releaseReply(TrendsDTO trendsDTO) {
        HashMap<String, Object> hashMap = new HashMap<>();
        // 没有内容和媒体不允许发布
        if (StringUtils.isEmpty(trendsDTO.getContent())) {
            MiaoYuAssert.isNotNull(null, ResponseCode.RESPONSE_CODE_40031);
        } else {
            // 获取用户信息
            Long userId = SecurityUtils.getUserId();
            List<Long> longs = new ArrayList<>();
            // 用户回复存入
            TrendsReplies trendsReplies = new TrendsReplies();
            trendsReplies.setReplyText(trendsDTO.getContent());
            trendsReplies.setRelpyUserId(userId);
            trendsReplies.setUserId(trendsDTO.getUserId());
            trendsReplies.setCommentId(trendsDTO.getCommentId());
            Date date = new Date();
            trendsReplies.setCreatedTime(date);
            trendsReplies.setMediaType(BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG);
            trendsReplies.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_NO);
            trendsRepliesMapper.insertTrendsReplies(trendsReplies);
            // 将媒体文件存入媒体表做备份
            if (!ObjectUtils.isEmpty(trendsDTO.getList())) {
                for (int i = 0; i < trendsDTO.getList().size(); i++) {
                    Long snowFlakeId = SnowFlakeUtil.getSnowFlakeId();
                    longs.add(snowFlakeId);
                    trendsMediaMapper.insertMedia(new TrendsMedia(snowFlakeId, trendsDTO.getList().get(i).getValue(), BaseConstans.BaseTrends.TRENDS_TRENDS_TYPE_IMG, userId));
                    trendsCommentMapper.updateTrendsCommentRepliesSum(trendsDTO.getCommentId(),BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_ADD);
                    trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_ADD);
                }
                // 存入中间表
                trendsTrendsMapper.insertTrendsMid(new TrendsMediaMid(trendsReplies.getReplieId(), longs, BaseConstans.BaseTrends.TRENDS_REPLY));
            }

            // 做百度数据审核，审核文本和媒体文件 , 返回状态
            HashMap<String, Object> util = util(trendsDTO);
            if ((int) util.get("status") == BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS) {
                trendsReplies.setCommentId(trendsReplies.getCommentId());
                trendsReplies.setStatus(BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
                trendsReplies.setCreatedTime(null);
                trendsReplies.setUpdatedTime(date);
                trendsReplies.setIsDelete(BaseConstans.BaseTrends.TRENDS_NO_DELETE);
                trendsRepliesMapper.updateTrendsReplies(trendsReplies);
                trendsTrendsMapper.insertLog(userId, (String) util.get("message"));
                hashMap.put("message", "审核通过");
                hashMap.put("Replies", trendsReplies);
                // 动态评论数+1
                trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_ADD);
                trendsCommentMapper.updateTrendsCommentRepliesSum(trendsDTO.getCommentId(),BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_ADD);
            } else {
                trendsReplies.setIsDelete(BaseConstans.BaseTrends.TRENDS_NO_DELETE);
                trendsRepliesMapper.updateTrendsReplies(trendsReplies);
                String str =(String) util.get("message");
                hashMap.put("message", "审核不通过,内容包含:" + str);
                throw new BusinessException(500,"审核不通过,内容包含:" + str);
            }

        }
        return hashMap;
    }

    /**
     * 用户删除动态等内容
     *
     * @param trendsDTO
     * @return
     */
    @Override
    public int deleteTrends(TrendsDTO trendsDTO) {
        int temp = 0;
        if (trendsDTO.getUserId() == null) {
            Long userId = SecurityUtils.getUserId();
            trendsDTO.setUserId(userId);
        }
        int i=0;
        if (trendsDTO.getTrendsId() != null && trendsDTO.getCommentId() == null && trendsDTO.getReplieId() == null) {
            temp = trendsTrendsMapper.deleteTrendsTrendsByTrendsId(trendsDTO.getTrendsId());
        } else if (trendsDTO.getCommentId() != null && trendsDTO.getTrendsId() != null && trendsDTO.getReplieId() == null) {
            i = trendsRepliesMapper.selectTotal(trendsDTO.getCommentId());
            for (int j=0;j<=i;j++){
                trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_SUBTRACT);
            }
            temp = trendsCommentMapper.deleteTrendsCommentId(trendsDTO.getCommentId());
        } else if (trendsDTO.getReplieId() != null && trendsDTO.getTrendsId() != null && trendsDTO.getCommentId() == null) {
            trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_COMMENT_COUNT_SUBTRACT);
            temp = trendsRepliesMapper.deleteTrendsRelpyId(trendsDTO.getReplieId());
        } else {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        return i+1;
    }

    @Override
    public int report(ReportDTO reportDTO) {
        int temp = 0;
        MiaoYuAssert.isNotNull(reportDTO.getUserId(), ResponseCode.RESPONSE_CODE_400);
        if (reportDTO.getTrendsId() != null && reportDTO.getCommentId() == null && reportDTO.getReplieId() == null) {

        }
        return temp;
    }

    @Override
    public int restore(TrendsDTO trendsDTO) {
        int temp = 0;
        if (trendsDTO.getUserId() == null) {
            Long userId = SecurityUtils.getUserId();
            trendsDTO.setUserId(userId);
        }
        if (trendsDTO.getTrendsId() != null && trendsDTO.getCommentId() == null && trendsDTO.getReplieId() == null) {
            UpdateWrapper<TrendsTrends> trendsDTOUpdateWrapper = new UpdateWrapper<>();
            trendsDTOUpdateWrapper.set("is_delete",1);
            trendsDTOUpdateWrapper.eq("trends_id",trendsDTO.getTrendsId());
            trendsTrendsMapper.update(null,trendsDTOUpdateWrapper);
        } else if (trendsDTO.getCommentId() != null && trendsDTO.getTrendsId() != null && trendsDTO.getReplieId() == null) {
            trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
            UpdateWrapper<TrendsComment> trendsCommentUpdateWrapper = new UpdateWrapper<>();
            trendsCommentUpdateWrapper.set("is_delete",1);
            trendsCommentUpdateWrapper.eq("comment_id",trendsDTO.getCommentId());
            trendsCommentMapper.update(null,trendsCommentUpdateWrapper);
        } else if (trendsDTO.getReplieId() != null && trendsDTO.getTrendsId() != null && trendsDTO.getCommentId() == null) {
            trendsTrendsMapper.updateCommentCount(trendsDTO.getTrendsId(), BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
            UpdateWrapper<TrendsReplies> trendsRepliesUpdateWrapper = new UpdateWrapper<>();
            trendsRepliesUpdateWrapper.set("is_delete",1);
            trendsRepliesUpdateWrapper.eq("replie_id",trendsDTO.getReplieId());
            trendsRepliesMapper.update(null,trendsRepliesUpdateWrapper);
        } else {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        return temp;
    }

    @Override
    public int trendsNumber(Long userId) {
        return trendsTrendsMapper.trendsNumber(userId);
    }


    public int isLike(TrendsDTO trendsDTO) {
        LikeDTO byUserId = trendsLikeService.findByUserId(trendsDTO);
        Integer temp = BaseConstans.BaseTrends.TRENDS_LIKE;
        if (Objects.isNull(byUserId)) {
            temp = BaseConstans.BaseTrends.TRENDS_NO_LIKE;
        } else if (byUserId.getStatus() == BaseConstans.BaseTrends.TRENDS_NO_LIKE) {
            temp = BaseConstans.BaseTrends.TRENDS_NO_LIKE;
        }
        return temp;
    }

    public int likeNumber(LikeDTO likeDTO) {
        int temp = 0;
        if (likeDTO.getTrendsId() != null && likeDTO.getCommentId() == null && likeDTO.getReplyId() == null) {
            temp = trendsTrendsMapper.updateTrendsLike(likeDTO.getTrendsId(), likeDTO.getLike());
        } else if (likeDTO.getCommentId() != null && likeDTO.getTrendsId() == null && likeDTO.getReplyId() == null) {
            temp = trendsCommentMapper.updateTrendsLike(likeDTO.getCommentId(), likeDTO.getLike());
        } else if (likeDTO.getReplyId() != null && likeDTO.getTrendsId() == null && likeDTO.getCommentId() == null) {
            temp = trendsRepliesMapper.updateTrendsLike(likeDTO.getReplyId(), likeDTO.getLike());
        } else {
            MiaoYuAssert.isZero(0, ResponseCode.RESPONSE_CODE_400);
        }
        return temp;
    }


    //审核
    private HashMap<String, Object> util(TrendsDTO trendsDTO) {
        HashMap<String, Object> msgMap = new HashMap<>();
        List<String> texts = Arrays.asList(trendsDTO.getContent());
        List<ImagePath> list = trendsDTO.getList();
        List<String> imgUrls = new ArrayList<>();
        if (!ObjectUtils.isEmpty(list)) {
            for (ImagePath imagePath : list) {
                imgUrls.add(imagePath.getValue());
            }
        }

        // 百度审核失效
        Map<String, Object> map = BaiduAuditUtil.censor(texts, imgUrls);
        Boolean success = (Boolean) map.get("success");
        if (success) {
            // 审核通过,更改状态为 1
            msgMap.put("status", BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_PASS);
        } else {
            msgMap.put("status", BaseConstans.BaseTrends.TRENDS_TRENDS_STATUS_FAIL);
        }
        // 取出msg
        msgMap.put("message", map.get("message"));
        return msgMap;
    }
}
