package com.feitu.board.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.enums.BusinessType;
import com.feitu.board.domain.BoardDaily;
import com.feitu.board.service.IBoardDailyService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 日榜Controller
 * 
 * @author feitu
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/board/daily")
public class BoardDailyController extends BaseController
{
    @Autowired
    private IBoardDailyService boardDailyService;

    /**
     * 查询日榜列表
     */
    @PreAuthorize("@ss.hasPermi('board:daily:list')")
    @GetMapping("/list")
    public TableDataInfo list(BoardDaily boardDaily)
    {
        startPage();
        List<BoardDaily> list = boardDailyService.selectBoardDailyList(boardDaily);
        return getDataTable(list);
    }

    /**
     * 导出日榜列表
     */
    @PreAuthorize("@ss.hasPermi('board:daily:export')")
    @Log(title = "日榜", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BoardDaily boardDaily)
    {
        List<BoardDaily> list = boardDailyService.selectBoardDailyList(boardDaily);
        ExcelUtil<BoardDaily> util = new ExcelUtil<BoardDaily>(BoardDaily.class);
        util.exportExcel(response, list, "日榜数据");
    }

    /**
     * 获取日榜详细信息
     */
    @PreAuthorize("@ss.hasPermi('board:daily:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(boardDailyService.selectBoardDailyById(id));
    }

    /**
     * 新增日榜
     */
    @PreAuthorize("@ss.hasPermi('board:daily:add')")
    @Log(title = "日榜", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BoardDaily boardDaily)
    {
        return toAjax(boardDailyService.insertBoardDaily(boardDaily));
    }

    /**
     * 修改日榜
     */
    @PreAuthorize("@ss.hasPermi('board:daily:edit')")
    @Log(title = "日榜", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BoardDaily boardDaily)
    {
        return toAjax(boardDailyService.updateBoardDaily(boardDaily));
    }

    /**
     * 删除日榜
     */
    @PreAuthorize("@ss.hasPermi('board:daily:remove')")
    @Log(title = "日榜", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(boardDailyService.deleteBoardDailyByIds(ids));
    }
}
