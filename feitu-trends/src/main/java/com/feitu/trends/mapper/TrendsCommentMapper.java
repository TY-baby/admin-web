package com.feitu.trends.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feitu.trends.domain.TrendsComment;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TrendsCommentMapper extends BaseMapper<TrendsComment> {
    List<TrendsComment> selectComment(@Param("trendsId") Long trendsId,@Param("pageNums") Integer pageNums,@Param("pageSizes") Integer pageSizes);

    int updateTrendsLike(@Param("commentId") Long commentId,@Param("like") int like);

    TrendsComment findById(@Param("commentId") Long id);

    int insertTrendsComment(TrendsComment trendsComment);

    void updateTrendsComment(TrendsComment trendsComment);

    int deleteTrendsCommentId(@Param("commentId") Long commentId);

    int selectTotal(@Param("trendsId") Long trendsId);

    int updateTrendsCommentRepliesSum(@Param("commentId") Long commentId,@Param("status") int trendsCommentCountAdd);

}
