package com.feitu.broadcast.service.es.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.es.BroadcastAnchorEs;
import com.feitu.broadcast.domain.es.BroadcastRoomEs;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.mapper.BroadcastMemberMapper;
import com.feitu.broadcast.rest.RoomRest;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.es.ESSearchService;
import com.feitu.broadcast.utils.ResultUtiles;
import com.feitu.common.annotation.MyDocument;
import com.feitu.common.annotation.MyField;
import com.feitu.common.utils.ConversionTypeUtiles;
import com.feitu.common.utils.SecurityUtils;
import com.feitu.common.utils.bean.MyBeanUtils;
import com.feitu.common.utils.redis.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.reflections.Reflections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.feitu.broadcast.constant.CURDConstant.DELETE;
import static com.feitu.common.constant.NumberConstant.*;
import static com.feitu.common.constant.ESconstant.*;
import static com.feitu.common.constant.RedisKeyConstant.*;

/**
 * es搜索功能serviceImpl层
 *
 * @author LJ
 * @date 2023/11/29
 */
@Service
@Slf4j
public class ESSearchServiceImpl implements ESSearchService {
    @Autowired
    private BroadcastMemberMapper broadcastMemberMapper;
    @Autowired
    private RedisUtils redisUtils;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    @Autowired
    private RoomRest roomRest;
    @Autowired
    private RestHighLevelClient client;
    @Autowired
    private ESSearchService esSearchService;
    @Value("${spring.elasticsearch.custom.enable-es-creates-auto}")
    private Boolean enableESCreatesAuto;

    @Override
    public Map<String, Object> searchAll(String search, String category) throws IOException {

        Map<String, Object> map = new HashMap<>();
        //写入历史记录
        String key = HIST_SEARCH + SecurityUtils.getUserId();
        HashSet<String> set = (HashSet) redisUtils.get(key);
        LinkedHashSet<String> list;
        if (set == null) list = new LinkedHashSet<>();
        else list = new LinkedHashSet<>(set);
        list.add(search);
        if (list.size() > 10) {
            String oldestData = list.iterator().next();
            list.remove(oldestData);
        }
        redisUtils.set(key, list);
        //判断是否使用es搜索
        enableESCreatesAuto=false;
        if (enableESCreatesAuto) {
            Reflections reflections = new Reflections(PACKAGE_PATH);
            ObjectMapper mapper = new ObjectMapper();
            List<BroadcastAnchorEs> anchorList = new ArrayList<>();
            List<BroadcastRoomEs> roomList = new ArrayList<>();
            Set<Class<?>> classes = reflections.getTypesAnnotatedWith(MyDocument.class);
            List<String> collect = classes.stream().map(cla -> {
                Field[] fields = cla.getDeclaredFields();
                return Arrays.stream(fields).filter(field -> {
                    if (field.isAnnotationPresent(MyField.class))
                        return field.getAnnotation(MyField.class).index();
                    return false;
                })
                        .map(field -> field.getName()).collect(Collectors.toList());
            }).flatMap(List::stream).collect(Collectors.toList());
            if (!collect.isEmpty()) {
                String[] arr = collect.toArray(new String[0]);
                SearchRequest request = new SearchRequest();
                if (ZERO_STRING.equals(category)) request.indices(BROADCAST_ANCHOR, BROADCAST_ROOM);
                if (ONE_STRING.equals(category)) request.indices(BROADCAST_ANCHOR);
                if (TWO_STRING.equals(category)) request.indices(BROADCAST_ROOM);
                SearchSourceBuilder builder = new SearchSourceBuilder();
                //一个关键词匹配多个属性
                builder.query(QueryBuilders.multiMatchQuery(search, arr));
                request.source(builder);
                SearchResponse response = client.search(request, RequestOptions.DEFAULT);
                SearchHit[] hits = response.getHits().getHits();

                for (SearchHit hit : hits) {
                    String index = hit.getIndex();
                    String json = hit.getSourceAsString();
                    if (BROADCAST_ANCHOR.equals(index)) anchorList.add(mapper.readValue(json, BroadcastAnchorEs.class));
                    if (BROADCAST_ROOM.equals(index)) roomList.add(mapper.readValue(json, BroadcastRoomEs.class));
                }
            }
            map.put("room", roomList);
            map.put("anchor", anchorList);
        } else {

            if (ONE_STRING.equals(category) || ZERO_STRING.equals(category)) {
                List<BroadcastAnchorEs> byUserInfo = this.findByUserInfo(search, null);
                map.put("anchor", byUserInfo);
            }
            if (TWO_STRING.equals(category) || ZERO_STRING.equals(category)) {
                List<BroadcastRoomVo> roomArr = broadcastRoomService.selectBroadcastRoomList(new BroadcastRoomDto(ZERO_STRING, search));
                //计算人气
                roomArr.stream().forEach(l->{
                    //访客累计数
//                    Object hget = redisUtils.hget(String.format(ROOM_COUNT, l.getDebutLogId()), VISITOR_NUMBER);
                    List<Integer> arr = null;
                    try {
                        arr = roomRest.describeUserNum(l.getRoomId());
                    } catch (Exception e) {
                    log.info("获取房间在线人数失败");
                    }
                    int hget =ZERO;
                    if (arr!=null && arr.size()!=ZERO )
                        hget=arr.get(ZERO);
                    //获取礼物数
                    Object gift = redisUtils.hget(String.format(ROOM_COUNT,l.getDebutLogId()), GIFT_NUMBER);
                    int g= gift==null?ZERO: ConversionTypeUtiles.getBigDecimal(gift).intValue() ;
                    int i = Math.addExact(Math.multiplyExact(hget, TWO), g);
                    l.setDebutActivePop(i);
                 });
                map.put("room", MyBeanUtils.entityListToVOList(roomArr, BroadcastRoomEs.class));
            }
        }
        return map;
    }

    /**
     * 历史搜索
     *
     * @return
     */
    @Override
    public List<String> searchByLive() {
        String key = HIST_SEARCH + SecurityUtils.getUserId();
        HashSet<String> set = (HashSet<String>) redisUtils.get(key);
        LinkedHashSet<String> list;
        if (set == null) list = new LinkedHashSet<>();
        else list = new LinkedHashSet<>(set);
        return list.stream().collect(Collectors.toList());
    }

    /**
     * 历史搜索
     *
     * @return
     */
    public int clearLive() {
        String key = HIST_SEARCH + SecurityUtils.getUserId();
        return ResultUtiles.resultNumber(redisUtils.delete(key), DELETE);
    }

    @Override
    public Map<String, Object> historyBrowsing(String search) {

        return null;
    }

    /**
     * 获取所有主播
     */
    @Override
    public List<BroadcastAnchorEs> findByUserInfo(String search, Long userId) {
        List<BroadcastAnchorEs> list = broadcastMemberMapper.findByUserInfo(search, userId);
        if (list.size()==ONE) return list;
        List<BroadcastAnchorEs> collect = list.stream().sorted((o1, o2) -> {
                    //根据开播和未开播排序
                    int val = o1.getDebutStatus() - o2.getDebutStatus();
                    // 根据厅播和个播排序
                    if (val == ZERO && ONE_STRING.equals(o2.getRoomType())) {
                        return NEGATIVE_ONE;
                    }
                    return val;
                }).filter(distinctByKey(BroadcastAnchorEs::getUserId))
                .collect(Collectors.toList());
        return collect;

    }
    static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }


}
