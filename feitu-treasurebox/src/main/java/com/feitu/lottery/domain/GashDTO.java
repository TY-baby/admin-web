package com.feitu.lottery.domain;

import com.feitu.treasurebox.domain.Gashapon;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 新版扭蛋机
 */
@Data
public class GashDTO implements Serializable {

    private Long userId;

    // 扭蛋机
    private Gashapon gashapon;

    private List<Gashapon> gashaponList;
//
//    // 房间id
//    private Long roomId;

}
