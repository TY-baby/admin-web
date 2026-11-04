package com.feitu.board.mapper;

import java.util.List;
import com.feitu.board.domain.BoardWeekly;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 周榜Mapper接口
 *
 * @author feitu
 * @date 2023-10-19
 */
public interface BoardWeeklyMapper extends BaseMapper<BoardWeekly>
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
     * 删除周榜
     *
     * @param id 周榜主键
     * @return 结果
     */
    public int deleteBoardWeeklyById(Long id);

    /**
     * 批量删除周榜
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBoardWeeklyByIds(Long[] ids);
}
