package com.feitu.money.service;

import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

public interface OrderService {
    /**
     * 扣钻方法
     *
     * @param userid
     * @param type        消费类型，如送礼是gift
     * @param orderId     外部业务订单id
     * @param description 描述（选填）
     * @param time        时间yyyy-MM-dd HH:mm:ss
     * @param status      状态0正常1删除
     * @return
     */
    int minusDiamond(@Param("userid") Long userid,
                     @Param("consumeDiamond") BigDecimal amount,
                     @Param("type") String type,
                     @Param("orderId") String orderId,
                     @Param("description") String description,
                     @Param("time") String time,
                     @Param("status") Long status);

    /**
     * 加钻方法
     *
     * @param userid
     * @param type        消费类型，如送礼是gift
     * @param orderId     外部业务订单id
     * @param description 描述（选填）
     * @param time        时间yyyy-MM-dd HH:mm:ss
     * @param status      状态0正常1删除3获得
     * @return
     */
    int addDiamond(@Param("userid") Long userid,
                   @Param("addDiamond") BigDecimal amount,
                   @Param("type") String type,
                   @Param("orderId") String orderId,
                   @Param("description") String description,
                   @Param("time") String time,
                   @Param("status") Long status);

    /**
     * 重载，加房间排行榜用户财富值
     */
    int minusDiamond(@Param("userid") Long userid,
                     @Param("consumeDiamond") BigDecimal amount,
                     @Param("type") String type,
                     @Param("orderId") String orderId,
                     @Param("description") String description,
                     @Param("time") String time,
                     @Param("status") Long status,
                     @Param("roomId") Long roomId);

    /**
     * 操作酷币 1111
     *
     * @param userid
     * @param amount  数额
     * @param type    类型 0转入1使用2获得
     * @param orderId 外部业务订单id
     * @param time    时间 yyyy-MM-dd HH:mm:ss
     * @return
     */
    int editCoin(Long userid,
                 BigDecimal amount,
                 Long type,
                 Long orderId,
                 String time);

    /**
     * 操作酷币 重载
     *
     * @param userid
     * @param amount  数额
     * @param type    类型 0转入1使用2获得
     * @param orderId 外部业务订单id
     * @param time    时间 yyyy-MM-dd HH:mm:ss
     * @return
     */
    int editCoin(Long userid,
                 BigDecimal amount,
                 Long type,
                 Long orderId,
                 String time,
                 Long roomId);

    /**
     * 用户送礼扣钻主播加收益
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    int userToAnchor(Long userid,
                     BigDecimal consume,
                     Long anchorid,
                     Long familyid,
                     Long liveRoomId,
                     BigDecimal receive,
                     String time,
                     Long orderid,
                     Long type);

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    int userCoinToAnchor(Long userid,
                         BigDecimal consume,
                         Long anchorid,
                         Long familyid,
                         Long liveRoomId,
                         BigDecimal receive,
                         String time,
                         Long orderid);

    BigDecimal findCoin(Long userid);

    BigDecimal userDiamondQuery(Long userid);

    /**
     * 一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     */
    int userToMany(Long userid, //用户id
                   BigDecimal userConsume, //用户消费

                   Long anchorId, //主播
                   Long anchorGuildId, //主播公会
                   BigDecimal anchorReceive, //主播所得

                   Long masterId, //厅主
                   Long masterGuildId, //厅主公会
                   BigDecimal masterReceive, //厅主所得

                   Long leaderId, //公会长
                   Long leaderGuildId, //公会
                   BigDecimal leaderReceive, //工会长所得

                   Long liveRoomId, //直播间id
                   Long orderid //外部业务订单号
    );

