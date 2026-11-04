package com.feitu.common.vo;

public class UserRankingVO {
    private String userId;
    private Integer score;
    private String nickname;
    private String avatarUrl;
    private String sex;

    public UserRankingVO(String userId, Integer score, String nickname, String avatarUrl, String sex) {
        this.userId = userId;
        this.score = score;
        this.nickname = nickname;
        this.avatarUrl = avatarUrl;
        this.sex = sex;
    }

    @Override
    public String toString() {
        return "UserRankingVO{" +
                "userId='" + userId + '\'' +
                ", score=" + score +
                ", nickname='" + nickname + '\'' +
                ", avatarUrl='" + avatarUrl + '\'' +
                ", sex='" + sex + '\'' +
                '}';
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
