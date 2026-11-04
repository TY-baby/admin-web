package com.feitu.lottery.service.impl;

import com.feitu.common.utils.SecurityUtils;
import com.feitu.lottery.config.GameRabbitmqConfig;
import com.feitu.lottery.constant.GameConstant;
import com.feitu.lottery.domain.SeaPeopleDTO;
import com.feitu.lottery.domain.SeaPeopleVO;
import com.feitu.lottery.domain.SeapeopleReturnVO;
import com.feitu.lottery.exception.DrawException;
import com.feitu.lottery.exception.DrawExceptionCode;
import com.feitu.lottery.service.ILotterSeaPeopleService;
import com.feitu.money.service.OrderService;
import com.feitu.treasurebox.domain.Seapeople;
import com.feitu.treasurebox.domain.Seapeoplerecord;
import com.feitu.treasurebox.mapper.SeapeopleMapper;
import com.feitu.treasurebox.mapper.SeapeoplerecordMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

/**
 * 人鱼游戏抽奖
 */
@Service
public class LotterSeaPeopleServiceImpl implements ILotterSeaPeopleService {

    @Autowired
    private SeapeopleMapper seapeopleMapper;
    @Autowired
    private SeapeoplerecordMapper seapeoplerecordMapper;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    private ExecutorService executorService;
    @Autowired
    private OrderService orderService;
    private Lock lock = new ReentrantLock();

    /**
     * 扭蛋10
     *
     * @param seaPeopleVO
     * @return
     */
    @Override
    public SeapeopleReturnVO playSeaPeopleGame10(SeaPeopleVO seaPeopleVO) {
        Long userId = SecurityUtils.getUserId();
        return playGame(seaPeopleVO.getIds(), userId, BigDecimal.valueOf(10), seaPeopleVO);
    }

    /**
     * 扭蛋100
     *
     * @param seaPeopleVO
     * @return
     */
    @Override
    public SeapeopleReturnVO playSeaPeopleGame100(SeaPeopleVO seaPeopleVO) {
        Long userId = SecurityUtils.getUserId();
        return playGame(seaPeopleVO.getIds(), userId, BigDecimal.valueOf(100), seaPeopleVO);
    }
    /**
     * 扭蛋1000
     *
     * @param seaPeopleVO
     * @return
     */
    @Override
    public SeapeopleReturnVO playSeaPeopleGame1000(SeaPeopleVO seaPeopleVO) {
        Long userId = SecurityUtils.getUserId();
        return playGame(seaPeopleVO.getIds(), userId, BigDecimal.valueOf(1000), seaPeopleVO);
    }

