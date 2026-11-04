package com.feitu.individuation.domain.base;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class info {
    /**
     * 请求参数
     */
    @TableField(exist = false)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<String, Object> params;
    /**
     * 昵称
     */
    @TableField(exist = false)
    private String nickName;
    /**
     * 性别
     */
    @TableField(exist = false)
    private String sex;
    /**
     * 头像
     */
    @TableField(exist = false)
    private String avatar;
}
