package com.feitu.trends.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class ImagePath implements Serializable {
    private Integer isCover;
    private Integer type;
    private String value;
}
