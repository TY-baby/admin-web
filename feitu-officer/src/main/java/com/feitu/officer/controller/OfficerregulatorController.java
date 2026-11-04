package com.feitu.officer.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.officer.domain.RatingDTO;
import com.feitu.officer.service.IOfficerregulatorService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.feitu.officer.domain.OfficerreguLator;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 客服管理Controller
 *
 * @author feitu
 * @date 2024-01-02
 */
@RestController
@RequestMapping("/officer/officerregulator")
public class OfficerregulatorController extends BaseController
{
    @Autowired
    private IOfficerregulatorService officerregulatorService;

    /**
     * 查询客服管理列表
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:list')")
    @GetMapping("/list")
    public TableDataInfo list(OfficerreguLator officerregulator)
    {
        startPage();
        List<OfficerreguLator> list = officerregulatorService.selectOfficerregulatorList(officerregulator);
        return getDataTable(list);
    }

    /**
     * 导出客服管理列表
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:export')")
    @Log(title = "客服管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OfficerreguLator officerregulator)
    {
        List<OfficerreguLator> list = officerregulatorService.selectOfficerregulatorList(officerregulator);
        ExcelUtil<OfficerreguLator> util = new ExcelUtil<OfficerreguLator>(OfficerreguLator.class);
        util.exportExcel(response, list, "客服管理数据");
    }

    /**
     * 获取客服管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(officerregulatorService.selectOfficerregulatorById(id));
    }

    /**
     * 新增客服管理
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:add')")
    @Log(title = "客服管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OfficerreguLator officerregulator)
    {
        return toAjax(officerregulatorService.insertOfficerregulator(officerregulator));
    }

    /**
     * 修改客服管理
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:edit')")
    @Log(title = "客服管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OfficerreguLator officerregulator)
    {
        return toAjax(officerregulatorService.updateOfficerregulator(officerregulator));
    }

    /**
     * 删除客服管理
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:remove')")
    @Log(title = "客服管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(officerregulatorService.deleteOfficerregulatorByIds(ids));
    }

    /**
     * 客服注册到ZEGO
     * @param id 客服id
     * @return
     */
    @PreAuthorize("@ss.hasPermi('officer:officerregulator:regist')")
    @PostMapping("/registOfficer/{id}")
    public AjaxResult registOfficer(@PathVariable("id") Long id){
        return toAjax(officerregulatorService.registOfficer(id));
    }

    /**
     * 获取token(没有鉴权)
     * @return
     */
    @GetMapping("/getBasetToken")
    public AjaxResult getBasetToken(){
        return success(officerregulatorService.getBasetToken());
    }

    /**
     * 获取用户信息(token登录)
     */
    @GetMapping("/getUserInfo")
    public AjaxResult getUserInfo() {
        return success(officerregulatorService.getUserInfo());
    }

    /**
     * 获取当前登录用户userId
     * @return
     */
    @GetMapping("/getNowUserId")
    public AjaxResult getNowUserId(){
        return success(officerregulatorService.getNowUserId());
    }

    /**
     *
     * 获取所有被激活客服
     * @return
     */
    @GetMapping("/getAllOfficerOne")
    @ApiOperation(value = "返回一批已被激活客服")
    public TableDataInfo getAllOfficer(){
        return getDataTable(officerregulatorService.getAllOfficerOne());
    }

    /**
     * 获取所有刚注册的客服
     * @return
     */
    @GetMapping("/getOfficersOfNotOnline")
    public TableDataInfo getOfficersOfNotOnline(){
        return getDataTable(officerregulatorService.getOfficersOfNotOnline());
    }

    /**
     * 根据客服回复速率更改评级
     * @return
     */
    @PostMapping("/startCounting")
    public AjaxResult startCounting(){
        return success(officerregulatorService.startCounting());
    }

    /**
     * 客服打分
     * @param dto
     * @return
     */
    @PostMapping("/startRating")
    @ApiOperation(value = "用户给客服打分(备用)")
    public AjaxResult startRating(@RequestBody RatingDTO dto){
        return success(officerregulatorService.startRating(dto));
    }
}
