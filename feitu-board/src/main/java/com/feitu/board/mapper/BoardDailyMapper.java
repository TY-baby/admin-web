package com.feitu.board.mapper;

import java.util.List;
import com.feitu.board.domain.BoardDaily;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 日榜Mapper接口
 *
 * @author feitu
 * @date 2023-10-19
 */
public interface BoardDailyMapper extends BaseMapper<BoardDaily>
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
     * 删除日榜
     *
     * @param id 日榜主键
     * @return 结果
     */
    public int deleteBoardDailyById(Long id);

    /**
     * 批量删除日榜
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBoardDailyByIds(Long[] ids);
}
