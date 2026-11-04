package com.feitu.broadcast.domain.count;


import lombok.Data;

/**
 * 房间人数统计
 *
 * @author LJ
 * @date 2023-12-22
 */
@Data
public class PeopleInRoom {
    /**
     * 开播id
     */
   private Long debutLogId;
    /**
     * 累计人数
     */
   private int number;
    /**
     * 在线人数
     */
   private int realNumber;
    /**
     * 用户性别
     */
    private Integer sex;

}
