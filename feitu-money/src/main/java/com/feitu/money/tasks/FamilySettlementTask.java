package com.feitu.money.tasks;

import com.feitu.broadcast.domain.BroadcastGuild;
import com.feitu.broadcast.service.IBroadcastGuildService;
import com.feitu.broadcast.service.IBroadcastMemberService;
import com.feitu.common.utils.AntiDupeUtil;
import com.feitu.common.utils.SecurityUtils;

import com.feitu.money.config.FamilySettlementMqCycleConfig;
import com.feitu.money.config.FamilySettlementMqMonthConfig;
import com.feitu.money.model.MoneySettlementLetter;
import com.feitu.money.service.FamilySettlementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class FamilySettlementTask {

    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private AntiDupeUtil antiDupeUtil;
    @Autowired
    private FamilySettlementService familySettlementService;
//    @Scheduled(cron = "0 0 4 1,11,21 * ?")
//    @Scheduled(cron = "0 30 3 * * MON")
//    public void cycleTask() {
//        if (antiDupeUtil.antiDupe("cycleTask", "1", 300)) {
//            try {
//                if(familySettlementService.cycle()==1){
//                    log.info("Create Cycle FamilySettlement Success");
//                }
//            } catch (RuntimeException e) {
//                log.error("Create Cycle FamilySettlement Failed.Msg:"+e.getMessage());
//            }
//        }
//    }
//
//    @Scheduled(cron = "0 0 4 15 * ?")
//    public void monthTask() {
//        if (antiDupeUtil.antiDupe("monthTask", "1", 300)) {
//            try {
//                if(familySettlementService.month()==1){
//                    log.info("Create Month FamilySettlement Success");
//                }
//            } catch (RuntimeException e) {
//                log.error("Create Month FamilySettlement Failed.Msg:"+e.getMessage());
//            }
//        }
//    }

}