    int userCoinToMany(Long userid, //用户id
                       BigDecimal userConsume, //用户消费

                       Long anchorId, //主播
                       Long anchorGuildId, //主播公会
                       BigDecimal anchorReceive, //主播所得

                       Long masterId, //厅主
                       Long masterGuildId, //厅主公会
                       BigDecimal masterReceive, //厅主所得

                       Long leaderId, //公会长
                       Long leaderGuildId, //公会
                       BigDecimal leaderReceive, //工会长所得

                       Long liveRoomId, //直播间id
                       Long orderid //外部业务订单号
    );

    int userToTwo(Long userid, //用户id
                  BigDecimal userConsume, //用户消费

                  Long anchorId, //主播
                  Long anchorGuildId, //主播公会
                  BigDecimal anchorReceive, //主播所得

                  Long masterId, //厅主
                  Long masterGuildId, //厅主公会
                  BigDecimal masterReceive, //厅主所得

                  Long liveRoomId, //直播间id
                  Long orderid //外部业务订单号
    );

    int userCoinToTwo(Long userid, //用户id
                      BigDecimal userConsume, //用户消费

                      Long anchorId, //主播
                      Long anchorGuildId, //主播公会
                      BigDecimal anchorReceive, //主播所得

                      Long masterId, //厅主
                      Long masterGuildId, //厅主公会
                      BigDecimal masterReceive, //厅主所得

                      Long liveRoomId, //直播间id
                      Long orderid //外部业务订单号
    );

    //-------------------------------------------------

    /**
     * 用户送礼扣钻主播加收益
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    int userToAnchor(Long userid,
                     BigDecimal consume,
                     Long anchorid,
                     Long familyid,
                     Long liveRoomId,
                     BigDecimal receive,
                     String time,
                     Long orderid,
                     Long type
            , BigDecimal value);

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    int userCoinToAnchor(Long userid,
                         BigDecimal consume,
                         Long anchorid,
                         Long familyid,
                         Long liveRoomId,
                         BigDecimal receive,
                         String time,
                         Long orderid
            , BigDecimal value);


    /**
     * 一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     */
    int userToMany(Long userid, //用户id
                   BigDecimal userConsume, //用户消费

                   Long anchorId, //主播
                   Long anchorGuildId, //主播公会
                   BigDecimal anchorReceive, //主播所得

                   Long masterId, //厅主
                   Long masterGuildId, //厅主公会
                   BigDecimal masterReceive, //厅主所得

                   Long leaderId, //公会长
                   Long leaderGuildId, //公会
                   BigDecimal leaderReceive, //工会长所得

                   Long liveRoomId, //直播间id
                   Long orderid //外部业务订单号
            , BigDecimal value);

    int userCoinToMany(Long userid, //用户id
                       BigDecimal userConsume, //用户消费

                       Long anchorId, //主播
                       Long anchorGuildId, //主播公会
                       BigDecimal anchorReceive, //主播所得

                       Long masterId, //厅主
                       Long masterGuildId, //厅主公会
                       BigDecimal masterReceive, //厅主所得

                       Long leaderId, //公会长
                       Long leaderGuildId, //公会
                       BigDecimal leaderReceive, //工会长所得

                       Long liveRoomId, //直播间id
                       Long orderid //外部业务订单号
            , BigDecimal value);

    int userToTwo(Long userid, //用户id
                  BigDecimal userConsume, //用户消费

                  Long anchorId, //主播
                  Long anchorGuildId, //主播公会
                  BigDecimal anchorReceive, //主播所得

                  Long masterId, //厅主
                  Long masterGuildId, //厅主公会
                  BigDecimal masterReceive, //厅主所得

                  Long liveRoomId, //直播间id
                  Long orderid //外部业务订单号
            , BigDecimal value);

    int userCoinToTwo(Long userid, //用户id
                      BigDecimal userConsume, //用户消费

                      Long anchorId, //主播
                      Long anchorGuildId, //主播公会
                      BigDecimal anchorReceive, //主播所得

                      Long masterId, //厅主
                      Long masterGuildId, //厅主公会
                      BigDecimal masterReceive, //厅主所得

                      Long liveRoomId, //直播间id
                      Long orderid //外部业务订单号
            , BigDecimal value);