    /**
     * 人鱼游戏玩法逻辑
     *
     * @param ids         防止后期可以改成多选，使用存放id的集合
     * @param userId
     * @param prizeAmount
     * @return
     */
    // TODO 持久化交给消息队列
    public SeapeopleReturnVO playGame(Long[] ids, Long userId, BigDecimal prizeAmount, SeaPeopleVO seaPeopleVO) {
        // 判断是否具备游戏条件
        estimateMethod(ids, userId, prizeAmount);
        // 前端返回对象构建
        SeapeopleReturnVO seapeopleReturnVO = new SeapeopleReturnVO();
        List<Seapeople> seapeopleList = seapeopleMapper.selectAll();
        lock.lock();
        // 动态线程池
        try {
            List<Seapeople> seaPool = creatPoole();
            Seapeoplerecord seapeoplerecord = new Seapeoplerecord();
            ThreadLocalRandom random = ThreadLocalRandom.current();
            // 随机下标
            int index = random.nextInt(seaPool.size());
            System.out.println(index + "随机下标位置");
            // 构建临时记录对象
            Seapeoplerecord temp = RecordToDatabase(ids, userId, prizeAmount, seapeoplerecord, index, seaPeopleVO);
            for (Long id : ids) {
                // 通过概率是是否为空去寻找，也可以根据该对象中除了id其他字段寻找，除了有值的都是空的，如果有值就是中奖了
                if (seaPool.get(Math.toIntExact(id)).getProbability() != null) {
                    // 构建时间参数
                    Date currentDate = new Date();
                    SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
                    String formattedDate = sdf.format(currentDate);
                    seapeoplerecord.setLocation(id);
                    // 中奖的话设置奖金和概率
                    seapeoplerecord.setFixedMultiple(seaPool.get(Math.toIntExact(id)).getFixedMultiple());
//                    seapeoplerecord.setLocation();
                    seapeoplerecord.setPrizeCurrency(prizeAmount.multiply(new BigDecimal(seaPool.get(Math.toIntExact(id)).getFixedMultiple())));
                    // 返回结果封装
                    seapeopleReturnVO.setPic(seaPool.get(Math.toIntExact(id)).getPic());
                    seapeopleReturnVO.setPrizeCurrency(prizeAmount.multiply(new BigDecimal(seaPool.get(Math.toIntExact(id)).getFixedMultiple())));
                    seapeopleReturnVO.setCode(GameConstant.SUCCESS_CODE);
                    // 构建消息对象
                    SeaPeopleDTO seaPeopleDTO = new SeaPeopleDTO(userId, seapeoplerecord.getPrizeCurrency(), 2l, temp.getId(), formattedDate, temp);
                    // 发送消息
                    seapeoplerecord.setWinner(1);
                    seapeopleReturnVO.setWinPlace((long) id);
                    rabbitTemplate.convertAndSend(GameRabbitmqConfig.SEAPEOPLE_GAME_QUEUE, seaPeopleDTO);
                } else {
                    // 没中奖构建返回对象
                    seapeoplerecord.setWinner(0);
                    seapeoplerecord.setPrizeCurrency(new BigDecimal(0));
                    seapeopleReturnVO.setCode(GameConstant.LOSE_CODE);
                    int num = 0;
                    for (int i = 0; i < seapeopleList.size(); i++) {
                        if (seapeopleList.get(i).getProbability() != null) {
                            num = i;
                            break;
                        }
                    }
                    // 防止0号位置
                    for (Long sid : ids) {
                        if (sid == 0) {
                            Seapeople seapeople = seapeopleMapper.selectSeapeopleById(sid + 1);
                            seapeopleReturnVO.setPic(seapeople.getPic());
                            seapeopleReturnVO.setWinPlace(sid + 1);
                            seapeoplerecord.setLocation(sid + 1);
                        } else if (sid != 0) {
                            Seapeople seapeople = seapeopleMapper.selectSeapeopleById(sid);
                            seapeopleReturnVO.setPic(seapeople.getPic());
                            if (sid != index) {
                                seapeopleReturnVO.setWinPlace((long) index);
                                seapeoplerecord.setLocation((long) index);
                            } else {
                                seapeopleReturnVO.setWinPlace((long) num);
                                seapeoplerecord.setLocation((long) num);
                            }
                        }
                    }
                }
            }
            if (seapeoplerecord.getFixedMultiple() == null) {
                seapeoplerecord.setWinner(0);
                seapeopleReturnVO.setCode(GameConstant.LOSE_CODE);
            } else if (seapeoplerecord.getFixedMultiple() != null) {
                seapeopleReturnVO.setCode(GameConstant.SUCCESS_CODE);
            }
            if (seapeoplerecord.getFixedMultiple() == null) {
                seapeoplerecord.setPrizeCurrency(BigDecimal.valueOf(0.00));
            }
            // TODO 返回位置待确认
//            seapeopleReturnVO.setWinPlace(Long.valueOf(index));
            Date currentDate = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
            String formattedDate = sdf.format(currentDate);
            SeaPeopleDTO seaPeopleDTO = new SeaPeopleDTO(userId, prizeAmount, 1l, temp.getId(), formattedDate, temp);
            rabbitTemplate.convertAndSend(GameRabbitmqConfig.SEAPEOPLE_GAME_QUEUE, seaPeopleDTO);
            seaPool.clear();
            return seapeopleReturnVO;
        } finally {
            lock.unlock();
        }
    }

