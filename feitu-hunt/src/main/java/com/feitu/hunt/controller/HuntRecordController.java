package com.feitu.hunt.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.hunt.pojo.entity.HuntRecord;
import com.feitu.hunt.service.IHuntRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 幸运夺宝记录表-用户关联表 记录幸运值(FeituHuntUserLuck)表控制层
 *
 * @author makejava
 * @since 2024-02-27 11:46:44
 */
@RestController
@RequestMapping("/hunt_record")
public class HuntRecordController extends BaseController {
    @Autowired
    private IHuntRecordService huntRecordService;

    @GetMapping("/{huntId}/{userId}")
    public AjaxResult getVOListByUserId(@PathVariable("huntId") Long huntId, @PathVariable("userId") Long userId) {
        return success(huntRecordService.getVOListByUserId(huntId, userId));
    }

    @GetMapping("/all")
    public TableDataInfo getVOListAll(HuntRecord huntRecord) {
        startPage();
        return getDataTable(huntRecordService.getVOList(huntRecord));
    }

    @GetMapping("/huntStatistics")
    public AjaxResult huntStatistics() {
        return success(huntRecordService.huntStatistics());
    }

    @GetMapping("/huntStatisticsHis")
    public AjaxResult huntStatisticsHis() {
        return success(huntRecordService.huntStatisticsHis());
    }

    @Log(title = "夺宝记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HuntRecord dto) {
        List<HuntRecord> list = huntRecordService.listRecord(dto);
        ExcelUtil<HuntRecord> util = new ExcelUtil<HuntRecord>(HuntRecord.class);
        util.exportExcel(response, list, "宝箱礼物数据");
    }
}
