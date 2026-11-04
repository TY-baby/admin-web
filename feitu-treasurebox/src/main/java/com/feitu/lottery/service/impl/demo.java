//package com.feitu.lottery.service.impl;
//
//import com.feitu.lottery.config.GameRabbitmqConfig;
//import com.feitu.lottery.constant.GameConstant;
//import com.feitu.lottery.domain.GashaponDTO;
//import com.feitu.lottery.domain.GashaponVO;
//import com.feitu.treasurebox.domain.Gashapon;
//import com.feitu.treasurebox.domain.Gashaponguarantee;
//import com.feitu.treasurebox.domain.Gashaponrecord;
//
//import java.math.BigDecimal;
//import java.security.SecureRandom;
//import java.text.SimpleDateFormat;
//import java.util.*;
//import java.util.stream.Collectors;
//
//public class demo {
//
//
//    public List<GashaponVO> openGashaponGame() {
////        log.info("进入扭蛋机开启方法{}");
////        if(redisTemplate.hasKey(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL)){
//////            executor.submit(new Runnable() {
//////                @Override
//////                public void run() {
////            redisCache.deleteObject(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
//////                }
//////            });
//////            executor.shutdown();
////        }
////        if (redisTemplate.hasKey(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL)) {
////            redisTemplate.delete(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
////        }
//        List<GashaponVO> registrar = new ArrayList<>();
//        Boolean originalKey = redisTemplate.hasKey(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        Boolean eggKey = redisTemplate.hasKey(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
////        log.info("查询key{}", originalKey, eggKey);
//        List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
//        if (!originalKey & !eggKey) {
//            if (gashaponrecords.size() == 0) {
////            GashaponVO gashaponVO = new GashaponVO();
//                SecureRandom secureRandom = new SecureRandom();
//                Long randomIndex = (long) (secureRandom.nextInt(8) + 1);
//                Gashapon gashapon = gashaponMapper.selectGashaponById(randomIndex);
//                Gashaponrecord gashaponrecord = new Gashaponrecord();
//                gashaponrecord.setLuckGashapon(gashapon.getId());
//                gashaponrecord.setBatchNum(snowBatchNum);
//                gashaponrecord.setWriteMoment(new Date());
//                gashaponrecord.setWinner(2);
//                gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
//                return registrar;
//            } else {
//                return registrar;
//            }
//        }
////        if (!originalKey && !eggKey) {
////                List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
////                for (Gashaponrecord gashaponrecord : gashaponrecords) {
////                    GashaponVO gashaponVO = new GashaponVO();
////                    gashaponVO.setGashapons(gashaponVO.getGashapons());
////                    gashaponVO.setBonus(gashaponrecord.getPrizeCurrency());
////                    gashaponVO.setBatchNum(gashaponrecord.getBatchNum());
////                    gashaponVO.setLuckGashapon(gashaponrecord.getLuckGashapon());
////                    Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
////                    gashaponVO.setPic(gashapon.getPic());
////                    if (gashaponrecord.getWinner() == 1) {
////                        gashaponVO.setCode(GameConstant.SUCCESS_CODE);
////                    } else if (gashaponrecord.getWinner() == 0) {
////                        gashaponVO.setCode(GameConstant.LOSE_CODE);
////                    }
////                    gashaponVO.setUserId(gashaponrecord.getUserId());
////                    registrar.add(gashaponVO);
////                }
////                return registrar;
////            }
//        List<GashaponDTO> gashaponDTOS = redisCache.getCacheList(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
//        List<GashaponDTO> redisGashaponDTOS = redisCache.getCacheList(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        // 计算实际收益
////        BigDecimal amount = screenUserPirze();
//        Date currentDate = new Date();
//        String sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(currentDate);
//        // 先扣款，扣完款再执行游戏逻辑
//        List<Gashapon> gashapons = gashaponMapper.selectAll();
//        // 判断玩家们是否有全选扭蛋
//        boolean isInclude = gashaponDTOS.stream()
//                .allMatch(dto -> dto.getGashapon().size() == 8);
//        Optional<Gashapon> cheapestGashapon = null;
//        // 全部扭蛋是否被全选，如果被全选则选取出奖最低的扭蛋，如果没有则选择没有被选择的扭蛋
//        // 全选
//        if (isInclude) {
//            List<Gashapon> allGashapons = gashaponDTOS.stream()
//                    .flatMap(gashaponDTO -> gashaponDTO.getGashapon().stream())
//                    .collect(Collectors.toList());
//            // 找出价格最低的 Gashapon 对象
//            cheapestGashapon = allGashapons.stream()
//                    .min(Comparator.comparing(gashapon ->
//                            gashapon.getOriginalDefined() * gashapon.getUserDefined().doubleValue()));
//            // 没有全选
//        } else {
//            Set<Long> selectedGashaponIds = new HashSet<>();
//            gashaponDTOS.forEach(dto -> dto.getGashapon().forEach(gashapon ->
//                    selectedGashaponIds.add(gashapon.getId())));
//            for (GashaponDTO gashaponDTO : gashaponDTOS) {
//                if (selectedGashaponIds.size() == 8) {
//                    break;
//                } else {
//                    for (Gashapon gashapon : gashaponDTO.getGashapon()) {
//                        if (selectedGashaponIds.size() == 8) {
//                            break;
//                        } else {
//                            selectedGashaponIds.add(gashapon.getId());
//                        }
//                    }
//                }
//            }
//            cheapestGashapon = gashapons.stream()
//                    .filter(gashapon -> !selectedGashaponIds.contains(gashapon.getId()))
//                    .findFirst();
//            // 找出玩家没有选择的扭蛋
////            cheapestGashapon = gashapons.stream()
////                    .filter(gashapon -> !selectedGashaponIds.contains(gashapon.getId()))
////                    .min(Comparator.comparing(gashapon ->
////                            gashapon.getUserDefined().multiply(BigDecimal.valueOf(gashapon.getOriginalDefined()))));
//        }
//        // 中奖扭蛋
//        Gashapon LuckGash = new Gashapon();
////        log.info("判断是否存在{}", cheapestGashapon);
//        if (cheapestGashapon.isPresent()) {
//            LuckGash = gashaponMapper.selectGashaponById(cheapestGashapon.get().getId());
//        } else {
//            Map<Long, BigDecimal> gashaponTotals = new HashMap<>();
//            for (GashaponDTO dto : gashaponDTOS) {
//                for (Gashapon gashapon : dto.getGashapon()) {
//                    // 累计每种扭蛋类型的价格
//                    gashaponTotals.merge(gashapon.getId(),
//                            gashapon.getUserDefined().multiply(BigDecimal.valueOf(gashapon.getOriginalDefined())),
//                            BigDecimal::add);
//                }
//            }
//            Map.Entry<Long, BigDecimal> cheapestTypeEntry = gashaponTotals.entrySet()
//                    .stream()
//                    .min(Map.Entry.comparingByValue())
//                    .orElse(null);
//            Long key = cheapestTypeEntry.getKey();
//            LuckGash = gashaponMapper.selectGashaponById(key);
//        }
//        redisCache.deleteObject(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
//        redisCache.deleteObject(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        List<GashaponDTO> winDtos = new ArrayList<>();
//        Collections.shuffle(gashaponDTOS);
////        Gashapon gashapon1 = gashaponMapper.selectGashaponById(LuckGash.getId());
//        while (gashaponDTOS.size() > 0) {
//            if (gashaponDTOS.size() <= 0) {
//                break;
//            }
//            Collections.shuffle(gashaponDTOS);
//            Iterator<GashaponDTO> iterator = gashaponDTOS.iterator();
//            while (iterator.hasNext()) {
//                GashaponDTO dto = iterator.next();
//                List<Gashapon> gashapon = dto.getGashapon();
//                for (Gashapon gash : gashapon) {
//                    // 中奖
//                    if (gash.getId() == LuckGash.getId() && gash.getUserDefined().compareTo(BigDecimal.ZERO) != 0) {
//                        GashaponVO gashaponVO = new GashaponVO();
////                        gashaponVO.setRoomId(dto.getRoomId());
//                        gashaponVO.setBatchNum(snowBatchNum);
//                        gashaponVO.setCode(GameConstant.SUCCESS_CODE);
//                        gashaponVO.setLuckGashapon(LuckGash.getId());
//                        gashaponVO.setUserId(dto.getUserId());
//                        gashaponVO.setPic(LuckGash.getPic());
//                        gashaponVO.setUserId(dto.getUserId());
//                        BigDecimal multiply = gash.getUserDefined().multiply(BigDecimal.valueOf(gash.getOriginalDefined()));
//                        BigDecimal bigDecimal = gashapon.stream()
//                                .map(Gashapon::getUserDefined)
//                                .reduce(BigDecimal.ZERO, BigDecimal::add);
//                        gashaponVO.setPayment(bigDecimal);
//                        gashaponVO.setGashapons(dto.getGashapon());
//                        gashaponVO.setBonus(multiply);
//                        winDtos.add(dto);
//                        registrar.add(gashaponVO);
//                        // 奖金
//                        Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(dto.getUserId(), snowBatchNum);
//                        orderService.editCoin(dto.getUserId(), multiply, 2l, gashaponrecord.getId(), sdf);
//                        break;
//                    }
//                }
//                iterator.remove();
//                if (gashaponDTOS.size() == 0) {
//                    break;
//                }
//            }
//        }
//        // 未中奖构建
//        List<GashaponDTO> loseDtos = redisGashaponDTOS.stream()
//                .filter(dto -> !winDtos.contains(dto))
//                .collect(Collectors.toList());
//        for (GashaponDTO loseDto : loseDtos) {
//            GashaponVO vo = new GashaponVO();
//            vo.setUserId(loseDto.getUserId());
//            vo.setGashapons(loseDto.getGashapon());
//            vo.setLuckGashapon(LuckGash.getId());
//            vo.setBatchNum(snowBatchNum);
//            vo.setBonus(BigDecimal.valueOf(0.00));
//            vo.setCode(GameConstant.LOSE_CODE);
////            vo.setRoomId(loseDto.getRoomId());
//            BigDecimal bigDecimal = loseDto.getGashapon().stream()
//                    .map(Gashapon::getUserDefined)
//                    .reduce(BigDecimal.ZERO, BigDecimal::add);
//            vo.setPayment(bigDecimal);
//            vo.setPic(LuckGash.getPic());
//            vo.setUserId(loseDto.getUserId());
//            registrar.add(vo);
//        }
////        redisTemplate.opsForList().rightPush(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL, registrar);
//        redisCache.setCacheList(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL, registrar);
//        rabbitTemplate.convertAndSend(GameRabbitmqConfig.GASHAPON_MACHINE_QUEUE, registrar);
////
//        List<GashaponVO> cacheList = redisCache.getCacheList(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
////        log.info("临时数据{}", cacheList);
//        return registrar;
//    }
//public List<GashaponVO> openGashaponGame() {
////        log.info("进入扭蛋机开启方法{}");
////        if(redisTemplate.hasKey(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL)){
//////            executor.submit(new Runnable() {
//////                @Override
//////                public void run() {
////            redisCache.deleteObject(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
//////                }
//////            });
//////            executor.shutdown();
////        }
////        if (redisTemplate.hasKey(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL)) {
////            redisTemplate.delete(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
////        }
//        List<GashaponVO> registrar = new ArrayList<>();
//        Boolean originalKey = redisTemplate.hasKey(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        Boolean eggKey = redisTemplate.hasKey(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
////        log.info("查询key{}", originalKey, eggKey);
//        List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
//        if (!originalKey & !eggKey) {
//        if (gashaponrecords.size() == 0) {
////            GashaponVO gashaponVO = new GashaponVO();
//        SecureRandom secureRandom = new SecureRandom();
//        Long randomIndex = (long) (secureRandom.nextInt(8) + 1);
//        Gashapon gashapon = gashaponMapper.selectGashaponById(randomIndex);
//        Gashaponrecord gashaponrecord = new Gashaponrecord();
//        gashaponrecord.setLuckGashapon(gashapon.getId());
//        gashaponrecord.setBatchNum(snowBatchNum);
//        gashaponrecord.setWriteMoment(new Date());
//        gashaponrecord.setWinner(2);
//        gashaponrecordMapper.insertGashaponrecord(gashaponrecord);
//        return registrar;
//        } else {
//        return registrar;
//        }
//        }
////        if (!originalKey && !eggKey) {
////                List<Gashaponrecord> gashaponrecords = gashaponrecordMapper.selectByBatchNum(snowBatchNum);
////                for (Gashaponrecord gashaponrecord : gashaponrecords) {
////                    GashaponVO gashaponVO = new GashaponVO();
////                    gashaponVO.setGashapons(gashaponVO.getGashapons());
////                    gashaponVO.setBonus(gashaponrecord.getPrizeCurrency());
////                    gashaponVO.setBatchNum(gashaponrecord.getBatchNum());
////                    gashaponVO.setLuckGashapon(gashaponrecord.getLuckGashapon());
////                    Gashapon gashapon = gashaponMapper.selectGashaponById(gashaponrecord.getLuckGashapon());
////                    gashaponVO.setPic(gashapon.getPic());
////                    if (gashaponrecord.getWinner() == 1) {
////                        gashaponVO.setCode(GameConstant.SUCCESS_CODE);
////                    } else if (gashaponrecord.getWinner() == 0) {
////                        gashaponVO.setCode(GameConstant.LOSE_CODE);
////                    }
////                    gashaponVO.setUserId(gashaponrecord.getUserId());
////                    registrar.add(gashaponVO);
////                }
////                return registrar;
////            }
//        List<GashaponDTO> gashaponDTOS = redisCache.getCacheList(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
//        List<GashaponDTO> redisGashaponDTOS = redisCache.getCacheList(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        // 计算实际收益
////        BigDecimal amount = screenUserPirze();
//        Date currentDate = new Date();
//        String sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND).format(currentDate);
//        // 先扣款，扣完款再执行游戏逻辑
//        List<Gashapon> gashapons = gashaponMapper.selectAll();
//        // 判断玩家们是否有全选扭蛋
//        boolean isInclude = gashaponDTOS.stream()
//        .allMatch(dto -> dto.getGashapon().size() == 8);
//        Optional<Gashapon> cheapestGashapon = null;
//        // 全部扭蛋是否被全选，如果被全选则选取出奖最低的扭蛋，如果没有则选择没有被选择的扭蛋
//        // 全选
//        if (isInclude) {
//        List<Gashapon> allGashapons = gashaponDTOS.stream()
//        .flatMap(gashaponDTO -> gashaponDTO.getGashapon().stream())
//        .collect(Collectors.toList());
//        // 找出价格最低的 Gashapon 对象
//        cheapestGashapon = allGashapons.stream()
//        .min(Comparator.comparing(gashapon ->
//        gashapon.getOriginalDefined() * gashapon.getUserDefined().doubleValue()));
//        // 没有全选
//        } else {
//        Set<Long> selectedGashaponIds = new HashSet<>();
//        gashaponDTOS.forEach(dto -> dto.getGashapon().forEach(gashapon ->
//        selectedGashaponIds.add(gashapon.getId())));
//        for (GashaponDTO gashaponDTO : gashaponDTOS) {
//        if (selectedGashaponIds.size() == 8) {
//        break;
//        } else {
//        for (Gashapon gashapon : gashaponDTO.getGashapon()) {
//        if (selectedGashaponIds.size() == 8) {
//        break;
//        } else {
//        selectedGashaponIds.add(gashapon.getId());
//        }
//        }
//        }
//        }
//        cheapestGashapon = gashapons.stream()
//        .filter(gashapon -> !selectedGashaponIds.contains(gashapon.getId()))
//        .findFirst();
//        // 找出玩家没有选择的扭蛋
////            cheapestGashapon = gashapons.stream()
////                    .filter(gashapon -> !selectedGashaponIds.contains(gashapon.getId()))
////                    .min(Comparator.comparing(gashapon ->
////                            gashapon.getUserDefined().multiply(BigDecimal.valueOf(gashapon.getOriginalDefined()))));
//        }
//        // 中奖扭蛋
//        Gashapon LuckGash = new Gashapon();
////        log.info("判断是否存在{}", cheapestGashapon);
//        if (cheapestGashapon.isPresent()) {
//        LuckGash = gashaponMapper.selectGashaponById(cheapestGashapon.get().getId());
//        } else {
//        Map<Long, BigDecimal> gashaponTotals = new HashMap<>();
//        for (GashaponDTO dto : gashaponDTOS) {
//        for (Gashapon gashapon : dto.getGashapon()) {
//        // 累计每种扭蛋类型的价格
//        gashaponTotals.merge(gashapon.getId(),
//        gashapon.getUserDefined().multiply(BigDecimal.valueOf(gashapon.getOriginalDefined())),
//        BigDecimal::add);
//        }
//        }
//        Map.Entry<Long, BigDecimal> cheapestTypeEntry = gashaponTotals.entrySet()
//        .stream()
//        .min(Map.Entry.comparingByValue())
//        .orElse(null);
//        Long key = cheapestTypeEntry.getKey();
//        LuckGash = gashaponMapper.selectGashaponById(key);
//        }
//        redisCache.deleteObject(GameConstant.EGG_TWISTING_MACHINE_PRIZE_POOL);
//        redisCache.deleteObject(GameConstant.ORIGINAL_EGG_TWISTING_MACHINE_PRIZE_POOL);
//        List<GashaponDTO> winDtos = new ArrayList<>();
//        Collections.shuffle(gashaponDTOS);
////        Gashapon gashapon1 = gashaponMapper.selectGashaponById(LuckGash.getId());
//        while (gashaponDTOS.size() > 0) {
//        if (gashaponDTOS.size() <= 0) {
//        break;
//        }
//        Collections.shuffle(gashaponDTOS);
//        Iterator<GashaponDTO> iterator = gashaponDTOS.iterator();
//        while (iterator.hasNext()) {
//        GashaponDTO dto = iterator.next();
//        List<Gashapon> gashapon = dto.getGashapon();
//        for (Gashapon gash : gashapon) {
//        // 中奖
//        if (gash.getId() == LuckGash.getId() && gash.getUserDefined().compareTo(BigDecimal.ZERO) != 0) {
//        GashaponVO gashaponVO = new GashaponVO();
////                        gashaponVO.setRoomId(dto.getRoomId());
//        gashaponVO.setBatchNum(snowBatchNum);
//        gashaponVO.setCode(GameConstant.SUCCESS_CODE);
//        gashaponVO.setLuckGashapon(LuckGash.getId());
//        gashaponVO.setUserId(dto.getUserId());
//        gashaponVO.setPic(LuckGash.getPic());
//        gashaponVO.setUserId(dto.getUserId());
//        BigDecimal multiply = gash.getUserDefined().multiply(BigDecimal.valueOf(gash.getOriginalDefined()));
//        BigDecimal bigDecimal = gashapon.stream()
//        .map(Gashapon::getUserDefined)
//        .reduce(BigDecimal.ZERO, BigDecimal::add);
//        gashaponVO.setPayment(bigDecimal);
//        gashaponVO.setGashapons(dto.getGashapon());
//        gashaponVO.setBonus(multiply);
//        winDtos.add(dto);
//        registrar.add(gashaponVO);
//        // 奖金
//        Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(dto.getUserId(), snowBatchNum);
//        orderService.editCoin(dto.getUserId(), multiply, 2l, gashaponrecord.getId(), sdf);
//        break;
//        }
//        }
//        iterator.remove();
//        if (gashaponDTOS.size() == 0) {
//        break;
//        }
//        }
//        }
//        BigDecimal poolPrize = screenUserPirze();
//        BigDecimal poolPrizeSum = redisCache.getCacheObject(GameConstant.GASHAPON_POOL_PRIZE_FOREVER);
//        poolPrizeSum = poolPrizeSum.add(poolPrize);
//        // 未中奖构建
//        List<GashaponDTO> loseDtos = redisGashaponDTOS.stream()
//        .filter(dto -> !winDtos.contains(dto))
//        .collect(Collectors.toList());
//        for (GashaponDTO loseDto : loseDtos) {
//        GashaponVO vo = new GashaponVO();
//        Gashaponguarantee gashaponguarantee = gashaponguaranteeMapper.selectByUserId(loseDto.getUserId());
//        if (gashaponguarantee == null) {
//        Gashaponguarantee guarantee = new Gashaponguarantee();
//        guarantee.setUserId(loseDto.getUserId());
//        guarantee.setMinimumGuarantee(0l);
//        gashaponguaranteeMapper.insertGashaponguarantee(guarantee);
//        vo.setUserId(loseDto.getUserId());
//        vo.setGashapons(loseDto.getGashapon());
//        vo.setLuckGashapon(LuckGash.getId());
//        vo.setBatchNum(snowBatchNum);
//        vo.setBonus(BigDecimal.valueOf(0.00));
//        vo.setCode(GameConstant.LOSE_CODE);
//        BigDecimal bigDecimal = loseDto.getGashapon().stream()
//        .map(Gashapon::getUserDefined)
//        .reduce(BigDecimal.ZERO, BigDecimal::add);
//        vo.setPayment(bigDecimal);
//        vo.setPic(LuckGash.getPic());
//        vo.setUserId(loseDto.getUserId());
//        registrar.add(vo);
//        } else {
//        // 有保底记录并且达到保底要求
//        if (gashaponguarantee.getMinimumGuarantee()
//        == GameConstant.MINIMUM_GUARANTEE_TIMES_OF_EGG_TWISTING_MACHINE
//        || gashaponguarantee.getMinimumGuarantee()
//        .equals(GameConstant.MINIMUM_GUARANTEE_TIMES_OF_EGG_TWISTING_MACHINE)) {
//        // TODO 保底抽奖机制
//        // 保底次数初始化
//        gashaponguarantee.setMinimumGuarantee(0l);
//        gashaponguaranteeMapper.updateGashaponguarantee(gashaponguarantee);
//        List<Gashapon> gashapon = loseDto.getGashapon();
//        Gashapon maxPriceGashapon = null;
//        BigDecimal maxPrice = BigDecimal.ZERO;
//        // 选择该玩家中奖最多的出奖
//        for (Gashapon g : gashapon) {
//        BigDecimal price = g.getUserDefined().multiply(BigDecimal.valueOf(g.getOriginalDefined()));
//        if (price.compareTo(maxPrice) > 0) {
//        maxPrice = price;
//        maxPriceGashapon = g;
//        }
//        }
//        gashapon.add(LuckGash);
//        vo.setUserId(loseDto.getUserId());
//        vo.setGashapons(gashapon);
//        vo.setPic(LuckGash.getPic());
//        vo.setCode(GameConstant.SUCCESS_CODE);
//        BigDecimal bigDecimal = loseDto.getGashapon().stream()
//        .map(Gashapon::getUserDefined)
//        .reduce(BigDecimal.ZERO, BigDecimal::add);
//        vo.setPayment(bigDecimal);
//        vo.setBatchNum(snowBatchNum);
//        vo.setLuckGashapon(LuckGash.getId());
//        Gashaponrecord gashaponrecord = gashaponrecordMapper.selectGashaponByUserId(loseDto.getUserId(), snowBatchNum);
//        String positionSelected = gashaponrecord.getPositionSelected();
//        positionSelected = positionSelected + "," + String.valueOf(LuckGash.getId());
//        gashaponrecord.setPositionSelected(positionSelected);
//        BigDecimal bouns = maxPriceGashapon.getUserDefined().multiply(BigDecimal.valueOf(maxPriceGashapon.getOriginalDefined()));
//        if (poolPrizeSum.compareTo(bouns) >= 0.00) {
//        poolPrizeSum.subtract(bouns);
//        }
//        orderService.editCoin(loseDto.getUserId(), bouns, 2l, gashaponrecord.getId(), sdf);
//        vo.setBonus(bouns);
//        gashaponrecordMapper.updateGashaponrecord(gashaponrecord);
//        registrar.add(vo);
//        } else {
//        // 有保底记录但是没有达到保底要求
//        Long minimumGuarantee = gashaponguarantee.getMinimumGuarantee();
//        gashaponguarantee.setMinimumGuarantee(++minimumGuarantee);
//        gashaponguaranteeMapper.updateGashaponguarantee(gashaponguarantee);
//        vo.setUserId(loseDto.getUserId());
//        vo.setGashapons(loseDto.getGashapon());
//        vo.setLuckGashapon(LuckGash.getId());
//        vo.setBatchNum(snowBatchNum);
//        vo.setBonus(BigDecimal.valueOf(0.00));
//        vo.setCode(GameConstant.LOSE_CODE);
//        BigDecimal bigDecimal = loseDto.getGashapon().stream()
//        .map(Gashapon::getUserDefined)
//        .reduce(BigDecimal.ZERO, BigDecimal::add);
//        vo.setPayment(bigDecimal);
//        vo.setPic(LuckGash.getPic());
//        vo.setUserId(loseDto.getUserId());
//        registrar.add(vo);
//        }
//        }
//        }
////        redisTemplate.opsForList().rightPush(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL, registrar);
//        redisCache.setCacheList(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL, registrar);
//        rabbitTemplate.convertAndSend(GameRabbitmqConfig.GASHAPON_MACHINE_QUEUE, registrar);
//        redisCache.setCacheObject(GameConstant.GASHAPON_POOL_PRIZE_FOREVER,poolPrizeSum);
////
//        List<GashaponVO> cacheList = redisCache.getCacheList(GameConstant.REGISTER_EGG_TWISTING_MACHINE_PRIZE_POOL);
////        log.info("临时数据{}", cacheList);
//        return registrar;
//        }
//
//}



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
//            Plcaedetalis[] positions = new Plcaedetalis[GameConstant.TOTAL_POSITIONS];
//            ThreadLocalRandom random = ThreadLocalRandom.current();
//            // 打乱
//            initialize(positions);
//            Magicprize prize = new Magicprize();
//            // 设置奖品
//            prize.setPrizeCurrency(prizeAmount.multiply(BigDecimal.valueOf(GameConstant.EARNINGS_MULTIPLYING_POWER)));
//            prize.setBubble(bubbleMessage);
//            // 生成一个范围为13以内的随机下标
//            int winningPosition = random.nextInt(GameConstant.TOTAL_POSITIONS);
////            int winningPosition = 0;
//            // 把礼物放到positions集合的随机下标位置
//            positions[winningPosition].setMagicprize(prize);
//            Magicrecord magicrecord = getMagicrecord(ids, prizeAmount, loginUser, positions, winningPosition, magicParmVO);
////            Magicrecord temp = magicrecordMapper.selectMagicrecordById(magicrecord.getId());
//            for (Long id : ids) {
//                // 如果随机下标+1和玩家所选择的id一样则表示中奖，因为数组是从0开始
//                if (winningPosition == id) {
//                    // 构建时间参数
//                    Date currentDate = new Date();
//                    SimpleDateFormat sdf = new SimpleDateFormat(GameConstant.YEAR_MONTH_DAY_HOUR_MIN_SECOND);
//                    String formattedDate = sdf.format(currentDate);
//                    MagicDTO dto = new MagicDTO(loginUser.getUserId(), positions[winningPosition].getMagicprize().getPrizeCurrency(), 2l, magicrecord.getId(), formattedDate, magicrecord);
////                    orderService.editCoin(loginUser.getUserId(),positions[winningPosition].getMagicprize().getPrizeCurrency(),2l,magicrecord.getId(),formattedDate);
////                    orderService.editCoin(loginUser.getUserId(),prizeAmount.multiply(new BigDecimal(ids.length)),1l, magicrecord.getId(),formattedDate);
//                    // 中奖的话通过消息得到酷币奖金
//                    rabbitTemplate.convertAndSend(GameRabbitmqConfig.MAGIC_GAME_QUEUE, dto);
//                    magicrecord.setType(0);
//                    magicrecord.setWinner(1);
//                } else {
//                    magicrecord.setWinner(0);
//                    magicrecord.setBubble(positions[winningPosition].getMagicprize().getBubble());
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
//                mgaicVO.setPrizeCurrency(positions[winningPosition].getMagicprize().getPrizeCurrency());
////                mgaicVO.setWinPlace(Long.valueOf(winningPosition) + 1);
//                mgaicVO.setWinPlace(Long.valueOf(winningPosition));
//                mgaicVO.setCode(GameConstant.SUCCESS_CODE);
//            } else {
//                mgaicVO.setCode(GameConstant.LOSE_CODE);
//                magicrecord.setPrizeCurrency(new BigDecimal(0));
//                mgaicVO.setPrizeCurrency(new BigDecimal(0));
//                if (winningPosition > 10) {
//                    // 返回随机下标大于10的处理后的中奖位置
//                    Long tempResult = findMissingNumber(ids);
////                    mgaicVO.setWinPlace(Long.valueOf(tempResult) + 1);
//                    mgaicVO.setWinPlace(tempResult);
//                    // 返回没中奖，中奖位置超过10之后我们给定的位置图片
//                    Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(tempResult);
//                    mgaicVO.setPic(plcaedetalis.getPlacePic());
//                    mgaicVO.setName(plcaedetalis.getPlcae());
////                    magicrecord.setNowPlace((long) (tempResult + 1));
//                    magicrecord.setNowPlace(tempResult);
//                } else {
//                    // 返回没中奖，中奖位置在1到10之内的位置图片
//                    if(winningPosition == 0){
//                        Set<Long> numbers = new HashSet<>(Arrays.asList(1l,2l,3l,4l,5l,6l,7l,8l,9l,10l));
//                        for (Long id : ids) {
//                            numbers.remove(id);
//                        }
//                        Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(Long.valueOf(numbers.iterator().next()));
//                        mgaicVO.setPic(plcaedetalis.getPlacePic());
//                        mgaicVO.setName(plcaedetalis.getPlcae());
//                        magicrecord.setNowPlace(numbers.iterator().next());
//                        mgaicVO.setWinPlace(numbers.iterator().next());
//                    }else {
//                        magicrecord.setNowPlace((long) (winningPosition));
//                        Plcaedetalis plcaedetalis = plcaedetalisMapper.selectPlcaedetalisById(Long.valueOf(winningPosition));
//                        mgaicVO.setPic(plcaedetalis.getPlacePic());
//                        mgaicVO.setName(plcaedetalis.getPlcae());
//                        mgaicVO.setWinPlace(Long.valueOf(winningPosition));
//                    }
//                }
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
//            reset(positions);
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
//     * @param positions:玩家选择牌面集合
//     * @param winningPosition:中奖位置
//     * @param magicParmVO:
//     *                    ids:玩家选择牌面集合
//     *                    liveRoomId:房间id
//     *                    anchorId:主播id
//     * @return
//     */
//    private Magicrecord getMagicrecord(Long[] ids, BigDecimal prizeAmount, LoginUser loginUser, Plcaedetalis[] positions, int winningPosition, MagicParmVO magicParmVO) {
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
//        magicrecord.setBubble(positions[winningPosition].getMagicprize().getBubble());
//        magicrecord.setPrizeCurrency(positions[winningPosition].getMagicprize().getPrizeCurrency());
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
