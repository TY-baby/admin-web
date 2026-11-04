package com.feitu.trends.domain;

import lombok.Data;

import java.util.List;

@Data
public class TrendsMediaMid {
    private Long id;
    private Long trendsId;
    private Long commentId;
    private Long replyId;
    private List<Long> mediaIds;

    public TrendsMediaMid(Long id, List<Long> mediaId, Integer opt) {
        this.mediaIds = mediaId;
        switch (opt) {
            case 1:
                this.trendsId = id;
                return;
            case 2:
                this.commentId = id;
                return;
            case 3:
                this.replyId = id;
                return;
        }
    }


}
