package com.feitu;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class LuckyMoneyRedPacket {
    //红包分配因子,越小越平均
    private static final BigDecimal RED_PACKET_ALLOCATION_FACTOR = new BigDecimal("0.01");
    //最大红包阈值百分比
    private static final BigDecimal RED_PACKET_MAX_PERCENT = new BigDecimal("0.99");
    public static void main(String[] args) {
        int totalAmount = 106547; // 投入总金额
        int redPacketCount = 56; // 红包总数
        List<Integer> luckyMoneyList = generateLuckyMoney(totalAmount, redPacketCount);
        for (int money : luckyMoneyList) {
            System.out.println("红包金额: " + money);
        }
        System.out.println("总数量: " + luckyMoneyList.size());
        System.out.println("总金额:" + luckyMoneyList.stream().mapToInt(Integer::intValue).sum());
    }

    public static List<Integer> generateLuckyMoney(int totalAmount, int redPacketCount) {
        if (redPacketCount <= 0 || totalAmount <= 0) {
            throw new IllegalArgumentException("红包总数和投入金额必须大于0");
        }

        List<Integer> luckyMoneyList = new ArrayList<>(

        );
        Random random = new Random();

        // 首先确保每个红包至少获得1元
        int remainingAmount = totalAmount - redPacketCount;
        int maxAmount = ( RED_PACKET_MAX_PERCENT.multiply(new BigDecimal(totalAmount))).intValue();
        //分配保底红包
        for (int i = 0; i < redPacketCount; i++) {
            luckyMoneyList.add(1);
        }
        //当剩余金额大于0
        int index = 0;
        while (remainingAmount > 0){
            //随机产生一个金额
            int max = (RED_PACKET_ALLOCATION_FACTOR.multiply(new BigDecimal(remainingAmount))).intValue();
            if (max == 0){
                max = remainingAmount;
            }
            int red = random.nextInt(max)+1;
            Integer integer = luckyMoneyList.get(index);
            integer+=red;
            while (integer > maxAmount){
                index++;
                integer = luckyMoneyList.get(index);
                integer+=red;
            }
            luckyMoneyList.set(index,integer);
            remainingAmount -= red;
            index++;
            if (index >= redPacketCount){
                index = 0;
            }
        }
        // 随机打乱红包金额的顺序
        Collections.shuffle(luckyMoneyList);

        return luckyMoneyList;
    }
}


