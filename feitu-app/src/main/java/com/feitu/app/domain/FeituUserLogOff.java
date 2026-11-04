package com.feitu.app.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 用户个人信息对象 feitu_user
 *
 * @author feitu
 * @date 2024-01-15
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeituUserLogOff
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long userId;

    /** 昵称 */
    @Excel(name = "昵称")
    private String nickname;

    /** 账号 */
    @Excel(name = "账号")
    private String username;

    /** 头像地址 */
    @Excel(name = "头像地址")
    private String avatar;

    /** 性别（1男，0女） */
    @Excel(name = "性别", readConverterExp = "1=男，0女")
    @NotNull(message="性别不能为空")
    private Integer sex;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;


    /** 状态：1-正常，0-冻结 */
    @Excel(name = "状态：1-正常，0-冻结")
    private Integer status;

}
