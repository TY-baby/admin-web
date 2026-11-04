package com.feitu.lottery.controller;


import com.feitu.core.controller.BaseController;
import com.feitu.core.domain.AjaxResult;
import com.feitu.core.page.TableDataInfo;
import com.feitu.lottery.domain.GashDTO;
import com.feitu.lottery.domain.GashaponDTO;
import com.feitu.lottery.service.IGashaponMachine;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 扭蛋机
 */
@RestController
@RequestMapping("/treasurebox/gashapon")
public class GashaponMachinelController extends BaseController {

    @Autowired
    private IGashaponMachine gashaponMachine;
    @GetMapping
    public AjaxResult getToken(){
        return success(gashaponMachine.getToken());
    }
    @GetMapping("countdown")
    public AjaxResult countdown(){
        return success(gashaponMachine.countdown());
    }


}
