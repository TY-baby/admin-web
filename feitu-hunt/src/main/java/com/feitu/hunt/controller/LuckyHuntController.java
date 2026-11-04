package com.feitu.hunt.controller;


import com.feitu.common.annotation.Log;
import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.common.core.page.TableDataInfo;
import com.feitu.common.enums.BusinessType;
import com.feitu.common.exception.RestAssert;
import com.feitu.common.utils.poi.ExcelUtil;
import com.feitu.hunt.pojo.dto.LuckyHuntDTO;
import com.feitu.hunt.pojo.entity.LuckyHunt;
import com.feitu.hunt.service.ILuckyHuntService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 幸运夺宝父表(FeituLuckyHunt)表控制层
 *
 * @author makejava
 * @since 2024-02-27 11:46:44
 */
@RestController
@RequestMapping("/lucky_hunt")
public class LuckyHuntController extends BaseController {
    /**
     * 服务对象
     */
    @Resource
    private ILuckyHuntService luckyHuntService;


    @PostMapping("/initialize_pool/{id}")
    public AjaxResult initializePrizePool(@PathVariable("id") Long id) {
       return success(luckyHuntService.initializeHuntPool(id));
    }

    /**
     * @param dto id 幸运夺宝活动id
     *            userId 用户id
     *            lotteryNum 抽奖次数
     *            payType 支付方式
     * @return 中奖列表
     */
    @PostMapping("/lottery")
    public AjaxResult lottery(@RequestBody LuckyHuntDTO dto) {
        return success(luckyHuntService.lottery(dto));
    }

    @GetMapping("/page")
    public TableDataInfo page(LuckyHunt luckyHunt) {
        startPage();
        List<LuckyHunt> list = luckyHuntService.getList(luckyHunt);
        return getDataTable(list);
    }

    @GetMapping("/list")
    public TableDataInfo list(LuckyHunt luckyHunt) {
        List<LuckyHunt> list = luckyHuntService.getList(luckyHunt);
        return getDataTable(list);
    }

    @GetMapping("/{id}")
    public AjaxResult getVOById(@PathVariable("id") Long id) {
        return success(luckyHuntService.getVOById(id));
    }

    @GetMapping("/getInfo/{id}")
    public AjaxResult getById(@PathVariable("id") Long id) {
        return success(luckyHuntService.getById(id));
    }


    /**
     * 新增活动
     *
     * @param luckyHunt 活动信息
     * @return
     */
    @PostMapping("/save")
    public AjaxResult save(@RequestBody LuckyHunt luckyHunt) {
        luckyHunt.setCTime(new Date());
        return toAjax(luckyHuntService.save(luckyHunt));
    }

    @PostMapping("/save_batch")
    public AjaxResult saveBatch(@RequestBody List<LuckyHunt> luckyHunts) {
        luckyHunts.forEach(f -> f.setCTime(new Date()));
        return toAjax(luckyHuntService.saveBatch(luckyHunts));
    }

    @PutMapping
    public AjaxResult update(@RequestBody LuckyHunt luckyHunt) {
        RestAssert.fail(luckyHunt == null || luckyHunt.getId() == null, "请选择要更新的活动或活动id不能为空");
        luckyHunt.setUTime(new Date());
        return toAjax(luckyHuntService.updateById(luckyHunt));
    }

    @DeleteMapping("/remove/{id}")
    public AjaxResult remove(@PathVariable("id") Long id) {
        RestAssert.nonNull(id, "id不能为空!");
        return toAjax(luckyHuntService.removeById(id));
    }

    @DeleteMapping("/remove_batch/{ids}")
    public AjaxResult removeBatch(@PathVariable Long[] ids) {
        RestAssert.notEmpty(ids, "id不能为空!");
        return toAjax(luckyHuntService.removeByIds(Arrays.asList(ids)));
    }


    @Log(title = "夺宝", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LuckyHunt luckyHunt) {
        List<LuckyHunt> list = luckyHuntService.getList(luckyHunt);
        ExcelUtil<LuckyHunt> util = new ExcelUtil<LuckyHunt>(LuckyHunt.class);
        util.exportExcel(response, list, "宝箱数据");
    }
    //test
    @PostMapping("/w")
    public void w() {
        luckyHuntService.w();

    }
    @PostMapping("/r")
    public String  r() {
        return luckyHuntService.r();

    }
}

