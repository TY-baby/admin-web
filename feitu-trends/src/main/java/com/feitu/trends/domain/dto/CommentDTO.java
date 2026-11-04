package com.feitu.trends.domain.dto;

import lombok.Data;

@Data
public class CommentDTO {
    private Integer  pageNums;
    private Integer  pageSizes;
    private Long  trendsId;
    private Long commentId;
}
