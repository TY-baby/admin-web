package com.feitu.trends.domain.dto;

import lombok.Data;

import java.io.Serializable;
@Data
public class ReportDTO implements Serializable {
    private Long userId;
    private Long trendsId;
    private Long commentId;
    private Long replieId;
}