    int addCompanyCoin(BigDecimal amount);


    /**
     * ##########################################################################################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     * #############################################仅适用于直播间内开宝箱立刻送#######################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     * ##########################################################################################################################
     */

    /**
     * 用户送礼扣钻主播加收益
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @param type       类型0送礼1提现
     * @return
     */
    int userToAnchorBoxInRoom(Long userid,
                              BigDecimal consume,
                              Long anchorid,
                              Long familyid,
                              Long liveRoomId,
                              BigDecimal receive,
                              String time,
                              Long orderid,
                              Long type
            , BigDecimal value);

    /**
     * 星币送礼
     *
     * @param userid     用户id
     * @param consume    消费钻石数
     * @param anchorid   主播id
     * @param familyid   主播家族id
     * @param liveRoomId 直播间id
     * @param receive    主播收益(平台抽成后)
     * @param time       时间 yyyy-MM-dd HH:mm:ss
     * @param orderid    外部业务订单号
     * @return
     */
    int userCoinToAnchorBoxInRoom(Long userid,
                                  BigDecimal consume,
                                  Long anchorid,
                                  Long familyid,
                                  Long liveRoomId,
                                  BigDecimal receive,
                                  String time,
                                  Long orderid
            , BigDecimal value);


    /**
     * 一对三
     *
     * @param userid
     * @param userConsume
     * @param anchorId
     * @param anchorGuildId
     * @param anchorReceive
     * @param masterId
     * @param masterGuildId
     * @param masterReceive
     * @param leaderId
     * @param leaderGuildId
     * @param leaderReceive
     * @param liveRoomId
     * @param orderid
     * @return
     */
    int userToManyBoxInRoom(Long userid, //用户id
                            BigDecimal userConsume, //用户消费

                            Long anchorId, //主播
                            Long anchorGuildId, //主播公会
                            BigDecimal anchorReceive, //主播所得

                            Long masterId, //厅主
                            Long masterGuildId, //厅主公会
                            BigDecimal masterReceive, //厅主所得

                            Long leaderId, //公会长
                            Long leaderGuildId, //公会
                            BigDecimal leaderReceive, //工会长所得

                            Long liveRoomId, //直播间id
                            Long orderid //外部业务订单号
            , BigDecimal value);

    int userCoinToManyBoxInRoom(Long userid, //用户id
                                BigDecimal userConsume, //用户消费

                                Long anchorId, //主播
                                Long anchorGuildId, //主播公会
                                BigDecimal anchorReceive, //主播所得

                                Long masterId, //厅主
                                Long masterGuildId, //厅主公会
                                BigDecimal masterReceive, //厅主所得

                                Long leaderId, //公会长
                                Long leaderGuildId, //公会
                                BigDecimal leaderReceive, //工会长所得

                                Long liveRoomId, //直播间id
                                Long orderid //外部业务订单号
            , BigDecimal value);

    int userToTwoBoxInRoom(Long userid, //用户id
                           BigDecimal userConsume, //用户消费

                           Long anchorId, //主播
                           Long anchorGuildId, //主播公会
                           BigDecimal anchorReceive, //主播所得

                           Long masterId, //厅主
                           Long masterGuildId, //厅主公会
                           BigDecimal masterReceive, //厅主所得

                           Long liveRoomId, //直播间id
                           Long orderid //外部业务订单号
            , BigDecimal value);

    int userCoinToTwoBoxInRoom(Long userid, //用户id
                               BigDecimal userConsume, //用户消费

                               Long anchorId, //主播
                               Long anchorGuildId, //主播公会
                               BigDecimal anchorReceive, //主播所得

                               Long masterId, //厅主
                               Long masterGuildId, //厅主公会
                               BigDecimal masterReceive, //厅主所得

                               Long liveRoomId, //直播间id
                               Long orderid //外部业务订单号
            , BigDecimal value);
}
