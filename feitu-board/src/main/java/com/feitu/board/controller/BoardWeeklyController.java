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
import com.feitu.board.domain.BoardWeekly;
import com.feitu.board.service.IBoardWeeklyService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 周榜Controller
 * 
 * @author feitu
 * @date 2023-10-19
 */
@RestController
@RequestMapping("/board/weekly")
public class BoardWeeklyController extends BaseController
{
    @Autowired
    private IBoardWeeklyService boardWeeklyService;

    /**
     * 查询周榜列表
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:list')")
    @GetMapping("/list")
    public TableDataInfo list(BoardWeekly boardWeekly)
    {
        startPage();
        List<BoardWeekly> list = boardWeeklyService.selectBoardWeeklyList(boardWeekly);
        return getDataTable(list);
    }

    /**
     * 导出周榜列表
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:export')")
    @Log(title = "周榜", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BoardWeekly boardWeekly)
    {
        List<BoardWeekly> list = boardWeeklyService.selectBoardWeeklyList(boardWeekly);
        ExcelUtil<BoardWeekly> util = new ExcelUtil<BoardWeekly>(BoardWeekly.class);
        util.exportExcel(response, list, "周榜数据");
    }

    /**
     * 获取周榜详细信息
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(boardWeeklyService.selectBoardWeeklyById(id));
    }

    /**
     * 新增周榜
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:add')")
    @Log(title = "周榜", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BoardWeekly boardWeekly)
    {
        return toAjax(boardWeeklyService.insertBoardWeekly(boardWeekly));
    }

    /**
     * 修改周榜
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:edit')")
    @Log(title = "周榜", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BoardWeekly boardWeekly)
    {
        return toAjax(boardWeeklyService.updateBoardWeekly(boardWeekly));
    }

    /**
     * 删除周榜
     */
    @PreAuthorize("@ss.hasPermi('board:weekly:remove')")
    @Log(title = "周榜", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(boardWeeklyService.deleteBoardWeeklyByIds(ids));
    }
}
