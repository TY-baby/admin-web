//package com.feitu.lottery.service.impl;
//
//import com.feitu.common.core.domain.model.LoginUser;
//import com.feitu.common.utils.SecurityUtils;
//import com.feitu.lottery.config.GameRabbitmqConfig;
//import com.feitu.lottery.constant.GameConstant;
//import com.feitu.lottery.domain.MagicDTO;
//import com.feitu.lottery.domain.MagicParmVO;
//import com.feitu.lottery.domain.MgaicVO;
//import com.feitu.lottery.exception.DrawException;
//import com.feitu.lottery.exception.DrawExceptionCode;
//import com.feitu.lottery.service.IMagicService;
//import com.feitu.money.service.OrderService;
//import com.feitu.treasurebox.domain.Magicprize;
//import com.feitu.treasurebox.domain.Magicrecord;
//import com.feitu.treasurebox.domain.Plcaedetalis;
//import com.feitu.treasurebox.mapper.MagicrecordMapper;
//import com.feitu.treasurebox.mapper.PlcaedetalisMapper;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.math.RoundingMode;
//import java.text.SimpleDateFormat;
//import java.util.*;
//import java.util.concurrent.ThreadLocalRandom;
//import java.util.concurrent.locks.Lock;
//import java.util.concurrent.locks.ReentrantLock;
//
///**
// * 塔罗牌
// */
//@Service
//public class MagicServiceImpl implements IMagicService {
//
//    @Autowired
//    private MagicrecordMapper magicrecordMapper;
//    @Autowired
//    private OrderService orderService;
//    @Autowired
//    private RabbitTemplate rabbitTemplate;
//    @Autowired
//    private PlcaedetalisMapper plcaedetalisMapper;
//    private Lock lock = new ReentrantLock();
//
//    /**
//     * 塔罗牌1000
//     * @param magicParmVO:前端传来参数
//     *                    ids:玩家选择牌面集合
//     *                    liveRoomId:房间id
//     *                    anchorId:主播id
//     * @return
//     */
//    @Override
//    @Transactional
//    public MgaicVO startGame10(MagicParmVO magicParmVO) {
//        return startGame(magicParmVO.getIds(), BigDecimal.valueOf(10), "我是100块的气泡", magicParmVO);
//    }
//
//    /**
//     * 塔罗牌1000
//     * @param magicParmVO:前端传来参数
//     *                    ids:玩家选择牌面集合
//     *                    liveRoomId:房间id
//     *                    anchorId:主播id
//     * @return
//     */
//    @Override
//    @Transactional
//    public MgaicVO startGame100(MagicParmVO magicParmVO) {
//        return startGame(magicParmVO.getIds(), BigDecimal.valueOf(100), "我是1000块的气泡", magicParmVO);
//    }
//
//    /**
//     * 塔罗牌1000
//     * @param magicParmVO:前端传来参数
//     *                    ids:玩家选择牌面集合
//     *                    liveRoomId:房间id
//     *                    anchorId:主播id
//     * @return
//     */
//    @Override
//    @Transactional
//    public MgaicVO startGame1000(MagicParmVO magicParmVO) {
//        return startGame(magicParmVO.getIds(), BigDecimal.valueOf(1000), "我是10000块的气泡", magicParmVO);
//    }
//
//    /**
//     * @param ids:玩家选择牌面集合
//     * @param prizeAmount:单次游戏价格
//     * @param bubbleMessage:区别气泡
//     * @param magicParmVO:前端传来参数
//     *                   ids:玩家选择牌面集合
//     *                   liveRoomId:房间id
//     *                   anchorId:主播id
//     * @return
//     */
//    private MgaicVO startGame(Long[] ids, BigDecimal prizeAmount, String bubbleMessage, MagicParmVO magicParmVO) {
//        MgaicVO mgaicVO = new MgaicVO();
//        LoginUser loginUser = SecurityUtils.getLoginUser();
//        // 判断是否具备游戏条件
//        estimateMethod(ids, prizeAmount, loginUser);
//        lock.lock();
//        try {
//            // 创建长度为13大小的数组
////            Plcaedetalis[] positions = new Plcaedetalis[GameConstant.TOTAL_POSITIONS];
//            ThreadLocalRandom random = ThreadLocalRandom.current();
//            // 打乱
////            initialize(positions);
//            Magicprize prize = new Magicprize();
//            // 设置奖品
////            prize.setPrizeCurrency(prizeAmount.multiply(BigDecimal.valueOf(GameConstant.EARNINGS_MULTIPLYING_POWER)));
////            prize.setBubble(bubbleMessage);
//            // 生成一个范围为13以内的随机下标
//            int winningPosition = random.nextInt(GameConstant.TOTAL_POSITIONS) + 1;
////            int winningPosition = 0;
//            // 把礼物放到positions集合的随机下标位置
////            positions[winningPosition].setMagicprize(prize);
//            Magicrecord magicrecord = getMagicrecord(ids, prizeAmount, loginUser, winningPosition, magicParmVO);
////            Magicrecord temp = magicrecordMapper.selectMagicrecordById(magicrecord.getId());
//            for (Long id : ids) {
//                // 如果随机下标+1和玩家所选择的id一样则表示中奖，因为数组是从0开始
//                if (winningPosition == id) {
//                    // 构建时间参数
//                    Date currentDate = new Date();
//                    SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
//                    String formattedDate = sdf.format(currentDate);
//                    MagicDTO dto = new MagicDTO(loginUser.getUserId(),
//                            prizeAmount.multiply(BigDecimal.valueOf(GameConstant.EARNINGS_MULTIPLYING_POWER)),
//                            2l, magicrecord.getId(), formattedDate, magicrecord);
////                    orderService.editCoin(loginUser.getUserId(),positions[winningPosition].getMagicprize().getPrizeCurrency(),2l,magicrecord.getId(),formattedDate);
////                    orderService.editCoin(loginUser.getUserId(),prizeAmount.multiply(new BigDecimal(ids.length)),1l, magicrecord.getId(),formattedDate);
//                    // 中奖的话通过消息得到酷币奖金
//                    rabbitTemplate.convertAndSend(GameRabbitmqConfig.MAGIC_GAME_QUEUE, dto);
//                    magicrecord.setType(0);
//                    magicrecord.setWinner(1);
//                } else {
//                    magicrecord.setWinner(0);
////                    magicrecord.setBubble(positions[winningPosition].getMagicprize().getBubble());
//                }
//            }
//            // 设置中奖状态和返回状态码
//            if (magicrecord.getType() != null) {
//                magicrecord.setWinner(1);
////                magicrecord.setNowPlace((long) (winningPosition + 1));
//                magicrecord.setNowPlace((long) (winningPosition));
//                // 返回对象构建
////                Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById((long) (winningPosition + 1));
//                Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById((long) (winningPosition));
//                mgaicVO.setPic(plcaedetalis.getPlacePic());
//                mgaicVO.setName(plcaedetalis.getPlcae());
//                mgaicVO.setPrizeCurrency(prizeAmount.multiply(BigDecimal.valueOf(GameConstant.EARNINGS_MULTIPLYING_POWER)));
////                mgaicVO.setWinPlace(Long.valueOf(winningPosition) + 1);
//                mgaicVO.setWinPlace(Long.valueOf(winningPosition));
//                mgaicVO.setCode(GameConstant.SUCCESS_CODE);
//            } else {
//                mgaicVO.setCode(GameConstant.LOSE_CODE);
//                magicrecord.setPrizeCurrency(new BigDecimal(0));
//                mgaicVO.setPrizeCurrency(new BigDecimal(0));
////                if (winningPosition > 10) {
////                    // 返回随机下标大于10的处理后的中奖位置
////                    Long tempResult = findMissingNumber(ids);
//////                    mgaicVO.setWinPlace(Long.valueOf(tempResult) + 1);
////                    mgaicVO.setWinPlace(tempResult);
////                    // 返回没中奖，中奖位置超过10之后我们给定的位置图片
////                    Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(tempResult);
////                    mgaicVO.setPic(plcaedetalis.getPlacePic());
////                    mgaicVO.setName(plcaedetalis.getPlcae());
//////                    magicrecord.setNowPlace((long) (tempResult + 1));
////                    magicrecord.setNowPlace(tempResult);
////                } else {
//                // 返回没中奖，中奖位置在1到10之内的位置图片
//                if(winningPosition == 0){
//                    Set<Long> numbers = new HashSet<>(Arrays.asList(1l,2l,3l,4l,5l,6l,7l,8l,9l,10l));
//                    for (Long id : ids) {
//                        numbers.remove(id);
//                    }
//                    Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(Long.valueOf(numbers.iterator().next()));
//                    mgaicVO.setPic(plcaedetalis.getPlacePic());
//                    mgaicVO.setName(plcaedetalis.getPlcae());
//                    magicrecord.setNowPlace(numbers.iterator().next());
//                    mgaicVO.setWinPlace(numbers.iterator().next());
//                }else {
//                    magicrecord.setNowPlace((long) (winningPosition));
//                    Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(Long.valueOf(winningPosition));
//                    mgaicVO.setPic(plcaedetalis.getPlacePic());
//                    mgaicVO.setName(plcaedetalis.getPlcae());
//                    mgaicVO.setWinPlace(Long.valueOf(winningPosition));
//                }
////                }
////                Date currentDate = new Date();
////                SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
////                String formattedDate = sdf.format(currentDate);
////                orderService.editCoin(loginUser.getUserId(),prizeAmount.multiply(new BigDecimal(ids.length)),1l, magicrecord.getId(),formattedDate);
//            }
//            Date currentDate = new Date();
//            SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
//            String formattedDate = sdf.format(currentDate);
//            // 酷币操作
//            MagicDTO magicDTO = new MagicDTO(loginUser.getUserId(), prizeAmount.multiply(new BigDecimal(ids.length)), 1l, magicrecord.getId(), formattedDate, magicrecord);
//            rabbitTemplate.convertAndSend(GameRabbitmqConfig.MAGIC_GAME_QUEUE, magicDTO);
////            reset(positions);
//            return mgaicVO;
//        } finally {
//            lock.unlock();
//        }
//    }
//
//    /**
//     * 返回随机下标超过10的处理
//     * @param ids:玩家选择牌面集合
//     * @return
//     */
//    private static Long findMissingNumber(Long[] ids) {
//        Set<Long> idSet = new HashSet<>();
//        // 收集所有牌面id
//        for (Long id : ids) {
//            idSet.add(id);
//        }
//        // 返回在idSet集合中中没有出现的id
//        return java.util.stream.LongStream.rangeClosed(1, 10)
//                .parallel()
//                .filter(i -> !idSet.contains(i))
//                .boxed()
//                .findFirst()
//                .orElse(null);
//    }
//
//    /**
//     * 判断是否具备游戏条件
//     * @param ids:玩家选择牌面集合
//     * @param prizeAmount:单次游戏价格
//     * @param loginUser:当前登陆人信息
//     */
//    private void estimateMethod(Long[] ids, BigDecimal prizeAmount, LoginUser loginUser) {
//        BigDecimal LoginUserremainingSum = orderService.findCoin(loginUser.getUserId());
//        // 账户校验
//        if (LoginUserremainingSum == null) {
//            throw new DrawException(DrawExceptionCode.ACCOUNT_EXCEPTION);
//        }
//        // 判断酷币是否充足
//        if (BigDecimal.valueOf(ids.length).multiply(prizeAmount).compareTo(LoginUserremainingSum) > 0) {
//            throw new DrawException(DrawExceptionCode.COOL_COIN_NOT_SUFFICIENT_FUNDS);
//        }
//        Set<Long> idSet = new HashSet<>(Arrays.asList(ids));
//        // 判断是否存在重复元素
//        if (idSet.size() != ids.length) {
//            throw new DrawException(DrawExceptionCode.DO_NOT_DOUBLE_SELECT);
//        }
//        // 排除不选
//        if (ids.length < 1) {
//            throw new DrawException(DrawExceptionCode.PLEASE_SELECT_AT_LEAST_ONE);
//        }
//        // 排除多选
//        if (ids.length > 9) {
//            throw new DrawException(DrawExceptionCode.DO_NOT_CHOOSE_MORE_THAN_ONE);
//        }
//    }
//
//    /**
//     * 构建持久化
//     * @param ids:玩家选择牌面集合
//     * @param prizeAmount:单次游戏价格
//     * @param loginUser:当前登陆人信息
//    //     * @param positions:玩家选择牌面集合
//     * @param winningPosition:中奖位置
//     * @param magicParmVO:
//     *                    ids:玩家选择牌面集合
//     *                    liveRoomId:房间id
//     *                    anchorId:主播id
//     * @return
//     */
//    private Magicrecord getMagicrecord(Long[] ids, BigDecimal prizeAmount, LoginUser loginUser, int winningPosition, MagicParmVO magicParmVO) {
//        Magicrecord magicrecord = new Magicrecord();
//        magicrecord.setUserId(loginUser.getUserId());
////        magicrecord.setLiveRoomId(258006l);
////        magicrecord.setAnchorId(5l);
//        magicrecord.setLiveRoomId(magicParmVO.getLiveRoomId());
//        magicrecord.setAnchorId(magicParmVO.getAnchorId());
//        magicrecord.setWriteMoment(new Date());
//        magicrecord.setConsumption(prizeAmount.multiply(new BigDecimal(ids.length)));
////        StringBuilder idsStrBuilder = new StringBuilder();
////        for (int i = 0; i < ids.length; i++) {
////            idsStrBuilder.append(Long.toString(ids[i]));
////            if (i != ids.length - 1) {
////                idsStrBuilder.append(",");
////            }
////        }
////        magicrecord.setPositionSelected(idsStrBuilder.toString());
////        StringBuilder idsStrBuilder = new StringBuilder();
//        StringJoiner idsStrJoiner = new StringJoiner(",");
//        for (Long id : ids) {
//            idsStrJoiner.add(String.valueOf(id));
//        }
//        String idsStr = idsStrJoiner.toString();
//        magicrecord.setPositionSelected(idsStr);
//        magicrecord.setChooseNum(Long.valueOf(ids.length));
//        BigDecimal result = new BigDecimal(ids.length).divide(new BigDecimal(GameConstant.TOTAL_POSITIONS), 3, RoundingMode.HALF_UP);
//        magicrecord.setProbabilityNum(result.multiply(BigDecimal.valueOf(1000)).setScale(0, RoundingMode.HALF_UP).longValue());
//        magicrecord.setEarningsNum(prizeAmount.longValue());
////        magicrecord.setBubble(positions[winningPosition].getMagicprize().getBubble());
//        magicrecord.setPrizeCurrency(prizeAmount.multiply(BigDecimal.valueOf(10)));
//        magicrecord.setWinner(0);
////        magicrecord.setNowPlace(Long.valueOf(winningPosition) + 1);
//        magicrecordMapper.insertMagicrecord(magicrecord);
//        return magicrecord;
//    }
//
//    /**
//     * 清空所有位置的奖品以准备下一轮游戏
//     * @param positions:玩家选择牌面集合
//     */
//    private static void initialize(Plcaedetalis[] positions) {
//        for (int i = 0; i < positions.length; i++) {
//            positions[i] = new Plcaedetalis();
//        }
//    }
//
//    /**
//     * 将所有位置清空
//     */
//    private void reset(Plcaedetalis[] positions) {
//        Arrays.fill(positions, null);
//    }
//
//}
