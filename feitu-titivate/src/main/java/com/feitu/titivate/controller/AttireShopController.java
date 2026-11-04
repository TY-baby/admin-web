package com.feitu.titivate.controller;

import com.feitu.common.annotation.Log;
import com.feitu.common.annotation.RepeatSubmit;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.titivate.domain.AttireShop;
import com.feitu.titivate.domain.dto.GiveAttireShopDTO;
import com.feitu.titivate.mapper.AttireShopMapper;
import com.feitu.titivate.service.IAttireShopService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 装扮列表Controller
 *
 * @author feitu
 * @date 2023-10-12
 */
@Api(tags="装扮商城")
@RestController
@RequestMapping("/titivate/shop")
public class AttireShopController extends BaseController
{
    @Autowired
    private IAttireShopService attireShopService;
    @Autowired
    private AttireShopMapper attireShopMapper;
    /**
     * 查询装扮列表列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:list')")
    @GetMapping("/list")
    public TableDataInfo list(AttireShop attireShop)
    {
        startPage();
        List<AttireShop> list = attireShopService.selectAttireShopList(attireShop);
        return getDataTable(list);
    }

    /**
     * 导出装扮列表列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:export')")
    @Log(title = "装扮列表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AttireShop attireShop)
    {
        List<AttireShop> list = attireShopService.selectAttireShopList(attireShop);
        ExcelUtil<AttireShop> util = new ExcelUtil<AttireShop>(AttireShop.class);
        util.exportExcel(response, list, "装扮列表数据");
    }

    /**
     * 获取装扮列表详细信息
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(attireShopService.selectAttireShopById(id));
    }

    /**
     * 新增装扮列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:add')")
    @Log(title = "装扮列表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AttireShop attireShop)
    {
        return toAjax(attireShopService.insertAttireShop(attireShop));
    }

    /**
     * 修改装扮列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:edit')")
    @Log(title = "装扮列表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AttireShop attireShop)
    {
        return toAjax(attireShopService.updateAttireShop(attireShop));
    }

    /**
     * 删除装扮列表
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:remove')")
    @Log(title = "装扮列表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(attireShopService.deleteAttireShopByIds(ids));
    }

    /**
     * 获取所有的装扮
     * @return
     */
    @PreAuthorize("@ss.hasPermi('titivate:myattire:getShopList')")
    @GetMapping("/all")
    public AjaxResult getShopList(){
        return AjaxResult.success(attireShopService.getShopList());
    }

    /**
     * 上架
     * @param ids
     * @return
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:handleGrounding')")
    @Log(title = "装扮列表上架", businessType = BusinessType.UPDATE)
    @PutMapping("/grounding/{ids}")
    public AjaxResult handleGrounding(@PathVariable("ids")  List<Long> ids)
    {
        return AjaxResult.success(attireShopService.handleGrounding(ids));
    }

    /**
     * 下架
     * @param ids
     * @return
     */
    @PreAuthorize("@ss.hasPermi('titivate:shop:handleUndercarriage')")
    @Log(title = "装扮列表下架", businessType = BusinessType.UPDATE)
    @PutMapping("/undercarriage/{ids}")
    public AjaxResult handleUndercarriage(@PathVariable("ids")  List<Long> ids)
    {
        System.out.println(ids);
        return AjaxResult.success(attireShopService.undercarriage(ids));
    }

    /**
     * 装扮列表展示 app
     * @param
     * @return
     */
    @ApiOperation("获取商城列表(类型{头饰=1,坐骑=2})")
    @GetMapping("/getAppAttireList/{type}")
    @ApiImplicitParam(name = "type", value = "类型", required = true, dataType = "int", paramType = "path", dataTypeClass = Long.class)
    public AjaxResult getAppAttireList(@PathVariable("type") Long type)
    {
        return AjaxResult.success(attireShopService.getAppAttireList(type));
    }

    /**
     * app购买装扮接口
     */
    @ApiOperation("购买装扮")
    @PostMapping("/payment")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "shopPrice", value = "装扮价格", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "id", value = "装扮id", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "categoryId", value = "装扮类型id", dataType = "Long", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "shopLifespan", value = "有效期", dataType = "String", dataTypeClass = String.class)
    })
    @RepeatSubmit(message = "请求过于频繁",interval=1000)
    public AjaxResult payment(@RequestBody AttireShop attireShop){
        return toAjax(attireShopService.payment(attireShop));
    }
    @ApiOperation("赠送装扮")
    @PostMapping("/give")
    @RepeatSubmit(message = "请求过于频繁")
    public AjaxResult giveAttire(@RequestBody GiveAttireShopDTO giveAttireShopDTO){
        return AjaxResult.success(attireShopService.giveAttire(giveAttireShopDTO));
    }
    @PostMapping("/paymentAttire/{userId}/{secretKey}")
    public boolean paymentAttire(@PathVariable("userId") Long userId,@PathVariable("secretKey")String secretKey){
        String key = "erjnjkl1789u22354pj5tmnl2k3hj45";
        try {
            attireShopMapper.addFirstAttire(userId);
        }catch (DuplicateKeyException e){
            return true;
        }
        return secretKey.equals(key)?attireShopService.paymentAttire(userId):false;
    }
}