    /**
     * 判断是否具备游戏条件
     *
     * @param ids
     * @param userId
     * @param prizeAmount
     */
    private void estimateMethod(Long[] ids, Long userId, BigDecimal prizeAmount) {
        // 判断账户余额
        BigDecimal balanceOfAccount = orderService.findCoin(userId);
        // 判断酷币表账户异常
        if (balanceOfAccount == null) {
            throw new DrawException(DrawExceptionCode.ACCOUNT_EXCEPTION);
        }
        if (balanceOfAccount.compareTo(prizeAmount) < 0) {
            throw new DrawException(DrawExceptionCode.COOL_COIN_NOT_SUFFICIENT_FUNDS);
        }
        // 号码异常异常排除
        for (Long id : ids) {
            if (id >= 9) {
                throw new DrawException(DrawExceptionCode.DO_NOT_CHOOSE_MORE_THAN_ONE);
            }
        }
        // 判断是否多选
        if (ids.length > 1) {
            throw new DrawException(DrawExceptionCode.DO_NOT_CHOOSE_MORE_THAN_ONE);
        }
        // 排除不选
        if (ids.length < 1) {
            throw new DrawException(DrawExceptionCode.PLEASE_SELECT_AT_LEAST_ONE);
        }
    }

    /**
     * 持久化
     *
     * @param ids
     * @param seapeoplerecord
     * @param index
     * @param seaPeopleVO
     */
    private Seapeoplerecord RecordToDatabase(Long[] ids, Long userId, BigDecimal prizeAmount, Seapeoplerecord seapeoplerecord, int index, SeaPeopleVO seaPeopleVO) {
        seapeoplerecord.setPositionSelected(Arrays.stream(ids).map(String::valueOf).collect(Collectors.joining(",")));
        seapeoplerecord.setLocation(Long.valueOf(index));
        seapeoplerecord.setConsumption(prizeAmount);
        seapeoplerecord.setWriteMoment(new Date());
        // TODO 测试可取消下面两行的注释
//        seapeoplerecord.setLiveRoomId(258006l);
//        seapeoplerecord.setAnchorId(5l);
        seapeoplerecord.setLiveRoomId(seaPeopleVO.getLiveRoomId());
        seapeoplerecord.setAnchorId(seaPeopleVO.getAnchorId());
        seapeoplerecord.setUserId(userId);
        seapeoplerecordMapper.insertSeapeoplerecord(seapeoplerecord);
        return seapeoplerecord;
    }

    /**
     * 创建奖池
     *
     * @return
     */
    public List<Seapeople> creatPoole() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        List<Seapeople> seapeopleList = seapeopleMapper.selectAll();
        // 将奖励根据自身概率*1000来放到集合中
//        List<Seapeople> multipliedSeaPeople = seapeopleList.stream()
//                .flatMap(seapeople -> {
//                    int probabilityMultiplier = seapeople.getProbability().multiply(new BigDecimal(GameConstant.MULTIPLY_ONE_THOUSAND)).intValue();
//                    return Collections.nCopies(probabilityMultiplier, seapeople).stream();
//                })
//                .collect(Collectors.toList());
        List<Seapeople> multipliedSeaPeople = new ArrayList<>();
        for (Seapeople seapeople : seapeopleList) {
            int probabilityMultiplier = seapeople.getProbability().multiply(BigDecimal.valueOf(GameConstant.MULTIPLY_ONE_THOUSAND)).intValue();
            for (int i = 0; i < probabilityMultiplier; i++) {
                multipliedSeaPeople.add(seapeople);
            }
        }
        // 打乱
        initialize(multipliedSeaPeople);
        // 随机下标取出
        int index = random.nextInt(multipliedSeaPeople.size());
        Seapeople seapeople = multipliedSeaPeople.get(index);
        Seapeople temp = new Seapeople();
        ArrayList<Seapeople> extraSeaPeopleList = new ArrayList<>();
        // 添加8个Seapeople集合
        for (int i = 0; i < GameConstant.SEAPEOPLE_SIZE; i++) {
            extraSeaPeopleList.add(temp);
        }
        // 将有值的添加进去
        extraSeaPeopleList.add(seapeople);
        // 打乱
        initialize(extraSeaPeopleList);
        return extraSeaPeopleList;
    }

    /**
     * 打乱
     *
     * @param seaPool
     */
    private static void initialize(List<Seapeople> seaPool) {
        Collections.shuffle(seaPool);
    }

}
