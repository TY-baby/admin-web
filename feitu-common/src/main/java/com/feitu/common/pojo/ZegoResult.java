package com.feitu.common.pojo;

import lombok.Data;
/**
 *即构返回参数
 *@author LJ
 *@date 2023/12/14
 */
@Data
public class ZegoResult {
        private  int code;
        private  String message;
        private  String requestId;
        private  String data;
}
