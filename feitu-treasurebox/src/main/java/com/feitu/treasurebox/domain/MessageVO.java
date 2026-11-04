package com.feitu.treasurebox.domain;

import lombok.Data;

@Data
public class MessageVO {

    private Long AppId;

    private Long Timestamp;

    private String Signature;

    private String SignatureVersion;

    private String SignatureNonce;

    private Long[] UserId;

}
