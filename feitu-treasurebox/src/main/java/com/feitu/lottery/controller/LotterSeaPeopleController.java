package com.feitu.lottery.controller;

import com.feitu.lottery.domain.SeaPeopleVO;
import com.feitu.lottery.domain.SeapeopleReturnVO;
import com.feitu.lottery.service.ILotterSeaPeopleService;
import com.feitu.treasurebox.domain.Seapeople;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 扭蛋
 */
@RestController
@RequestMapping("/treasurebox/SeaPeople")
@Api(value = "扭蛋机(人鱼)")
public class LotterSeaPeopleController{

    @Autowired
    private ILotterSeaPeopleService iLotterSeaPeopleService;

    /**
     * 扭蛋机10
     * @param seaPeopleVO
     * @return
     */
    @PostMapping("/lottery10")
    @ApiOperation(value = "扭蛋机10")
    public SeapeopleReturnVO lotterySeaPeople10(@RequestBody SeaPeopleVO seaPeopleVO) {
        return iLotterSeaPeopleService.playSeaPeopleGame10(seaPeopleVO);
    }

    /**
     * 扭蛋机100
     * @param seaPeopleVO
     * @return
     */
    @PostMapping("/lottery100")
    @ApiOperation(value = "扭蛋机100")
    public SeapeopleReturnVO lotterySeaPeople100(@RequestBody SeaPeopleVO seaPeopleVO) {
        return iLotterSeaPeopleService.playSeaPeopleGame100(seaPeopleVO);
    }

    /**
     * 扭蛋机1000
     * @param seaPeopleVO
     * @return
     */
    @PostMapping("/lottery1000")
    @ApiOperation(value = "扭蛋机1000")
    public SeapeopleReturnVO lotterySeaPeople1000(@RequestBody SeaPeopleVO seaPeopleVO) {
        return iLotterSeaPeopleService.playSeaPeopleGame1000(seaPeopleVO);
    }



    /**
     * 创建扭蛋机奖池（测试）
     * @return
     */
    @GetMapping
    public List<Seapeople> lotterySeaPeople2() {
        return iLotterSeaPeopleService.creatPoole();
    }


}
