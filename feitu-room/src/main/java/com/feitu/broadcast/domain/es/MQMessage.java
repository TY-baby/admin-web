package com.feitu.broadcast.domain.es;

import com.feitu.broadcast.enums.CRUDEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 *
 *@author LJ
 *@date 2023/12/7
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MQMessage {
    //索引名
    private String index;
    //文档id
    private Long id;
    //操作类型
    private CRUDEnum type;
}
