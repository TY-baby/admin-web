package com.feitu.system.domain;

import java.time.LocalDateTime;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.feitu.common.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

/**
 * 记住我对象 remember_me
 *
 * @author feitu
 * @date 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RememberMe
{
    private Long id;
    private String userName;


    private String password;

    private String series;

    private String token;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastUsed;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime expirationTime;



}
