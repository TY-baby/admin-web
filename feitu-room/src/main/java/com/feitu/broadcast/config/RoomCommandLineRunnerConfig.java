package com.feitu.broadcast.config;

import com.feitu.broadcast.domain.dto.BroadcastRoomDto;
import com.feitu.broadcast.domain.es.BroadcastAnchorEs;
import com.feitu.broadcast.domain.es.BroadcastRoomEs;
import com.feitu.broadcast.domain.vo.BroadcastRoomVo;
import com.feitu.broadcast.service.IBroadcastRoomService;
import com.feitu.broadcast.service.es.ESSearchService;
import com.feitu.broadcast.utils.ESUtiles;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.client.RestHighLevelClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.feitu.common.constant.NumberConstant.ZERO_STRING;

/**
 * 初始化es房间信息查询
 *
 * @author LJ
 * @date 2023/11/29
 */
@Component
@Slf4j
@Order(2)
public class RoomCommandLineRunnerConfig implements CommandLineRunner {
    @Autowired
    private RestHighLevelClient client;
    @Autowired
    private ESSearchService esSearchService;
    @Autowired
    private IBroadcastRoomService broadcastRoomService;
    @Value("${spring.elasticsearch.custom.enable-es-creates-auto}")
    private Boolean enableESCreatesAuto;
    @Autowired
    private ESUtiles esUtiles;

    @Override
    public void run(String... args) throws Exception {
        enableESCreatesAuto = false;
        if (enableESCreatesAuto) {
            log.info("初始化es直播信息");
            //写入数据到es
            List<BroadcastRoomVo> list = broadcastRoomService.selectBroadcastRoomList(new BroadcastRoomDto(ZERO_STRING, null));
            esUtiles.addEsInfo(list, new BroadcastRoomEs());

            log.info("初始化es主播信息");
            //写入数据到es
            List<BroadcastAnchorEs> byUserInfo = esSearchService.findByUserInfo(null, null);
            esUtiles.addEsInfo(byUserInfo, new BroadcastAnchorEs());
        }
    }
}
