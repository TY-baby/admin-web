package com.feitu.trends.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.trends.domain.TrendsReplies;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TrendsRepliesMapper extends BaseMapper<TrendsReplies> {
    List<TrendsReplies> findThreeReplies(@Param("commentId") Long commentId);

    int updateTrendsLike(@Param("replyId") Long replyId,@Param("like") int like);

    int insertTrendsReplies(TrendsReplies trendsReplies);

    int updateTrendsReplies(TrendsReplies trendsReplies);

    List<TrendsReplies> findThreeRepliesAll(@Param("commentId") Long commentId,@Param("pageNums") Integer pageNums,@Param("pageSizes") Integer pageSizes);

    int deleteTrendsRelpyId(@Param("replyId") Long replyId);

    int selectTotal(@Param("commentId") Long commentId);
}
