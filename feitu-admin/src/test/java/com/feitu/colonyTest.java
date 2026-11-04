package com.feitu;

import com.feitu.lottery.service.impl.GashaponMachineImpl;
import com.feitu.lottery.util.SnowflakeIdGenerator;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = FeiTuApplication.class)
@Slf4j
public class colonyTest {

    @Autowired
    private GashaponMachineImpl gashaponMachine;
    private SnowflakeIdGenerator snowflakeIdGenerator = new SnowflakeIdGenerator(1, 2);
    private String snowBatchNum =  "236964697046392832";
    @Test
    public void task() {
        snowBatchNum = String.valueOf(snowflakeIdGenerator.nextId());
        log.info("雪花算法{}",snowBatchNum);
        gashaponMachine.statrtTask();
//        Thread thread1 = new Thread(() -> executeTaskInCluster("Server1"));
////        Thread thread2 = new Thread(() -> {
////            try {
////                Thread.sleep(3000);
////                executeTaskInCluster("Server2");
////            } catch (InterruptedException e) {
////                e.printStackTrace();
////            }
////        });
////        Thread thread3 = new Thread(() -> {
////            try {
////                Thread.sleep(3000);
////                executeTaskInCluster("Server3");
////            } catch (InterruptedException e) {
////                e.printStackTrace();
////            }
////        });
////
//        thread1.start();
////        thread2.start();
////        thread3.start();
//
//        try {
//            thread1.join();
////            thread2.join();
////            thread3.join();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
    }

//    private void executeTaskInCluster(String serverName) {
//        System.out.println("Executing task on " + serverName);
//
//        // 调用定时任务
//        Long remainingTime = gashaponMachine.statrtTask();
//
//        if (remainingTime != null) {
//            System.out.println(serverName + " - Remaining Time: " + remainingTime + " seconds");
//        } else {
//            System.out.println(serverName + " - Another task is already running");
//        }
//    }

}
