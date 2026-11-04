package com.feitu.broadcast.service;

import java.util.List;
import com.feitu.broadcast.domain.BroadcastCollect;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feitu.broadcast.domain.dto.BroadcastCollectDto;
import com.feitu.broadcast.domain.vo.BroadcastCollectVo;
import com.feitu.common.core.page.TableDataInfo;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 收藏Service接口
 * 
 * @author LJ
 * @date 2023-10-14
 */
public interface IBroadcastCollectService extends IService<BroadcastCollect>
{
    /**
     * 查询收藏
     * 
     * @param collectId 收藏主键
     * @return 收藏
     */
    public BroadcastCollect selectBroadcastUserIdCollectId(Long collectId,Long guildId);

    /**
     * 查询收藏列表
     * 
     * @param broadcastCollectDto 收藏
     * @return 收藏集合
     */
    public List<BroadcastCollectVo> selectBroadcastCollectList(BroadcastCollectDto broadcastCollectDto);

    /**
     * 新增收藏
     * 
     * @param broadcastCollect 收藏
     * @return 结果
     */
    public int insertBroadcastCollect(BroadcastCollectDto broadcastCollect);

    /**
     * 修改收藏
     * 
     * @param broadcastCollect 收藏
     * @return 结果
     */
    public int updateBroadcastCollect(BroadcastCollect broadcastCollect);

    /**
     * 查看收藏
     */
    public List<BroadcastCollect> findByCollect(BroadcastCollect broadcastCollect);

    /**
     * 批量删除收藏
     * 
     * @param collectIds 需要删除的收藏主键集合
     * @return 结果
     */
    public int deleteBroadcastCollectByCollectIds(Long[] collectIds);

    /**
     * 删除收藏信息
     * 
     * @param collectId 收藏主键
     * @return 结果
     */
    public int deleteBroadcastCollectByCollectId(Long collectId);
}
