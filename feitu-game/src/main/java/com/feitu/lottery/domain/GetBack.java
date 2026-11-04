package com.feitu.lottery.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 扭蛋机60秒和15秒退出判断实体类
 */
@Data
public class GetBack implements Serializable {

    private Boolean isBoole;

    private GashaponVO gashaponVO;

//    private String batchNum;

}
