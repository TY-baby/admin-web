package com.feitu.board.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRankingVO {
    private String userId;
    private Integer score;
    private String nickname;
    private String avatarUrl;
    private String sex;
}
