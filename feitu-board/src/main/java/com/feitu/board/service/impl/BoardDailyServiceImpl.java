package com.feitu.board.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.feitu.board.mapper.BoardDailyMapper;
import com.feitu.board.domain.BoardDaily;
import com.feitu.board.service.IBoardDailyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

/**
 * 日榜Service业务层处理
 *
 * @author feitu
 * @date 2023-10-19
 */
@Service
public class BoardDailyServiceImpl extends ServiceImpl<BoardDailyMapper, BoardDaily> implements IBoardDailyService {
    @Autowired
    private BoardDailyMapper boardDailyMapper;

    /**
     * 查询日榜
     *
     * @param id 日榜主键
     * @return 日榜
     */
    @Override
    public BoardDaily selectBoardDailyById(Long id) {
        return boardDailyMapper.selectBoardDailyById(id);
    }

    /**
     * 查询日榜列表
     *
     * @param boardDaily 日榜
     * @return 日榜
     */
    @Override
    public List<BoardDaily> selectBoardDailyList(BoardDaily boardDaily) {
        return boardDailyMapper.selectBoardDailyList(boardDaily);
    }

    /**
     * 新增日榜
     *
     * @param boardDaily 日榜
     * @return 结果
     */
    @Override
    public int insertBoardDaily(BoardDaily boardDaily) {
            return boardDailyMapper.insertBoardDaily(boardDaily);
    }

    /**
     * 修改日榜
     *
     * @param boardDaily 日榜
     * @return 结果
     */
    @Override
    public int updateBoardDaily(BoardDaily boardDaily) {
        return boardDailyMapper.updateBoardDaily(boardDaily);
    }

    /**
     * 批量删除日榜
     *
     * @param ids 需要删除的日榜主键
     * @return 结果
     */
    @Override
    public int deleteBoardDailyByIds(Long[] ids) {
        return boardDailyMapper.deleteBoardDailyByIds(ids);
    }

    /**
     * 删除日榜信息
     *
     * @param id 日榜主键
     * @return 结果
     */
    @Override
    public int deleteBoardDailyById(Long id) {
        return boardDailyMapper.deleteBoardDailyById(id);
    }
}
