package com.feitu.board.service;

import java.util.List;
import com.feitu.board.domain.BoardWeekly;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 周榜Service接口
 * 
 * @author feitu
 * @date 2023-10-19
 */
public interface IBoardWeeklyService extends IService<BoardWeekly>
{
    /**
     * 查询周榜
     * 
     * @param id 周榜主键
     * @return 周榜
     */
    public BoardWeekly selectBoardWeeklyById(Long id);

    /**
     * 查询周榜列表
     * 
     * @param boardWeekly 周榜
     * @return 周榜集合
     */
    public List<BoardWeekly> selectBoardWeeklyList(BoardWeekly boardWeekly);

    /**
     * 新增周榜
     * 
     * @param boardWeekly 周榜
     * @return 结果
     */
    public int insertBoardWeekly(BoardWeekly boardWeekly);

    /**
     * 修改周榜
     * 
     * @param boardWeekly 周榜
     * @return 结果
     */
    public int updateBoardWeekly(BoardWeekly boardWeekly);

    /**
     * 批量删除周榜
     * 
     * @param ids 需要删除的周榜主键集合
     * @return 结果
     */
    public int deleteBoardWeeklyByIds(Long[] ids);

    /**
     * 删除周榜信息
     * 
     * @param id 周榜主键
     * @return 结果
     */
    public int deleteBoardWeeklyById(Long id);
}
