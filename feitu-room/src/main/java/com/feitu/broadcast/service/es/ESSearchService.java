package com.feitu.broadcast.service.es;

import com.feitu.broadcast.domain.BroadcastMember;
import com.feitu.broadcast.domain.es.BroadcastAnchorEs;
import com.feitu.common.core.page.TableDataInfo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/**
 *es搜索功能service层
 *@author LJ
 *@date 2023/11/29
 */
public interface ESSearchService {
    /**
     *
     * 搜索功能
     */
    Map<String,Object> searchAll(String search, String category) throws IOException;
    /**
     * 历史搜索
     * @return
     */
    public  List<String>  searchByLive();
    /**
     * 历史搜索
     *
     * @return
     */
    public int clearLive();
    /**
     *历史浏览记录
     *
     */
    Map<String,Object> historyBrowsing(String search);

    /**
     *获取所有主播
     *
     */
    public List<BroadcastAnchorEs> findByUserInfo(String search,Long userId);


}
