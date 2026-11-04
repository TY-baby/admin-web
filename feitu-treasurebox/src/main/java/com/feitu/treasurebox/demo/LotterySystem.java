package com.feitu.treasurebox.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * 抽奖玩法demo
 */
public class LotterySystem {

    static class Prize {
        String name;
        double probability;

        public Prize(String name, double probability) {
            this.name = name;
            this.probability = probability;
        }
    }

    private List<Prize> prizePool = new ArrayList<>();

    //奖池大小范围值
    private static final int MIN_POOL_SIZE = 500;
    private static final int MAX_POOL_SIZE = 2000;

    private static final double VARIATION_PERCENT = 0.1; //大奖和中奖上下浮动的百分比
    //奖池奖品
    private Prize PRIZE_A = new Prize("大奖a", 0.01); //大奖，概率1%
    private Prize PRIZE_B = new Prize("中奖b", 0.10); //中奖，概率10%
    private Prize PRIZE_C = new Prize("小奖c", 0.89); //小奖，概率89%

    public LotterySystem() {
        adjustProbabilities();
        generatePrizePool();
    }

    // 调整a和b的中奖概率，并相应地调整c的概率
    private void adjustProbabilities() {
        Random rand = new Random();

        double fluctuationA = PRIZE_A.probability * VARIATION_PERCENT * (rand.nextDouble() * 2 - 1);
        double fluctuationB = PRIZE_B.probability * VARIATION_PERCENT * (rand.nextDouble() * 2 - 1);

        PRIZE_A.probability += fluctuationA;
        PRIZE_B.probability += fluctuationB;

        PRIZE_C.probability = 1 - PRIZE_A.probability - PRIZE_B.probability;
    }

    /**
     * 生成奖池
     */
    private void generatePrizePool() {
        prizePool.clear();

        Random rand = new Random();
        int poolSize = MIN_POOL_SIZE + rand.nextInt(MAX_POOL_SIZE - MIN_POOL_SIZE + 1);

        int prizeACount = (int) (poolSize * PRIZE_A.probability);
        int prizeBCount = (int) (poolSize * PRIZE_B.probability);
        int prizeCCount = poolSize - prizeACount - prizeBCount;

        for (int i = 0; i < prizeACount; i++) {
            prizePool.add(PRIZE_A);
        }
        for (int i = 0; i < prizeBCount; i++) {
            prizePool.add(PRIZE_B);
        }
        for (int i = 0; i < prizeCCount; i++) {
            prizePool.add(PRIZE_C);
        }

        // 使用洗牌算法打乱奖品顺序
        Collections.shuffle(prizePool);
    }

    /**
     * 抽奖
     * @return
     */
    public Prize draw() {
        if (prizePool.isEmpty()) {
            adjustProbabilities();
            generatePrizePool();
        }

        return prizePool.remove(0);
    }

    /**
     * 获取奖池大小
     * @return
     */
    public int getPoolSize() {
        return prizePool.size();
    }

    public static void main(String[] args) {
        LotterySystem lotterySystem = new LotterySystem();

        int poolSize = lotterySystem.getPoolSize();
        List<Integer> prizeAPositions = new ArrayList<>();
        List<Integer> prizeBPositions = new ArrayList<>();
        int prizeACount = 0;
        int prizeBCount = 0;

        for (int i = 0; i < poolSize; i++) {
            Prize prize = lotterySystem.draw();
            if ("大奖a".equals(prize.name)) {
                prizeACount++;
                prizeAPositions.add(i + 1);
            } else if ("中奖b".equals(prize.name)) {
                prizeBCount++;
                prizeBPositions.add(i + 1);
            }
            System.out.println("第" + (i + 1) + "次，抽中奖品: " + prize.name);
        }
        System.out.println("本轮奖池大小：" + poolSize);
        System.out.println("大奖a出现次数：" + prizeACount + "，出现位置：" + prizeAPositions);
        System.out.println("中奖b出现次数：" + prizeBCount + "，出现位置：" + prizeBPositions);
    }

}
