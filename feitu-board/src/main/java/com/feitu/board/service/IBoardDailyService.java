package com.feitu.board.service;

import java.util.List;
import com.feitu.board.domain.BoardDaily;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 日榜Service接口
 * 
 * @author feitu
 * @date 2023-10-19
 */
public interface IBoardDailyService extends IService<BoardDaily>
{
    /**
     * 查询日榜
     * 
     * @param id 日榜主键
     * @return 日榜
     */
    public BoardDaily selectBoardDailyById(Long id);

    /**
     * 查询日榜列表
     * 
     * @param boardDaily 日榜
     * @return 日榜集合
     */
    public List<BoardDaily> selectBoardDailyList(BoardDaily boardDaily);

    /**
     * 新增日榜
     * 
     * @param boardDaily 日榜
     * @return 结果
     */
    public int insertBoardDaily(BoardDaily boardDaily);

    /**
     * 修改日榜
     * 
     * @param boardDaily 日榜
     * @return 结果
     */
    public int updateBoardDaily(BoardDaily boardDaily);

    /**
     * 批量删除日榜
     * 
     * @param ids 需要删除的日榜主键集合
     * @return 结果
     */
    public int deleteBoardDailyByIds(Long[] ids);

    /**
     * 删除日榜信息
     * 
     * @param id 日榜主键
     * @return 结果
     */
    public int deleteBoardDailyById(Long id);
}
