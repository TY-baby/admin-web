package com.feitu.money.controller;

import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.money.model.AnchorReceived;
import com.feitu.money.model.MoneySettlementLetter;
import com.feitu.money.service.FamilySettlementService;
import com.feitu.system.service.FeituSysUserAppService;
import com.feitu.system.service.ISysUserService;
import com.feitu.system.service.SysUserInformationService;
import com.feitu.system.service.impl.FeituSysUserAppServiceImpl;
import org.aspectj.weaver.loadtime.Aj;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.feitu.money.utils.DateTimeUtil.getStartAndEndTimes;

@RestController
@RequestMapping("/settlement")
public class FamilySettlementController {
    @Autowired
    private IBroadcastGuildService iBroadcastGuildService;
    @Autowired
    private SysUserInformationService sysUserInformationService;
@Autowired
private FamilySettlementService familySettlementService;
    /**
     * 结算管理
     * month:yyyy-MM
     * @param params
     * @return
     */
    @PostMapping("/findAnchorReceivedByTime")
    public AjaxResult findAnchorReceivedByTime(@RequestBody Map<String,String> params){
        Long userid= SecurityUtils.getUserId();
        BroadcastGuild broadcastGuild=iBroadcastGuildService.findByUserId(userid);
        Long guildId=broadcastGuild.getGuildId();
        Map<String,String> map=getStartAndEndTimes(params.get("month"));
        String startTime=map.get("startTime");
        String endTime=map.get("endTime");
        List<AnchorReceived> cycleList = familySettlementService.findTimeFromLetter(guildId, 0L, startTime, endTime)
                .stream()
                .flatMap(letter -> familySettlementService.findAnchorReceivedByTime(guildId, letter.getPeriodStartDate(), letter.getPeriodEndDate()).stream())
                .peek(ar -> ar.setTotal(ar.getTotal().multiply(BigDecimal.valueOf(0.9)).setScale(2, RoundingMode.HALF_UP)))
                .collect(Collectors.toList());
        List<AnchorReceived> monthList = familySettlementService.findTimeFromLetter(guildId, 1L, startTime, endTime)
                .stream()
                .flatMap(letter -> familySettlementService.findAnchorReceivedByTime(guildId, letter.getPeriodStartDate(), letter.getPeriodEndDate()).stream())
                .peek(ar -> ar.setTotal(ar.getTotal().multiply(BigDecimal.valueOf(0.1)).setScale(2, RoundingMode.HALF_UP)))
                .collect(Collectors.toList());
        List<AnchorReceived> result = Stream.concat(cycleList.stream(), monthList.stream()).collect(Collectors.toList());
        Map<Long, BigDecimal> totalMap = result.stream()
                .collect(Collectors.groupingBy(AnchorReceived::getAnchorId,
                        Collectors.reducing(BigDecimal.ZERO, AnchorReceived::getTotal, BigDecimal::add)));
        List<AnchorReceived> mergedList = totalMap.entrySet().stream()
                .map(entry -> {
                    AnchorReceived anchorReceived = new AnchorReceived();
                    anchorReceived.setAnchorId(entry.getKey());
                    anchorReceived.setTotal(entry.getValue());
                    anchorReceived.setNickName(sysUserInformationService.getInformationAXNByID(entry.getKey()).getNickName());
                    anchorReceived.setAmount(entry.getValue().multiply(BigDecimal.valueOf(0.1)).setScale(2, RoundingMode.HALF_UP));
                    anchorReceived.setRewards(BigDecimal.valueOf(0));
                    return anchorReceived;
                })
                .collect(Collectors.toList());
        return AjaxResult.success(mergedList);
    }
    @PostMapping("/findLetter")
    public AjaxResult findLetter(@RequestBody Map<String,String> params){
        Long userid= SecurityUtils.getUserId();
        BroadcastGuild broadcastGuild=iBroadcastGuildService.findByUserId(userid);
        Long guildId=900653L;
        Map<String,String> map=getStartAndEndTimes(params.get("month"));
        String startTime=map.get("startTime");
        String endTime=map.get("endTime");
        return AjaxResult.success(familySettlementService.findLetterPathByTime(guildId,startTime,endTime));
    }
}
//        List<AnchorReceived> result=new ArrayList<>();
//        List<MoneySettlementLetter> moneySettlementLettersIsCycle=familySettlementService.findTimeFromLetter(guildId,0L,startTime,endTime);
//        for(MoneySettlementLetter moneySettlementLetter:moneySettlementLettersIsCycle){
//            List<AnchorReceived> list=familySettlementService.findAnchorReceivedByTime(guildId,moneySettlementLetter.getPeriodStartDate(),moneySettlementLetter.getPeriodEndDate());
//            for (AnchorReceived anchorReceived:list){
//                anchorReceived.setTotal(anchorReceived.getTotal().multiply(BigDecimal.valueOf(0.9)).setScale(2, RoundingMode.HALF_UP));
//                result.add(anchorReceived);
//            }
//        }
//        List<MoneySettlementLetter> moneySettlementLettersIsMonth=familySettlementService.findTimeFromLetter(guildId,1L,startTime,endTime);
//        for(MoneySettlementLetter moneySettlementLetter:moneySettlementLettersIsMonth){
//            List<AnchorReceived> list=familySettlementService.findAnchorReceivedByTime(guildId,moneySettlementLetter.getPeriodStartDate(),moneySettlementLetter.getPeriodEndDate());
//            for (AnchorReceived anchorReceived:list){
//                anchorReceived.setTotal(anchorReceived.getTotal().multiply(BigDecimal.valueOf(0.1)).setScale(2, RoundingMode.HALF_UP));
//                result.add(anchorReceived);
//            }
//        }
//        Map<Long, BigDecimal> totalMap = new HashMap<>();
//        for (AnchorReceived item : result) {
//            totalMap.merge(item.getAnchorId(), item.getTotal(), BigDecimal::add);
//        }
//
//        List<AnchorReceived> mergedList = new ArrayList<>();
//        for (Map.Entry<Long, BigDecimal> entry : totalMap.entrySet()) {
//            AnchorReceived anchorReceived=new AnchorReceived();
//            anchorReceived.setAnchorId(entry.getKey());
//            anchorReceived.setTotal(entry.getValue());
//            anchorReceived.setNickName(sysUserInformationService.getInformationAXNByID(entry.getKey()).getNickName());
//            anchorReceived.setAmount(entry.getValue().multiply(BigDecimal.valueOf(0.1)).setScale(2,RoundingMode.HALF_UP));
//            anchorReceived.setRewards(BigDecimal.valueOf(0));
//            mergedList.add(anchorReceived);
//        }