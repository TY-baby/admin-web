package com.feitu.common.utils.zego.message;

import lombok.Data;

@Data
public class OfflinePush {

    private Integer Enable;

    private String Title;

    private String Content;

    private String Payload;

}
