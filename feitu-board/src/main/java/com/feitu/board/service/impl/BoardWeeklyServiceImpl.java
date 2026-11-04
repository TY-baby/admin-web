package com.feitu.board.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.board.mapper.BoardWeeklyMapper;
import com.feitu.board.domain.BoardWeekly;
import com.feitu.board.service.IBoardWeeklyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 周榜Service业务层处理
 *
 * @author feitu
 * @date 2023-10-19
 */
@Service
public class BoardWeeklyServiceImpl extends ServiceImpl<BoardWeeklyMapper, BoardWeekly> implements IBoardWeeklyService {
    @Autowired
    private BoardWeeklyMapper boardWeeklyMapper;

    /**
     * 查询周榜
     *
     * @param id 周榜主键
     * @return 周榜
     */
    @Override
    public BoardWeekly selectBoardWeeklyById(Long id) {
        return boardWeeklyMapper.selectBoardWeeklyById(id);
    }

    /**
     * 查询周榜列表
     *
     * @param boardWeekly 周榜
     * @return 周榜
     */
    @Override
    public List<BoardWeekly> selectBoardWeeklyList(BoardWeekly boardWeekly) {
        return boardWeeklyMapper.selectBoardWeeklyList(boardWeekly);
    }

    /**
     * 新增周榜
     *
     * @param boardWeekly 周榜
     * @return 结果
     */
    @Override
    public int insertBoardWeekly(BoardWeekly boardWeekly) {
            return boardWeeklyMapper.insertBoardWeekly(boardWeekly);
    }

    /**
     * 修改周榜
     *
     * @param boardWeekly 周榜
     * @return 结果
     */
    @Override
    public int updateBoardWeekly(BoardWeekly boardWeekly) {
        return boardWeeklyMapper.updateBoardWeekly(boardWeekly);
    }

    /**
     * 批量删除周榜
     *
     * @param ids 需要删除的周榜主键
     * @return 结果
     */
    @Override
    public int deleteBoardWeeklyByIds(Long[] ids) {
        return boardWeeklyMapper.deleteBoardWeeklyByIds(ids);
    }

    /**
     * 删除周榜信息
     *
     * @param id 周榜主键
     * @return 结果
     */
    @Override
    public int deleteBoardWeeklyById(Long id) {
        return boardWeeklyMapper.deleteBoardWeeklyById(id);
    }
}
