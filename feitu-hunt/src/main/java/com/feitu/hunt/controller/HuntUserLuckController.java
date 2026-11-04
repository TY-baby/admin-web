package com.feitu.hunt.controller;


import com.feitu.common.core.controller.BaseController;
import com.feitu.common.core.domain.AjaxResult;
import com.feitu.hunt.service.IHuntUserLuckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 幸运夺宝-用户关联表 记录幸运值(FeituHuntUserLuck)表控制层
 *
 * @author makejava
 * @since 2024-02-27 11:46:44
 */
@RestController
@RequestMapping("/hunt_user_luck")
public class HuntUserLuckController extends BaseController {
    @Autowired
    private IHuntUserLuckService huntUserLuckService;

    @GetMapping("/{userId}/{huntId}")
    public AjaxResult getByUserIdAndHuntId(@PathVariable("userId") Long userId, @PathVariable("huntId") Long huntId) {
        return success(huntUserLuckService.getByUserIdAndHuntId(userId, huntId));
    }
}
