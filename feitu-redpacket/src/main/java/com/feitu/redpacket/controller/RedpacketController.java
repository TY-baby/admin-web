package com.feitu.redpacket.controller;


import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.redpacket.pojo.entity.Redpacket;
import com.feitu.redpacket.service.IRedpacketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 发送红包Controller
 *
 * @author
 * @date 2024-03-04
 */
@RestController
@RequestMapping("/redpacket")
public class RedpacketController extends BaseController {
    @Autowired
    private IRedpacketService redpacketService;

    /**
     * 查询发送红包列表
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacket:list')")
    @GetMapping("/list")
    public TableDataInfo list(Redpacket redpacket) {
        startPage();
        List<Redpacket> list = redpacketService.selectRedpacketList(redpacket);
        return getDataTable(list);
    }

    /**
     * 导出发送红包列表
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacket:export')")
    @Log(title = "发送红包", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Redpacket redpacket) {
        List<Redpacket> list = redpacketService.selectRedpacketList(redpacket);
        ExcelUtil<Redpacket> util = new ExcelUtil<Redpacket>(Redpacket.class);
        util.exportExcel(response, list, "发送红包数据");
    }

    /**
     * 获取发送红包详细信息
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacket:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(redpacketService.selectRedpacketById(id));
    }

    /**
     * 新增发送红包
     */

    @Log(title = "发送红包", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Redpacket redpacket) {
        return success(redpacketService.insertRedpacket(redpacket));
    }

    /**
     * 抢红包
     *
     * @param id
     * @return
     */
    @PostMapping("/receive/{id}")
    public AjaxResult receive(@PathVariable("id") Long id) {
        return success(redpacketService.receive(id));
    }

    /**
     * 红包过期
     */
    @PostMapping("/expired/{id}")
    public AjaxResult expired(@PathVariable("id") Long id) {
        return success(redpacketService.expired(id));
    }

    /**
     * 修改发送红包
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacket:edit')")
    @Log(title = "发送红包", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Redpacket redpacket) {
        redpacket.setUTime(new Date());
        return toAjax(redpacketService.updateById(redpacket));
    }

    /**
     * 删除发送红包
     */
    @PreAuthorize("@ss.hasPermi('redpacket:redpacket:remove')")
    @Log(title = "发送红包", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(redpacketService.removeByIds(Arrays.asList(ids)));
    }
}
