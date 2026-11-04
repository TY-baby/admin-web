package com.feitu.board.controller;

import com.feitu.board.utils.RankingUtil;

import com.feitu.board.utils.RoomRankingUtil;
import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Api(value = "排行榜", tags = "排行榜")

@RestController
@RequestMapping("/ranking")
public class RankingController {
    @Autowired
    private RankingUtil rankingUtil;
    @Autowired
    private RoomRankingUtil roomRankingUtil;

    /**
     * 财富日榜前10
     *
     * @return
     */
    @PostMapping("/user/dailyTop10")
    public ResponseEntity<String> getUserDailyTop10() {
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"msg\":" + (new Gson()).toJson(rankingUtil.getTop10(getDailyWealthRankingKey(), LocalDate.now())) + "}");

    }

    /**
     * 财富周榜前10
     *
     * @return
     */
    @PostMapping("/user/weeklyTop10")
    public ResponseEntity<String> getUserWeeklyTop10() {
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"msg\":" + (new Gson()).toJson(rankingUtil.getTop10(getWeeklyWealthRankingKey(), LocalDate.now().with(DayOfWeek.SUNDAY))) + "}");

    }

    /**
     * 魅力日榜前10
     *
     * @return
     */
    @PostMapping("/anchor/dailyTop10")
    public ResponseEntity<String> getAnchorDailyTop10() {
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"msg\":" + (new Gson()).toJson(rankingUtil.getTop10(getDailyCharmRankingKey(), LocalDate.now())) + "}");
    }

    /**
     * 魅力周榜前10
     *
     * @return
     */
    @PostMapping("/anchor/weeklyTop10")
    public ResponseEntity<String> getAnchorWeeklyTop10() {
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"msg\":" + (new Gson()).toJson(rankingUtil.getTop10(getWeeklyCharmRankingKey(), LocalDate.now().with(DayOfWeek.SUNDAY))) + "}");
    }

    /**
     * 房间财富日榜前10
     *
     * @return
     */
    @ApiOperation(value = "房间财富日榜前10", notes = "Retrieves the top 10 users for a given room based on daily rankings")

    @PostMapping("/user/roomDailyTop10")
    public ResponseEntity<String> getRoomUserDailyTop10(@ApiParam(value = "roomID", required = true) @RequestBody Map<String, Long> params) {
        System.out.println(params);
        Long roomId = params.get("roomId");
        Long page = params.get("page");
        Long size = params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomDailyWealthRankingKey(roomId), LocalDate.now(), page, size)) + "}");
    }

    /**
     * 昨日财富榜
     * @param params
     * @return
     */
    @PostMapping("/user/roomUserYesterday")
    public ResponseEntity<String> getRoomUserYesterday(@ApiParam(value = "roomID", required = true) @RequestBody Map<String, Long> params) {
        System.out.println(params);
        Long roomId = params.get("roomId");
        Long page = params.get("page");
        Long size = params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomYesterdayWealthRankingKey(roomId), LocalDate.now().plusDays(-1), page, size)) + "}");
    }

    /**
     * 房间财富周榜前10
     *
     * @return
     */
    @ApiOperation(value = "房间财富周榜前10", notes = "Retrieves the top 10 users for a given room based on daily rankings")

    @PostMapping("/user/roomWeeklyTop10")
    public ResponseEntity<String> getRoomUserWeeklyTop10(
            @ApiParam(value = "roomID", required = true)
            @RequestBody Map<String, Long> params) {
        Long roomId = params.get("roomId");
        Long page = params.get("page");
        Long size = params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomWeeklyWealthRankingKey(roomId), LocalDate.now().with(DayOfWeek.SUNDAY), page, size)) + "}");
    }

    /**
     * 房间魅力日榜前10
     *
     * @return
     */
    @ApiOperation(value = "房间魅力日榜前10", notes = "Retrieves the top 10 users for a given room based on daily rankings")

    @PostMapping("/anchor/roomDailyTop10")
    public ResponseEntity<String> getRoomAnchorDailyTop10(
            @ApiParam(value = "roomID", required = true)
            @RequestBody Map<String, Long> params) {
        Long roomId =  params.get("roomId");
        Long page =  params.get("page");
        Long size =  params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomDailyCharmRankingKey(roomId), LocalDate.now(), page, size)) + "}");
    }


    /**
     * 昨日魅力榜
     * @param params
     * @return
     */
    @PostMapping("/anchor/roomAnchorYesterday")
    public ResponseEntity<String> getRoomAnchorYesterday(
            @ApiParam(value = "roomID", required = true)
            @RequestBody Map<String, Long> params) {
        Long roomId =  params.get("roomId");
        Long page =  params.get("page");
        Long size =  params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomYesterdayCharmRankingKey(roomId), LocalDate.now().plusDays(-1), page, size)) + "}");
    }


    /**
     * 房间魅力周榜前10
     *
     * @return
     */
    @ApiOperation(value = "房间魅力周榜前10", notes = "Retrieves the top 10 users for a given room based on daily rankings")

    @PostMapping("/anchor/roomWeeklyTop10")
    public ResponseEntity<String> getRoomAnchorWeeklyTop10(
            @ApiParam(value = "roomID", required = true)
            @RequestBody Map<String, Long> params) {
        Long roomId =  params.get("roomId");
        Long page =  params.get("page");
        Long size =  params.get("size");
        return ResponseEntity.status(200).body("{\"code\":\"200\",\"data\":" + (new Gson()).toJson(roomRankingUtil.getTop10(getRoomWeeklyCharmRankingKey(roomId), LocalDate.now().with(DayOfWeek.SUNDAY), page, size)) + "}");
    }

    private LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    private LocalDate getCurrentWeekStart() {
        return LocalDate.now().with(DayOfWeek.MONDAY);
    }

    private String getDailyWealthRankingKey() {
        return RankingUtil.getDailyWealthRankingKey(getCurrentDate());
    }

    private String getWeeklyWealthRankingKey() {
        return RankingUtil.getWeeklyWealthRankingKey(getCurrentWeekStart());
    }

    private String getDailyCharmRankingKey() {
        return RankingUtil.getDailyCharmRankingKey(getCurrentDate());
    }

    private String getWeeklyCharmRankingKey() {
        return RankingUtil.getWeeklyCharmRankingKey(getCurrentWeekStart());
    }


    private String getRoomDailyWealthRankingKey(Long roomId) {
        return RoomRankingUtil.getDailyWealthRankingKey(roomId, getCurrentDate());
    }

    private String getRoomYesterdayWealthRankingKey(Long roomId) {
        return RoomRankingUtil.getDailyWealthRankingKey(roomId, LocalDate.now().plusDays(-1));
    }

    private String getRoomWeeklyWealthRankingKey(Long roomId) {
        return RoomRankingUtil.getWeeklyWealthRankingKey(roomId, getCurrentWeekStart());
    }

    private String getRoomDailyCharmRankingKey(Long roomId) {
        return RoomRankingUtil.getDailyCharmRankingKey(roomId, getCurrentDate());
    }

    private String getRoomYesterdayCharmRankingKey(Long roomId) {
        return RoomRankingUtil.getDailyCharmRankingKey(roomId, LocalDate.now().plusDays(-1));
    }

    private String getRoomWeeklyCharmRankingKey(Long roomId) {
        return RoomRankingUtil.getWeeklyCharmRankingKey(roomId, getCurrentWeekStart());
    }
}
