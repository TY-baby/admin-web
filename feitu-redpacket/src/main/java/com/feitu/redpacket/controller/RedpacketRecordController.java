package com.feitu.redpacket.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.redpacket.pojo.entity.RedpacketRecord;
import com.feitu.redpacket.pojo.vo.RedpacketRecordVO;
import com.feitu.redpacket.service.IRedpacketRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 红包领取记录Controller
 *
 * @author feitu
 * @date 2024-03-04
 */
@RestController
@RequestMapping("/redpacketRecord")
public class RedpacketRecordController extends BaseController {
    @Autowired
    private IRedpacketRecordService RedpacketRecordService;

    /**
     * 查询红包领取记录列表
     */
    @GetMapping("/list")
    public TableDataInfo list(RedpacketRecord redpacketRecord) {
        startPage();
        List<RedpacketRecordVO> list = RedpacketRecordService.selectRedpacketRecordList(redpacketRecord);
        return getDataTable(list);
    }

    /**
     * 导出红包领取记录列表
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacketRecord:export')")
    @Log(title = "红包领取记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RedpacketRecord redpacketRecord) {
        List<RedpacketRecordVO> list = RedpacketRecordService.selectRedpacketRecordList(redpacketRecord);
        ExcelUtil<RedpacketRecordVO> util = new ExcelUtil<RedpacketRecordVO>(RedpacketRecordVO.class);
        util.exportExcel(response, list, "红包领取记录数据");
    }

    /**
     * 获取红包领取记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacketRecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(RedpacketRecordService.selectRedpacketRecordById(id));
    }

    /**
     * 新增红包领取记录
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacketRecord:add')")
    @Log(title = "红包领取记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody RedpacketRecord redpacketRecord) {
        redpacketRecord.setCTime(new Date());
        return toAjax(RedpacketRecordService.save(redpacketRecord));
    }

    /**
     * 修改红包领取记录
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacketRecord:edit')")
    @Log(title = "红包领取记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody RedpacketRecord redpacketRecord) {
        redpacketRecord.setUTime(new Date());
        return toAjax(RedpacketRecordService.updateById(redpacketRecord));
    }

    /**
     * 删除红包领取记录
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacketRecord:remove')")
    @Log(title = "红包领取记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(RedpacketRecordService.removeByIds(Arrays.asList(ids)));
    }
}
