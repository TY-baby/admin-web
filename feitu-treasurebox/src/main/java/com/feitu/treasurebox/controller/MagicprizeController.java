package com.feitu.treasurebox.controller;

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
import com.feitu.treasurebox.domain.Magicprize;
import com.feitu.treasurebox.service.IMagicprizeService;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.common.core.page.TableDataInfo;

/**
 * 魔法学院奖品Controller
 * 
 * @author feitu
 * @date 2023-11-07
 */
@RestController
@RequestMapping("/treasurebox/magicprize")
public class MagicprizeController extends BaseController
{
    @Autowired
    private IMagicprizeService magicprizeService;

    /**
     * 查询魔法学院奖品列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:list')")
    @GetMapping("/list")
    public TableDataInfo list(Magicprize magicprize)
    {
        startPage();
        List<Magicprize> list = magicprizeService.selectMagicprizeList(magicprize);
        return getDataTable(list);
    }

    /**
     * 导出魔法学院奖品列表
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:export')")
    @Log(title = "魔法学院奖品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Magicprize magicprize)
    {
        List<Magicprize> list = magicprizeService.selectMagicprizeList(magicprize);
        ExcelUtil<Magicprize> util = new ExcelUtil<Magicprize>(Magicprize.class);
        util.exportExcel(response, list, "魔法学院奖品数据");
    }

    /**
     * 获取魔法学院奖品详细信息
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(magicprizeService.selectMagicprizeById(id));
    }

    /**
     * 新增魔法学院奖品
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:add')")
    @Log(title = "魔法学院奖品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Magicprize magicprize)
    {
        return toAjax(magicprizeService.insertMagicprize(magicprize));
    }

    /**
     * 修改魔法学院奖品
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:edit')")
    @Log(title = "魔法学院奖品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Magicprize magicprize)
    {
        return toAjax(magicprizeService.updateMagicprize(magicprize));
    }

    /**
     * 删除魔法学院奖品
     */
    @PreAuthorize("@ss.hasPermi('treasurebox:magicprize:remove')")
    @Log(title = "魔法学院奖品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(magicprizeService.deleteMagicprizeByIds(ids));
    }
}
