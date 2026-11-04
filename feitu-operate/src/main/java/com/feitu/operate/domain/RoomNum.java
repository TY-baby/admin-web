package com.feitu.operate.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomNum {
    private Long roomId;
    private String time;
    private Integer num;
}
